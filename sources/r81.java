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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class r81 extends ma {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ r81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = ci9Var.b();
                t81 t81Var = (t81) this.f;
                if (b == t81Var.N || (((i = ci9Var.f) == 2 && t81Var.K > 0 && !t81Var.O) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = ci9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // gh9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((t81) eVar).j0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).M.size();
        }
    }

    @Override // gh9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((o81) ((t81) eVar).j0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((lz7) arrayList.get(i)).a;
        }
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2;
        pie pieVar;
        byte b = this.d;
        e eVar = this.f;
        byte b2 = 0;
        switch (b) {
            case 0:
                t81 t81Var = (t81) eVar;
                ArrayList arrayList = t81Var.j0;
                o81 o81Var = (o81) arrayList.get(i);
                int i3 = ci9Var.f;
                View view = ci9Var.a;
                if (i3 == 0) {
                    nke nkeVar = (nke) view;
                    if (i == t81Var.N) {
                        nkeVar.c(fj6.M0(2131748035, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((fje) view).setText(nm.X2(o81Var.e));
                    break;
                } else if (i3 == 2) {
                    final yeb yebVar = (yeb) view;
                    boolean z = t81Var.O;
                    long j = t81Var.e;
                    long j2 = t81Var.K;
                    long j3 = t81Var.M;
                    long j4 = t81Var.L;
                    tm4 tm4Var = yebVar.M;
                    View view2 = yebVar.x;
                    TextView textView = yebVar.n;
                    TextView textView2 = yebVar.h;
                    TextView textView3 = yebVar.w;
                    nke nkeVar2 = yebVar.H;
                    yebVar.e = z;
                    TextView textView4 = yebVar.r;
                    textView4.setText(fj6.a0("TotalDeviceFreeSize", null, 2131743388, nm.j0(j3, false, false)));
                    TextView textView5 = yebVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(fj6.a0("TotalDeviceSize", null, 2131743387, nm.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        nkeVar2.setVisibility(8);
                        yebVar.I = 0.0f;
                        yebVar.J = 0.0f;
                        if (tm4Var != null) {
                            tm4Var.c(textView3);
                        }
                    } else {
                        if (tm4Var != null) {
                            tm4Var.J(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            nkeVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            nkeVar2.c(fj6.M0(2131751970, null), nm.j0(j2, false, false), false, true);
                            textView2.setText(fj6.a0("TelegramCacheSize", null, 2131743661, nm.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(fj6.a0("LocalDatabaseSize", null, 2131748405, nm.j0(j, false, false)));
                            view2.setVisibility(8);
                            nkeVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (yebVar.I != f3) {
                            ValueAnimator valueAnimator = yebVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b3 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(yebVar.I, f3);
                            yebVar.K = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xeb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b4 = b3;
                                    yeb yebVar2 = yebVar;
                                    yebVar2.getClass();
                                    switch (b4) {
                                        case 0:
                                            yebVar2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            yebVar2.invalidate();
                                            break;
                                        default:
                                            yebVar2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            yebVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            yebVar.K.start();
                        }
                        if (yebVar.J != f4) {
                            ValueAnimator valueAnimator2 = yebVar.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b4 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(yebVar.J, f4);
                            yebVar.L = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xeb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b42 = b4;
                                    yeb yebVar2 = yebVar;
                                    yebVar2.getClass();
                                    switch (b42) {
                                        case 0:
                                            yebVar2.I = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            yebVar2.invalidate();
                                            break;
                                        default:
                                            yebVar2.J = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            yebVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            yebVar.L.start();
                        }
                    }
                    ane.X(nkeVar2.getTextView(), yle.A6, null);
                    yebVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    bm5 bm5Var = (bm5) view;
                    bm5Var.setText(((o81) arrayList.get(i)).d);
                    ((o81) arrayList.get(i)).getClass();
                    bm5Var.setTopMargin(15);
                    ((o81) arrayList.get(i)).getClass();
                    bm5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    pie pieVar2 = (pie) view;
                    q71 q71Var = t81Var.getMessagesController().n4;
                    int i4 = o81Var.c;
                    int size = q71Var.d(((o81) arrayList.get(i)).c).size();
                    String G = size > 0 ? fj6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = q71.f(q71Var.c(i4));
                    if (((o81) arrayList.get(i)).c == 0) {
                        pieVar = pieVar2;
                        pieVar.r(fj6.M0(2131746286, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        pieVar = pieVar2;
                        if (((o81) arrayList.get(i)).c == 1) {
                            pieVar.r(fj6.M0(2131749099, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((o81) arrayList.get(i)).c == 2) {
                            pieVar.r(fj6.M0(2131752593, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((o81) arrayList.get(i)).c == 3) {
                            pieVar.r(fj6.M0(2131752589, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    pieVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            t81Var.G0();
                            break;
                        case 10:
                            g81 g81Var = t81Var.b0;
                            if (g81Var != null && !t81Var.O) {
                                long j6 = t81Var.K;
                                boolean z2 = j6 > 0;
                                long j7 = t81Var.L;
                                g81Var.b(j7 <= 0 ? 0.0f : j6 / j7, (t81Var.M <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            oi2 oi2Var = (oi2) view;
                            int i5 = o81Var.f;
                            boolean w0 = i5 < 0 ? t81Var.w0() : t81Var.d[i5];
                            String str = o81Var.d;
                            int[] iArr = t81Var.Y;
                            int i6 = o81Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new s6f(nm.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            oi2Var.e(spannableStringBuilder, nm.j0(o81Var.g, false, false), w0, o81Var.f >= 0 ? !o81Var.j : !t81Var.P, false);
                            int i8 = o81Var.h;
                            int i9 = yle.e7;
                            ki2 ki2Var = oi2Var.r;
                            if (ki2Var != null) {
                                ki2Var.b(i8, i8, i9);
                            }
                            oi2Var.setCollapsed(o81Var.f < 0 ? Boolean.valueOf(t81Var.P) : null);
                            if (o81Var.f == -1) {
                                oi2Var.d(new p81(this, b2), new s(this, oi2Var, (byte) 27));
                            } else {
                                oi2Var.d(null, null);
                            }
                            oi2Var.setPad(o81Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList2.size()) {
                    lz7 lz7Var = (lz7) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((lz7) arrayList2.get(i10)).a != 4;
                    int i11 = ci9Var.f;
                    View view3 = ci9Var.a;
                    switch (i11) {
                        case 0:
                            ((bm5) view3).setText(lz7Var.e);
                            break;
                        case 1:
                            ((tie) view3).f(String.valueOf(lz7Var.e), lz7Var.i, z3);
                            break;
                        case 2:
                            ((q9f) view3).f(lz7Var.g, null, z3);
                            break;
                        case 3:
                            ((vie) view3).b(lz7Var.h, String.valueOf(lz7Var.e), z3);
                            break;
                        case 4:
                            fje fjeVar = (fje) view3;
                            if (lz7Var.e != null) {
                                fjeVar.setFixedSize(0);
                                fjeVar.setText(lz7Var.e);
                                break;
                            } else {
                                fjeVar.setFixedSize(12);
                                fjeVar.setText(null);
                                break;
                            }
                        case 5:
                            ((nke) view3).c(lz7Var.e, lz7Var.f, false, z3);
                            break;
                        case 6:
                            qy7 qy7Var = (qy7) view3;
                            qy7Var.setDrawLine(true);
                            qy7Var.setChecked(lz7Var.i);
                            qy7Var.b(lz7Var.e, lz7Var.f, lz7Var.d, lz7Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            pie pieVar3 = (pie) view3;
                            if (lz7Var.d != 0) {
                                pieVar3.g(yle.p6, yle.o6);
                                pieVar3.o(lz7Var.d, String.valueOf(lz7Var.e), z3);
                                break;
                            } else {
                                pieVar3.g(-1, yle.j7);
                                pieVar3.k(String.valueOf(lz7Var.e), z3);
                                break;
                            }
                        case 8:
                            kz7 kz7Var = (kz7) view3;
                            kz7Var.g(yle.p6, yle.o6);
                            String str2 = lz7Var.e;
                            nu8.u(kz7Var.e0.animate().rotation(lz7Var.d == 1 ? 0.0f : 180.0f), i63.h, 340L);
                            kz7Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        ule uleVar;
        FrameLayout qy7Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                t81 t81Var = (t81) eVar;
                if (i != 0) {
                    byte b2 = 26;
                    switch (i) {
                        case 2:
                            yeb yebVar = new yeb(context);
                            Paint paint = new Paint(1);
                            yebVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            yebVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            yebVar.c = paint4;
                            yebVar.d = new Paint();
                            vf1 vf1Var = new vf1(ex7.w3, ex7.d4);
                            yebVar.P = vf1Var;
                            yebVar.setWillNotDraw(false);
                            vf1Var.k = false;
                            paint.setStrokeWidth(nm.M(6.0f));
                            paint2.setStrokeWidth(nm.M(6.0f));
                            paint3.setStrokeWidth(nm.M(6.0f));
                            paint4.setStrokeWidth(nm.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            vv8 vv8Var = new vv8((byte) 13, context, yebVar);
                            yebVar.f = vv8Var;
                            yebVar.addView(vv8Var, euh.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            yebVar.addView(linearLayout, euh.c(-2.0f, -1));
                            sn8 sn8Var = new sn8(context, (byte) 19);
                            linearLayout.addView(sn8Var, euh.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            yebVar.w = textView;
                            int i2 = yle.s6;
                            ane.X(textView, i2, null);
                            String M0 = fj6.M0(2131752586, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                tm4 tm4Var = new tm4(textView);
                                yebVar.M = tm4Var;
                                tm4Var.S(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            yebVar.h = textView2;
                            textView2.setCompoundDrawablePadding(nm.M(6.0f));
                            ane.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            yebVar.n = textView3;
                            textView3.setCompoundDrawablePadding(nm.M(6.0f));
                            ane.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            yebVar.r = textView4;
                            textView4.setCompoundDrawablePadding(nm.M(6.0f));
                            ane.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            yebVar.s = textView5;
                            textView5.setCompoundDrawablePadding(nm.M(6.0f));
                            ane.X(textView5, i2, null);
                            yebVar.y = yle.v0(null, yle.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(yle.I(nm.M(10.0f), yebVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(nm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(yle.I(nm.M(10.0f), so2.p(yebVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(nm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(yle.I(nm.M(10.0f), so2.p(yebVar.y, ex7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(nm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(yle.I(nm.M(10.0f), yebVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(nm.M(6.0f));
                            sn8Var.addView(textView, euh.c(-2.0f, -2));
                            sn8Var.addView(textView3, euh.c(-2.0f, -2));
                            sn8Var.addView(textView2, euh.c(-2.0f, -2));
                            sn8Var.addView(textView5, euh.c(-2.0f, -2));
                            sn8Var.addView(textView4, euh.c(-2.0f, -2));
                            View view3 = new View(yebVar.getContext());
                            yebVar.x = view3;
                            linearLayout.addView(view3, euh.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            ane.h(yle.X6, null, view3);
                            nke nkeVar = new nke(yebVar.getContext());
                            yebVar.H = nkeVar;
                            linearLayout.addView(nkeVar, euh.o(-1, -2));
                            view = yebVar;
                            break;
                        case 3:
                            view = new bm5(context);
                            break;
                        case 4:
                            xwa xwaVar = new xwa(context, null);
                            xwaVar.setCallback(new pn0((byte) 17));
                            int i3 = apa.E;
                            xwaVar.b(i3 == 3 ? 0 : i3 + 1, null, fj6.G(3, "Days", new Object[0]), fj6.G(1, "Weeks", new Object[0]), fj6.G(1, "Months", new Object[0]), fj6.M0(2131748701, null));
                            view = xwaVar;
                            break;
                        case 5:
                            view = new s81(t81Var.getParentActivity(), t81Var.getResourceProvider());
                            break;
                        case 6:
                            lp4 lp4Var = new lp4(t81Var.getParentActivity(), null);
                            lp4Var.setIsSingleCell(true);
                            lp4Var.setItemsCount(3);
                            lp4Var.setIgnoreHeightCheck(true);
                            lp4Var.setViewType(25);
                            view = lp4Var;
                            break;
                        case 7:
                            view = new pie(context);
                            break;
                        case 8:
                            fua fuaVar = t81Var.f0;
                            fuaVar.getClass();
                            View vv8Var2 = new vv8((byte) 10, context, fuaVar);
                            vv8Var2.setTag(-33024);
                            vv8Var2.setLayoutParams(new oh9(-1, -1));
                            view2 = vv8Var2;
                            view = view2;
                            break;
                        case 9:
                            q81 q81Var = new q81(this, context);
                            t81Var.a0 = q81Var;
                            q81Var.setTag(-33024);
                            view2 = q81Var;
                            view = view2;
                            break;
                        case 10:
                            g81 g81Var = new g81(t81Var, context);
                            t81Var.b0 = g81Var;
                            g81Var.setTag(-33024);
                            view = g81Var;
                            break;
                        case 11:
                            view = new oi2(4, 21, t81Var.getResourceProvider(), this.e, false);
                            break;
                        case 12:
                            lp4 lp4Var2 = new lp4(t81Var.getParentActivity(), null);
                            lp4Var2.setIsSingleCell(true);
                            lp4Var2.setItemsCount(1);
                            lp4Var2.setIgnoreHeightCheck(true);
                            lp4Var2.setViewType(26);
                            view = lp4Var2;
                            break;
                        case 13:
                            k81 k81Var = new k81(t81Var, context);
                            t81Var.c0 = k81Var;
                            view = k81Var;
                            break;
                        case 14:
                            xwa xwaVar2 = new xwa(context, null);
                            float f = ((int) ((t81Var.L / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i4] = fj6.M0(2131747738, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            xwaVar2.setCallback(new ag0(arrayList, b2));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(apa.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            xwaVar2.b(indexOf2, null, strArr);
                            view = xwaVar2;
                            break;
                        default:
                            view = new fje(context);
                            break;
                    }
                } else {
                    view = new nke(context);
                }
                return new mg9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        qy7Var = new bm5(context);
                        break;
                    case 1:
                        qy7Var = new tie(context);
                        break;
                    case 2:
                        qy7Var = new q9f(context, 6, 0, false);
                        break;
                    case 3:
                        qy7Var = new vie(context, null);
                        break;
                    case 4:
                        qy7Var = new fje(context);
                        break;
                    case 5:
                        qy7Var = new nke(context);
                        break;
                    case 6:
                        uleVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        qy7Var = new qy7(21, 64, uleVar, this.e, true);
                        break;
                    case 7:
                    default:
                        qy7Var = new pie(context);
                        break;
                    case 8:
                        kz7 kz7Var = new kz7(context);
                        ImageView imageView = new ImageView(context);
                        kz7Var.e0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        ane.s(imageView, yle.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        kz7Var.addView(imageView, euh.d(24, 24.0f, (fj6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        qy7Var = kz7Var;
                        break;
                }
                return new mg9(qy7Var);
        }
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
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
                    int b = ci9Var.b();
                    View view = ci9Var.a;
                    lz7 lz7Var = (b < 0 || b >= arrayList3.size()) ? null : (lz7) arrayList3.get(b);
                    if (lz7Var == null || lz7Var.c != 102) {
                        int i2 = ci9Var.f;
                        if (i2 == 0) {
                            ((bm5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((tie) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((vie) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((nke) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
