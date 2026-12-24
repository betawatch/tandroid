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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class g81 extends oa {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ g81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = cj9Var.b();
                i81 i81Var = (i81) this.f;
                if (b == i81Var.K || (((i = cj9Var.f) == 2 && i81Var.H > 0 && !i81Var.L) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = cj9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // gi9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((i81) eVar).g0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).J.size();
        }
    }

    @Override // gi9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((e81) ((i81) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((dz7) arrayList.get(i)).a;
        }
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2;
        gxb gxbVar;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                i81 i81Var = (i81) eVar;
                ArrayList arrayList = i81Var.g0;
                e81 e81Var = (e81) arrayList.get(i);
                int i3 = cj9Var.f;
                View view = cj9Var.a;
                if (i3 == 0) {
                    fzb fzbVar = (fzb) view;
                    if (i == i81Var.K) {
                        fzbVar.c(wi6.M0(2131748096, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((wxb) view).setText(bm.W2(e81Var.e));
                    break;
                } else if (i3 == 2) {
                    final ahb ahbVar = (ahb) view;
                    boolean z = i81Var.L;
                    long j = i81Var.e;
                    long j2 = i81Var.H;
                    long j3 = i81Var.J;
                    long j4 = i81Var.I;
                    sl4 sl4Var = ahbVar.J;
                    View view2 = ahbVar.x;
                    TextView textView = ahbVar.n;
                    TextView textView2 = ahbVar.h;
                    TextView textView3 = ahbVar.w;
                    fzb fzbVar2 = ahbVar.E;
                    ahbVar.e = z;
                    TextView textView4 = ahbVar.r;
                    textView4.setText(wi6.a0("TotalDeviceFreeSize", null, 2131743450, bm.j0(j3, false, false)));
                    TextView textView5 = ahbVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(wi6.a0("TotalDeviceSize", null, 2131743449, bm.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        fzbVar2.setVisibility(8);
                        ahbVar.F = 0.0f;
                        ahbVar.G = 0.0f;
                        if (sl4Var != null) {
                            sl4Var.c(textView3);
                        }
                    } else {
                        if (sl4Var != null) {
                            sl4Var.E(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            fzbVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            fzbVar2.c(wi6.M0(2131752003, null), bm.j0(j2, false, false), false, true);
                            textView2.setText(wi6.a0("TelegramCacheSize", null, 2131743723, bm.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(wi6.a0("LocalDatabaseSize", null, 2131748438, bm.j0(j, false, false)));
                            view2.setVisibility(8);
                            fzbVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (ahbVar.F != f3) {
                            ValueAnimator valueAnimator = ahbVar.H;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(ahbVar.F, f3);
                            ahbVar.H = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zgb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    ahb ahbVar2 = ahbVar;
                                    ahbVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            ahbVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            ahbVar2.invalidate();
                                            break;
                                        default:
                                            ahbVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            ahbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            ahbVar.H.start();
                        }
                        if (ahbVar.G != f4) {
                            ValueAnimator valueAnimator2 = ahbVar.I;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ahbVar.G, f4);
                            ahbVar.I = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zgb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    ahb ahbVar2 = ahbVar;
                                    ahbVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            ahbVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            ahbVar2.invalidate();
                                            break;
                                        default:
                                            ahbVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            ahbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            ahbVar.I.start();
                        }
                    }
                    r1c.X(fzbVar2.getTextView(), p0c.A6, null);
                    ahbVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    jm5 jm5Var = (jm5) view;
                    jm5Var.setText(((e81) arrayList.get(i)).d);
                    ((e81) arrayList.get(i)).getClass();
                    jm5Var.setTopMargin(15);
                    ((e81) arrayList.get(i)).getClass();
                    jm5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    gxb gxbVar2 = (gxb) view;
                    f71 f71Var = i81Var.getMessagesController().k4;
                    int i4 = e81Var.c;
                    int size = f71Var.d(((e81) arrayList.get(i)).c).size();
                    String G = size > 0 ? wi6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = f71.f(f71Var.c(i4));
                    if (((e81) arrayList.get(i)).c == 0) {
                        gxbVar = gxbVar2;
                        gxbVar.r(wi6.M0(2131746347, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        gxbVar = gxbVar2;
                        if (((e81) arrayList.get(i)).c == 1) {
                            gxbVar.r(wi6.M0(2131749129, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((e81) arrayList.get(i)).c == 2) {
                            gxbVar.r(wi6.M0(2131752625, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((e81) arrayList.get(i)).c == 3) {
                            gxbVar.r(wi6.M0(2131752621, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    gxbVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            i81Var.z0();
                            break;
                        case 10:
                            w71 w71Var = i81Var.Y;
                            if (w71Var != null && !i81Var.L) {
                                long j6 = i81Var.H;
                                boolean z2 = j6 > 0;
                                long j7 = i81Var.I;
                                w71Var.b(j7 <= 0 ? 0.0f : j6 / j7, (i81Var.J <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            dj2 dj2Var = (dj2) view;
                            int i5 = e81Var.f;
                            boolean p0 = i5 < 0 ? i81Var.p0() : i81Var.d[i5];
                            String str = e81Var.d;
                            int[] iArr = i81Var.V;
                            int i6 = e81Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new vkc(bm.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            dj2Var.e(spannableStringBuilder, bm.j0(e81Var.g, false, false), p0, e81Var.f >= 0 ? !e81Var.j : !i81Var.M, false);
                            int i8 = e81Var.h;
                            int i9 = p0c.e7;
                            yi2 yi2Var = dj2Var.r;
                            if (yi2Var != null) {
                                yi2Var.b(i8, i8, i9);
                            }
                            dj2Var.setCollapsed(e81Var.f < 0 ? Boolean.valueOf(i81Var.M) : null);
                            if (e81Var.f == -1) {
                                dj2Var.d(new k1(this, (byte) 29), new t(this, dj2Var, (byte) 27));
                            } else {
                                dj2Var.d(null, null);
                            }
                            dj2Var.setPad(e81Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    dz7 dz7Var = (dz7) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((dz7) arrayList2.get(i10)).a != 4;
                    int i11 = cj9Var.f;
                    View view3 = cj9Var.a;
                    switch (i11) {
                        case 0:
                            ((jm5) view3).setText(dz7Var.e);
                            break;
                        case 1:
                            ((kxb) view3).f(String.valueOf(dz7Var.e), dz7Var.i, z3);
                            break;
                        case 2:
                            ((wnc) view3).f(dz7Var.g, null, z3);
                            break;
                        case 3:
                            ((mxb) view3).b(dz7Var.h, String.valueOf(dz7Var.e), z3);
                            break;
                        case 4:
                            wxb wxbVar = (wxb) view3;
                            if (dz7Var.e != null) {
                                wxbVar.setFixedSize(0);
                                wxbVar.setText(dz7Var.e);
                                break;
                            } else {
                                wxbVar.setFixedSize(12);
                                wxbVar.setText(null);
                                break;
                            }
                        case 5:
                            ((fzb) view3).c(dz7Var.e, dz7Var.f, false, z3);
                            break;
                        case 6:
                            iy7 iy7Var = (iy7) view3;
                            iy7Var.setDrawLine(true);
                            iy7Var.setChecked(dz7Var.i);
                            iy7Var.b(dz7Var.e, dz7Var.f, dz7Var.d, dz7Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            gxb gxbVar3 = (gxb) view3;
                            if (dz7Var.d != 0) {
                                gxbVar3.g(p0c.p6, p0c.o6);
                                gxbVar3.o(dz7Var.d, String.valueOf(dz7Var.e), z3);
                                break;
                            } else {
                                gxbVar3.g(-1, p0c.j7);
                                gxbVar3.k(String.valueOf(dz7Var.e), z3);
                                break;
                            }
                        case 8:
                            cz7 cz7Var = (cz7) view3;
                            cz7Var.g(p0c.p6, p0c.o6);
                            String str2 = dz7Var.e;
                            vu8.u(cz7Var.b0.animate().rotation(dz7Var.d == 1 ? 0.0f : 180.0f), a73.h, 340L);
                            cz7Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        k0c k0cVar;
        FrameLayout iy7Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                i81 i81Var = (i81) eVar;
                if (i != 0) {
                    switch (i) {
                        case 2:
                            ahb ahbVar = new ahb(context);
                            Paint paint = new Paint(1);
                            ahbVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            ahbVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            ahbVar.c = paint4;
                            ahbVar.d = new Paint();
                            qf1 qf1Var = new qf1(xw7.w3, xw7.d4);
                            ahbVar.M = qf1Var;
                            ahbVar.setWillNotDraw(false);
                            qf1Var.k = false;
                            paint.setStrokeWidth(bm.M(6.0f));
                            paint2.setStrokeWidth(bm.M(6.0f));
                            paint3.setStrokeWidth(bm.M(6.0f));
                            paint4.setStrokeWidth(bm.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            g19 g19Var = new g19((byte) 12, context, ahbVar);
                            ahbVar.f = g19Var;
                            ahbVar.addView(g19Var, o6f.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            ahbVar.addView(linearLayout, o6f.c(-2.0f, -1));
                            y19 y19Var = new y19(context, (byte) 13);
                            linearLayout.addView(y19Var, o6f.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            ahbVar.w = textView;
                            int i2 = p0c.s6;
                            r1c.X(textView, i2, null);
                            String M0 = wi6.M0(2131752618, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                sl4 sl4Var = new sl4(textView);
                                ahbVar.J = sl4Var;
                                sl4Var.L(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            ahbVar.h = textView2;
                            textView2.setCompoundDrawablePadding(bm.M(6.0f));
                            r1c.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            ahbVar.n = textView3;
                            textView3.setCompoundDrawablePadding(bm.M(6.0f));
                            r1c.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            ahbVar.r = textView4;
                            textView4.setCompoundDrawablePadding(bm.M(6.0f));
                            r1c.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            ahbVar.s = textView5;
                            textView5.setCompoundDrawablePadding(bm.M(6.0f));
                            r1c.X(textView5, i2, null);
                            ahbVar.y = p0c.v0(null, p0c.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(p0c.I(bm.M(10.0f), ahbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(bm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(p0c.I(bm.M(10.0f), fp2.p(ahbVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(bm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(p0c.I(bm.M(10.0f), fp2.p(ahbVar.y, xw7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(bm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(p0c.I(bm.M(10.0f), ahbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(bm.M(6.0f));
                            y19Var.addView(textView, o6f.c(-2.0f, -2));
                            y19Var.addView(textView3, o6f.c(-2.0f, -2));
                            y19Var.addView(textView2, o6f.c(-2.0f, -2));
                            y19Var.addView(textView5, o6f.c(-2.0f, -2));
                            y19Var.addView(textView4, o6f.c(-2.0f, -2));
                            View view3 = new View(ahbVar.getContext());
                            ahbVar.x = view3;
                            linearLayout.addView(view3, o6f.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            r1c.h(p0c.X6, null, view3);
                            fzb fzbVar = new fzb(ahbVar.getContext());
                            ahbVar.E = fzbVar;
                            linearLayout.addView(fzbVar, o6f.o(-1, -2));
                            view = ahbVar;
                            break;
                        case 3:
                            view = new jm5(context);
                            break;
                        case 4:
                            rya ryaVar = new rya(context, null);
                            ryaVar.setCallback(new yn0((byte) 15));
                            int i3 = hqa.E;
                            ryaVar.b(i3 == 3 ? 0 : i3 + 1, null, wi6.G(3, "Days", new Object[0]), wi6.G(1, "Weeks", new Object[0]), wi6.G(1, "Months", new Object[0]), wi6.M0(2131748731, null));
                            view = ryaVar;
                            break;
                        case 5:
                            view = new h81(i81Var.getParentActivity(), i81Var.getResourceProvider());
                            break;
                        case 6:
                            po4 po4Var = new po4(i81Var.getParentActivity(), null);
                            po4Var.setIsSingleCell(true);
                            po4Var.setItemsCount(3);
                            po4Var.setIgnoreHeightCheck(true);
                            po4Var.setViewType(25);
                            view = po4Var;
                            break;
                        case 7:
                            view = new gxb(context);
                            break;
                        case 8:
                            bwa bwaVar = i81Var.c0;
                            bwaVar.getClass();
                            View g19Var2 = new g19((byte) 9, context, bwaVar);
                            g19Var2.setTag(-33024);
                            g19Var2.setLayoutParams(new oi9(-1, -1));
                            view2 = g19Var2;
                            view = view2;
                            break;
                        case 9:
                            f81 f81Var = new f81(this, context);
                            i81Var.X = f81Var;
                            f81Var.setTag(-33024);
                            view2 = f81Var;
                            view = view2;
                            break;
                        case 10:
                            w71 w71Var = new w71(i81Var, context);
                            i81Var.Y = w71Var;
                            w71Var.setTag(-33024);
                            view = w71Var;
                            break;
                        case 11:
                            view2 = new dj2(4, 21, i81Var.getResourceProvider(), this.e, false);
                            view = view2;
                            break;
                        case 12:
                            po4 po4Var2 = new po4(i81Var.getParentActivity(), null);
                            po4Var2.setIsSingleCell(true);
                            po4Var2.setItemsCount(1);
                            po4Var2.setIgnoreHeightCheck(true);
                            po4Var2.setViewType(26);
                            view = po4Var2;
                            break;
                        case 13:
                            a81 a81Var = new a81(i81Var, context);
                            i81Var.Z = a81Var;
                            view = a81Var;
                            break;
                        case 14:
                            rya ryaVar2 = new rya(context, null);
                            float f = ((int) ((i81Var.I / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i4] = wi6.M0(2131747799, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            ryaVar2.setCallback(new mh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(hqa.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            ryaVar2.b(indexOf2, null, strArr);
                            view = ryaVar2;
                            break;
                        default:
                            view = new wxb(context);
                            break;
                    }
                } else {
                    view = new fzb(context);
                }
                return new lh9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        iy7Var = new jm5(context);
                        break;
                    case 1:
                        iy7Var = new kxb(context);
                        break;
                    case 2:
                        iy7Var = new wnc(context, 6, 0, false);
                        break;
                    case 3:
                        iy7Var = new mxb(context, null);
                        break;
                    case 4:
                        iy7Var = new wxb(context);
                        break;
                    case 5:
                        iy7Var = new fzb(context);
                        break;
                    case 6:
                        k0cVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        iy7Var = new iy7(21, 64, k0cVar, this.e, true);
                        break;
                    case 7:
                    default:
                        iy7Var = new gxb(context);
                        break;
                    case 8:
                        cz7 cz7Var = new cz7(context);
                        ImageView imageView = new ImageView(context);
                        cz7Var.b0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        r1c.s(imageView, p0c.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        cz7Var.addView(imageView, o6f.d(24, 24.0f, (wi6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        iy7Var = cz7Var;
                        break;
                }
                return new lh9(iy7Var);
        }
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        boolean v;
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.d) {
            case 1:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.f;
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                int i = notificationsCustomSettingsActivity.s;
                if (i == 3 || ((arrayList2 = notificationsCustomSettingsActivity.x) != null && arrayList2.isEmpty())) {
                    if (i == 3) {
                        Boolean bool = notificationsCustomSettingsActivity.n;
                        v = bool == null || bool.booleanValue() || !((arrayList = notificationsCustomSettingsActivity.x) == null || arrayList.isEmpty());
                    } else {
                        v = notificationsCustomSettingsActivity.getNotificationsController().v(i);
                    }
                    int b = cj9Var.b();
                    View view = cj9Var.a;
                    dz7 dz7Var = (b < 0 || b >= arrayList3.size()) ? null : (dz7) arrayList3.get(b);
                    if (dz7Var == null || dz7Var.c != 102) {
                        int i2 = cj9Var.f;
                        if (i2 == 0) {
                            ((jm5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((kxb) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((mxb) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((fzb) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
