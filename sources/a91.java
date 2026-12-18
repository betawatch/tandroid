// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a91 extends oa {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ a91(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = co9Var.b();
                c91 c91Var = (c91) this.f;
                if (b == c91Var.N || (((i = co9Var.f) == 2 && c91Var.K > 0 && !c91Var.O) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = co9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // gn9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((c91) eVar).j0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).M.size();
        }
    }

    @Override // gn9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((y81) ((c91) eVar).j0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((b48) arrayList.get(i)).a;
        }
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2;
        b3c b3cVar;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                c91 c91Var = (c91) eVar;
                ArrayList arrayList = c91Var.j0;
                y81 y81Var = (y81) arrayList.get(i);
                int i3 = co9Var.f;
                View view = co9Var.a;
                if (i3 == 0) {
                    z4c z4cVar = (z4c) view;
                    if (i == c91Var.N) {
                        z4cVar.c(on6.M0(2131748109, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((r3c) view).setText(cm.V2(y81Var.e));
                    break;
                } else if (i3 == 2) {
                    final ymb ymbVar = (ymb) view;
                    boolean z = c91Var.O;
                    long j = c91Var.e;
                    long j2 = c91Var.K;
                    long j3 = c91Var.M;
                    long j4 = c91Var.L;
                    pp4 pp4Var = ymbVar.M;
                    View view2 = ymbVar.x;
                    TextView textView = ymbVar.n;
                    TextView textView2 = ymbVar.h;
                    TextView textView3 = ymbVar.w;
                    z4c z4cVar2 = ymbVar.H;
                    ymbVar.e = z;
                    TextView textView4 = ymbVar.r;
                    textView4.setText(on6.a0("TotalDeviceFreeSize", null, 2131743495, cm.j0(j3, false, false)));
                    TextView textView5 = ymbVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(on6.a0("TotalDeviceSize", null, 2131743494, cm.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        z4cVar2.setVisibility(8);
                        ymbVar.I = 0.0f;
                        ymbVar.J = 0.0f;
                        if (pp4Var != null) {
                            pp4Var.c(textView3);
                        }
                    } else {
                        if (pp4Var != null) {
                            pp4Var.C(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            z4cVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            z4cVar2.c(on6.M0(2131752006, null), cm.j0(j2, false, false), false, true);
                            textView2.setText(on6.a0("TelegramCacheSize", null, 2131743766, cm.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(on6.a0("LocalDatabaseSize", null, 2131748451, cm.j0(j, false, false)));
                            view2.setVisibility(8);
                            z4cVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (ymbVar.I != f3) {
                            ValueAnimator valueAnimator = ymbVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(ymbVar.I, f3);
                            ymbVar.K = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xmb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    ymb ymbVar2 = ymbVar;
                                    ymbVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            ymbVar2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            ymbVar2.invalidate();
                                            break;
                                        default:
                                            ymbVar2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            ymbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            ymbVar.K.start();
                        }
                        if (ymbVar.J != f4) {
                            ValueAnimator valueAnimator2 = ymbVar.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ymbVar.J, f4);
                            ymbVar.L = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xmb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    ymb ymbVar2 = ymbVar;
                                    ymbVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            ymbVar2.I = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            ymbVar2.invalidate();
                                            break;
                                        default:
                                            ymbVar2.J = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            ymbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            ymbVar.L.start();
                        }
                    }
                    m7c.X(z4cVar2.getTextView(), j6c.A6, null);
                    ymbVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    qq5 qq5Var = (qq5) view;
                    qq5Var.setText(((y81) arrayList.get(i)).d);
                    ((y81) arrayList.get(i)).getClass();
                    qq5Var.setTopMargin(15);
                    ((y81) arrayList.get(i)).getClass();
                    qq5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    b3c b3cVar2 = (b3c) view;
                    z71 z71Var = c91Var.getMessagesController().n4;
                    int i4 = y81Var.c;
                    int size = z71Var.d(((y81) arrayList.get(i)).c).size();
                    String G = size > 0 ? on6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = z71.f(z71Var.c(i4));
                    if (((y81) arrayList.get(i)).c == 0) {
                        b3cVar = b3cVar2;
                        b3cVar.r(on6.M0(2131746361, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        b3cVar = b3cVar2;
                        if (((y81) arrayList.get(i)).c == 1) {
                            b3cVar.r(on6.M0(2131749142, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((y81) arrayList.get(i)).c == 2) {
                            b3cVar.r(on6.M0(2131752625, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((y81) arrayList.get(i)).c == 3) {
                            b3cVar.r(on6.M0(2131752621, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    b3cVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            c91Var.G0();
                            break;
                        case 10:
                            q81 q81Var = c91Var.b0;
                            if (q81Var != null && !c91Var.O) {
                                long j6 = c91Var.K;
                                boolean z2 = j6 > 0;
                                long j7 = c91Var.L;
                                q81Var.b(j7 <= 0 ? 0.0f : j6 / j7, (c91Var.M <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            gk2 gk2Var = (gk2) view;
                            int i5 = y81Var.f;
                            boolean v0 = i5 < 0 ? c91Var.v0() : c91Var.d[i5];
                            String str = y81Var.d;
                            int[] iArr = c91Var.Y;
                            int i6 = y81Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new wqc(cm.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            gk2Var.e(spannableStringBuilder, cm.j0(y81Var.g, false, false), v0, y81Var.f >= 0 ? !y81Var.j : !c91Var.P, false);
                            int i8 = y81Var.h;
                            int i9 = j6c.e7;
                            ck2 ck2Var = gk2Var.r;
                            if (ck2Var != null) {
                                ck2Var.b(i8, i8, i9);
                            }
                            gk2Var.setCollapsed(y81Var.f < 0 ? Boolean.valueOf(c91Var.P) : null);
                            if (y81Var.f == -1) {
                                gk2Var.d(new j1(this, (byte) 29), new s(this, gk2Var, (byte) 27));
                            } else {
                                gk2Var.d(null, null);
                            }
                            gk2Var.setPad(y81Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList2.size()) {
                    b48 b48Var = (b48) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((b48) arrayList2.get(i10)).a != 4;
                    int i11 = co9Var.f;
                    View view3 = co9Var.a;
                    switch (i11) {
                        case 0:
                            ((qq5) view3).setText(b48Var.e);
                            break;
                        case 1:
                            ((f3c) view3).f(String.valueOf(b48Var.e), b48Var.i, z3);
                            break;
                        case 2:
                            ((wtc) view3).f(b48Var.g, null, z3);
                            break;
                        case 3:
                            ((h3c) view3).b(b48Var.h, String.valueOf(b48Var.e), z3);
                            break;
                        case 4:
                            r3c r3cVar = (r3c) view3;
                            if (b48Var.e != null) {
                                r3cVar.setFixedSize(0);
                                r3cVar.setText(b48Var.e);
                                break;
                            } else {
                                r3cVar.setFixedSize(12);
                                r3cVar.setText(null);
                                break;
                            }
                        case 5:
                            ((z4c) view3).c(b48Var.e, b48Var.f, false, z3);
                            break;
                        case 6:
                            g38 g38Var = (g38) view3;
                            g38Var.setDrawLine(true);
                            g38Var.setChecked(b48Var.i);
                            g38Var.b(b48Var.e, b48Var.f, b48Var.d, b48Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            b3c b3cVar3 = (b3c) view3;
                            if (b48Var.d != 0) {
                                b3cVar3.g(j6c.p6, j6c.o6);
                                b3cVar3.o(b48Var.d, String.valueOf(b48Var.e), z3);
                                break;
                            } else {
                                b3cVar3.g(-1, j6c.j7);
                                b3cVar3.k(String.valueOf(b48Var.e), z3);
                                break;
                            }
                        case 8:
                            a48 a48Var = (a48) view3;
                            a48Var.g(j6c.p6, j6c.o6);
                            String str2 = b48Var.e;
                            wz8.u(a48Var.e0.animate().rotation(b48Var.d == 1 ? 0.0f : 180.0f), i83.h, 340L);
                            a48Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        f6c f6cVar;
        FrameLayout g38Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                c91 c91Var = (c91) eVar;
                if (i != 0) {
                    switch (i) {
                        case 2:
                            ymb ymbVar = new ymb(context);
                            Paint paint = new Paint(1);
                            ymbVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            ymbVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            ymbVar.c = paint4;
                            ymbVar.d = new Paint();
                            lg1 lg1Var = new lg1(v18.w3, v18.d4);
                            ymbVar.P = lg1Var;
                            ymbVar.setWillNotDraw(false);
                            lg1Var.k = false;
                            paint.setStrokeWidth(cm.M(6.0f));
                            paint2.setStrokeWidth(cm.M(6.0f));
                            paint3.setStrokeWidth(cm.M(6.0f));
                            paint4.setStrokeWidth(cm.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            l69 l69Var = new l69((byte) 12, context, ymbVar);
                            ymbVar.f = l69Var;
                            ymbVar.addView(l69Var, zdf.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            ymbVar.addView(linearLayout, zdf.c(-2.0f, -1));
                            d79 d79Var = new d79(context, (byte) 13);
                            linearLayout.addView(d79Var, zdf.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            ymbVar.w = textView;
                            int i2 = j6c.s6;
                            m7c.X(textView, i2, null);
                            String M0 = on6.M0(2131752618, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                pp4 pp4Var = new pp4(textView);
                                ymbVar.M = pp4Var;
                                pp4Var.K(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            ymbVar.h = textView2;
                            textView2.setCompoundDrawablePadding(cm.M(6.0f));
                            m7c.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            ymbVar.n = textView3;
                            textView3.setCompoundDrawablePadding(cm.M(6.0f));
                            m7c.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            ymbVar.r = textView4;
                            textView4.setCompoundDrawablePadding(cm.M(6.0f));
                            m7c.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            ymbVar.s = textView5;
                            textView5.setCompoundDrawablePadding(cm.M(6.0f));
                            m7c.X(textView5, i2, null);
                            ymbVar.y = j6c.v0(null, j6c.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(j6c.H(cm.M(10.0f), ymbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(cm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(j6c.H(cm.M(10.0f), lq2.o(ymbVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(cm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(j6c.H(cm.M(10.0f), lq2.o(ymbVar.y, v18.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(cm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(j6c.H(cm.M(10.0f), ymbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(cm.M(6.0f));
                            d79Var.addView(textView, zdf.c(-2.0f, -2));
                            d79Var.addView(textView3, zdf.c(-2.0f, -2));
                            d79Var.addView(textView2, zdf.c(-2.0f, -2));
                            d79Var.addView(textView5, zdf.c(-2.0f, -2));
                            d79Var.addView(textView4, zdf.c(-2.0f, -2));
                            View view3 = new View(ymbVar.getContext());
                            ymbVar.x = view3;
                            linearLayout.addView(view3, zdf.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            m7c.h(j6c.X6, null, view3);
                            z4c z4cVar = new z4c(ymbVar.getContext());
                            ymbVar.H = z4cVar;
                            linearLayout.addView(z4cVar, zdf.o(-1, -2));
                            view = ymbVar;
                            break;
                        case 3:
                            view = new qq5(context);
                            break;
                        case 4:
                            o4b o4bVar = new o4b(context, null);
                            o4bVar.setCallback(new pn0((byte) 17));
                            int i3 = hwa.F;
                            o4bVar.b(i3 == 3 ? 0 : i3 + 1, null, on6.G(3, "Days", new Object[0]), on6.G(1, "Weeks", new Object[0]), on6.G(1, "Months", new Object[0]), on6.M0(2131748744, null));
                            view = o4bVar;
                            break;
                        case 5:
                            view = new b91(c91Var.getParentActivity(), c91Var.getResourceProvider());
                            break;
                        case 6:
                            js4 js4Var = new js4(c91Var.getParentActivity(), null);
                            js4Var.setIsSingleCell(true);
                            js4Var.setItemsCount(3);
                            js4Var.setIgnoreHeightCheck(true);
                            js4Var.setViewType(25);
                            view = js4Var;
                            break;
                        case 7:
                            view = new b3c(context);
                            break;
                        case 8:
                            e2b e2bVar = c91Var.f0;
                            e2bVar.getClass();
                            View l69Var2 = new l69((byte) 9, context, e2bVar);
                            l69Var2.setTag(-33024);
                            l69Var2.setLayoutParams(new on9(-1, -1));
                            view2 = l69Var2;
                            view = view2;
                            break;
                        case 9:
                            z81 z81Var = new z81(this, context);
                            c91Var.a0 = z81Var;
                            z81Var.setTag(-33024);
                            view2 = z81Var;
                            view = view2;
                            break;
                        case 10:
                            q81 q81Var = new q81(c91Var, context);
                            c91Var.b0 = q81Var;
                            q81Var.setTag(-33024);
                            view = q81Var;
                            break;
                        case 11:
                            view2 = new gk2(this.e, 4, 21, false, c91Var.getResourceProvider());
                            view = view2;
                            break;
                        case 12:
                            js4 js4Var2 = new js4(c91Var.getParentActivity(), null);
                            js4Var2.setIsSingleCell(true);
                            js4Var2.setItemsCount(1);
                            js4Var2.setIgnoreHeightCheck(true);
                            js4Var2.setViewType(26);
                            view = js4Var2;
                            break;
                        case 13:
                            u81 u81Var = new u81(c91Var, context);
                            c91Var.c0 = u81Var;
                            view = u81Var;
                            break;
                        case 14:
                            o4b o4bVar2 = new o4b(context, null);
                            float f = ((int) ((c91Var.L / 1024) / 1024)) / 1000.0f;
                            ArrayList arrayList = new ArrayList();
                            if (f <= 17.0f) {
                                arrayList.add(2);
                            }
                            if (f > 5.0f) {
                                arrayList.add(5);
                            }
                            if (f > 16.0f) {
                                arrayList.add(16);
                            }
                            if (f > 32.0f) {
                                arrayList.add(32);
                            }
                            arrayList.add(Integer.valueOf(ConnectionsManager.DEFAULT_DATACENTER_ID));
                            String[] strArr = new String[arrayList.size()];
                            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                                if (((Integer) arrayList.get(i4)).intValue() == 1) {
                                    strArr[i4] = "300 MB";
                                } else if (((Integer) arrayList.get(i4)).intValue() == Integer.MAX_VALUE) {
                                    strArr[i4] = on6.M0(2131747812, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            o4bVar2.setCallback(new xh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(hwa.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            o4bVar2.b(indexOf2, null, strArr);
                            view = o4bVar2;
                            break;
                        default:
                            view = new r3c(context);
                            break;
                    }
                } else {
                    view = new z4c(context);
                }
                return new lm9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        g38Var = new qq5(context);
                        break;
                    case 1:
                        g38Var = new f3c(context);
                        break;
                    case 2:
                        g38Var = new wtc(context, 6, 0, false);
                        break;
                    case 3:
                        g38Var = new h3c(context, null);
                        break;
                    case 4:
                        g38Var = new r3c(context);
                        break;
                    case 5:
                        g38Var = new z4c(context);
                        break;
                    case 6:
                        f6cVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        g38Var = new g38(this.e, 21, 64, true, f6cVar);
                        break;
                    case 7:
                    default:
                        g38Var = new b3c(context);
                        break;
                    case 8:
                        a48 a48Var = new a48(context);
                        ImageView imageView = new ImageView(context);
                        a48Var.e0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        m7c.s(imageView, j6c.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        a48Var.addView(imageView, zdf.d(24, 24.0f, (on6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        g38Var = a48Var;
                        break;
                }
                return new lm9(g38Var);
        }
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        boolean v;
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.d) {
            case 1:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.f;
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                int i = notificationsCustomSettingsActivity.s;
                if (i == 3 || ((arrayList2 = notificationsCustomSettingsActivity.x) != null && arrayList2.isEmpty())) {
                    if (i == 3) {
                        Boolean bool = notificationsCustomSettingsActivity.n;
                        v = bool == null || bool.booleanValue() || !((arrayList = notificationsCustomSettingsActivity.x) == null || arrayList.isEmpty());
                    } else {
                        v = notificationsCustomSettingsActivity.getNotificationsController().v(i);
                    }
                    int b = co9Var.b();
                    View view = co9Var.a;
                    b48 b48Var = (b < 0 || b >= arrayList3.size()) ? null : (b48) arrayList3.get(b);
                    if (b48Var == null || b48Var.c != 102) {
                        int i2 = co9Var.f;
                        if (i2 == 0) {
                            ((qq5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((f3c) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((h3c) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((z4c) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
