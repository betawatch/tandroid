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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class b81 extends na {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ b81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = ef9Var.b();
                d81 d81Var = (d81) this.f;
                if (b == d81Var.K || (((i = ef9Var.f) == 2 && d81Var.H > 0 && !d81Var.L) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = ef9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ie9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((d81) eVar).g0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).J.size();
        }
    }

    @Override // ie9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((z71) ((d81) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((fw7) arrayList.get(i)).a;
        }
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2;
        ksb ksbVar;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                d81 d81Var = (d81) eVar;
                ArrayList arrayList = d81Var.g0;
                z71 z71Var = (z71) arrayList.get(i);
                int i3 = ef9Var.f;
                View view = ef9Var.a;
                if (i3 == 0) {
                    iub iubVar = (iub) view;
                    if (i == d81Var.K) {
                        iubVar.c(fg6.M0(2131748178, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((atb) view).setText(ul.U2(z71Var.e));
                    break;
                } else if (i3 == 2) {
                    final xcb xcbVar = (xcb) view;
                    boolean z = d81Var.L;
                    long j = d81Var.e;
                    long j2 = d81Var.H;
                    long j3 = d81Var.J;
                    long j4 = d81Var.I;
                    dl4 dl4Var = xcbVar.J;
                    View view2 = xcbVar.x;
                    TextView textView = xcbVar.n;
                    TextView textView2 = xcbVar.h;
                    TextView textView3 = xcbVar.w;
                    iub iubVar2 = xcbVar.E;
                    xcbVar.e = z;
                    TextView textView4 = xcbVar.r;
                    textView4.setText(fg6.a0("TotalDeviceFreeSize", null, 2131743570, ul.j0(j3, false, false)));
                    TextView textView5 = xcbVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(fg6.a0("TotalDeviceSize", null, 2131743569, ul.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        iubVar2.setVisibility(8);
                        xcbVar.F = 0.0f;
                        xcbVar.G = 0.0f;
                        if (dl4Var != null) {
                            dl4Var.c(textView3);
                        }
                    } else {
                        if (dl4Var != null) {
                            dl4Var.F(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            iubVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            iubVar2.c(fg6.M0(2131752005, null), ul.j0(j2, false, false), false, true);
                            textView2.setText(fg6.a0("TelegramCacheSize", null, 2131743841, ul.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(fg6.a0("LocalDatabaseSize", null, 2131748513, ul.j0(j, false, false)));
                            view2.setVisibility(8);
                            iubVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (xcbVar.F != f3) {
                            ValueAnimator valueAnimator = xcbVar.H;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(xcbVar.F, f3);
                            xcbVar.H = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wcb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    xcb xcbVar2 = xcbVar;
                                    xcbVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            xcbVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            xcbVar2.invalidate();
                                            break;
                                        default:
                                            xcbVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            xcbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            xcbVar.H.start();
                        }
                        if (xcbVar.G != f4) {
                            ValueAnimator valueAnimator2 = xcbVar.I;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(xcbVar.G, f4);
                            xcbVar.I = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wcb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    xcb xcbVar2 = xcbVar;
                                    xcbVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            xcbVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            xcbVar2.invalidate();
                                            break;
                                        default:
                                            xcbVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            xcbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            xcbVar.I.start();
                        }
                    }
                    qwb.X(iubVar2.getTextView(), svb.G6, null);
                    xcbVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    vj5 vj5Var = (vj5) view;
                    vj5Var.setText(((z71) arrayList.get(i)).d);
                    ((z71) arrayList.get(i)).getClass();
                    vj5Var.setTopMargin(15);
                    ((z71) arrayList.get(i)).getClass();
                    vj5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    ksb ksbVar2 = (ksb) view;
                    a71 a71Var = d81Var.getMessagesController().k4;
                    int i4 = z71Var.c;
                    int size = a71Var.d(((z71) arrayList.get(i)).c).size();
                    String G = size > 0 ? fg6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = a71.f(a71Var.c(i4));
                    if (((z71) arrayList.get(i)).c == 0) {
                        ksbVar = ksbVar2;
                        ksbVar.r(fg6.M0(2131746430, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        ksbVar = ksbVar2;
                        if (((z71) arrayList.get(i)).c == 1) {
                            ksbVar.r(fg6.M0(2131749204, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((z71) arrayList.get(i)).c == 2) {
                            ksbVar.r(fg6.M0(2131752624, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((z71) arrayList.get(i)).c == 3) {
                            ksbVar.r(fg6.M0(2131752620, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    ksbVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            d81Var.y0();
                            break;
                        case 10:
                            r71 r71Var = d81Var.Y;
                            if (r71Var != null && !d81Var.L) {
                                long j6 = d81Var.H;
                                boolean z2 = j6 > 0;
                                long j7 = d81Var.I;
                                r71Var.b(j7 <= 0 ? 0.0f : j6 / j7, (d81Var.J <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            ni2 ni2Var = (ni2) view;
                            int i5 = z71Var.f;
                            boolean o0 = i5 < 0 ? d81Var.o0() : d81Var.d[i5];
                            String str = z71Var.d;
                            int[] iArr = d81Var.V;
                            int i6 = z71Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new vfc(ul.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            ni2Var.e(spannableStringBuilder, ul.j0(z71Var.g, false, false), o0, z71Var.f >= 0 ? !z71Var.j : !d81Var.M, false);
                            int i8 = z71Var.h;
                            int i9 = svb.k7;
                            ii2 ii2Var = ni2Var.r;
                            if (ii2Var != null) {
                                ii2Var.b(i8, i8, i9);
                            }
                            ni2Var.setCollapsed(z71Var.f < 0 ? Boolean.valueOf(d81Var.M) : null);
                            if (z71Var.f == -1) {
                                ni2Var.d(new k1(this, (byte) 28), new t(this, ni2Var, (byte) 27));
                            } else {
                                ni2Var.d(null, null);
                            }
                            ni2Var.setPad(z71Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    fw7 fw7Var = (fw7) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((fw7) arrayList2.get(i10)).a != 4;
                    int i11 = ef9Var.f;
                    View view3 = ef9Var.a;
                    switch (i11) {
                        case 0:
                            ((vj5) view3).setText(fw7Var.e);
                            break;
                        case 1:
                            ((osb) view3).f(String.valueOf(fw7Var.e), fw7Var.i, z3);
                            break;
                        case 2:
                            ((ric) view3).f(fw7Var.g, null, z3);
                            break;
                        case 3:
                            ((qsb) view3).b(fw7Var.h, String.valueOf(fw7Var.e), z3);
                            break;
                        case 4:
                            atb atbVar = (atb) view3;
                            if (fw7Var.e != null) {
                                atbVar.setFixedSize(0);
                                atbVar.setText(fw7Var.e);
                                break;
                            } else {
                                atbVar.setFixedSize(12);
                                atbVar.setText(null);
                                break;
                            }
                        case 5:
                            ((iub) view3).c(fw7Var.e, fw7Var.f, false, z3);
                            break;
                        case 6:
                            jv7 jv7Var = (jv7) view3;
                            jv7Var.setDrawLine(true);
                            jv7Var.setChecked(fw7Var.i);
                            jv7Var.b(fw7Var.e, fw7Var.f, fw7Var.d, fw7Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            ksb ksbVar3 = (ksb) view3;
                            if (fw7Var.d != 0) {
                                ksbVar3.g(svb.v6, svb.u6);
                                ksbVar3.o(fw7Var.d, String.valueOf(fw7Var.e), z3);
                                break;
                            } else {
                                ksbVar3.g(-1, svb.p7);
                                ksbVar3.k(String.valueOf(fw7Var.e), z3);
                                break;
                            }
                        case 8:
                            ew7 ew7Var = (ew7) view3;
                            ew7Var.g(svb.v6, svb.u6);
                            String str2 = fw7Var.e;
                            er8.t(ew7Var.a0.animate().rotation(fw7Var.d == 1 ? 0.0f : 180.0f), n63.h, 340L);
                            ew7Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        nvb nvbVar;
        FrameLayout jv7Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                d81 d81Var = (d81) eVar;
                if (i != 0) {
                    switch (i) {
                        case 2:
                            xcb xcbVar = new xcb(context);
                            Paint paint = new Paint(1);
                            xcbVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            xcbVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            xcbVar.c = paint4;
                            xcbVar.d = new Paint();
                            mf1 mf1Var = new mf1(yt7.w3, yt7.d4);
                            xcbVar.M = mf1Var;
                            xcbVar.setWillNotDraw(false);
                            mf1Var.k = false;
                            paint.setStrokeWidth(ul.M(6.0f));
                            paint2.setStrokeWidth(ul.M(6.0f));
                            paint3.setStrokeWidth(ul.M(6.0f));
                            paint4.setStrokeWidth(ul.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            ox8 ox8Var = new ox8((byte) 12, context, xcbVar);
                            xcbVar.f = ox8Var;
                            xcbVar.addView(ox8Var, n0f.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            xcbVar.addView(linearLayout, n0f.c(-2.0f, -1));
                            gy8 gy8Var = new gy8(context, (byte) 14);
                            linearLayout.addView(gy8Var, n0f.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            xcbVar.w = textView;
                            int i2 = svb.y6;
                            qwb.X(textView, i2, null);
                            String M0 = fg6.M0(2131752617, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                dl4 dl4Var = new dl4(textView);
                                xcbVar.J = dl4Var;
                                dl4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            xcbVar.h = textView2;
                            textView2.setCompoundDrawablePadding(ul.M(6.0f));
                            qwb.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            xcbVar.n = textView3;
                            textView3.setCompoundDrawablePadding(ul.M(6.0f));
                            qwb.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            xcbVar.r = textView4;
                            textView4.setCompoundDrawablePadding(ul.M(6.0f));
                            qwb.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            xcbVar.s = textView5;
                            textView5.setCompoundDrawablePadding(ul.M(6.0f));
                            qwb.X(textView5, i2, null);
                            xcbVar.y = svb.x0(null, svb.Kj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(svb.K(ul.M(10.0f), xcbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(ul.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(svb.K(ul.M(10.0f), qo2.o(xcbVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(ul.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(svb.K(ul.M(10.0f), qo2.o(xcbVar.y, yt7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(ul.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(svb.K(ul.M(10.0f), xcbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(ul.M(6.0f));
                            gy8Var.addView(textView, n0f.c(-2.0f, -2));
                            gy8Var.addView(textView3, n0f.c(-2.0f, -2));
                            gy8Var.addView(textView2, n0f.c(-2.0f, -2));
                            gy8Var.addView(textView5, n0f.c(-2.0f, -2));
                            gy8Var.addView(textView4, n0f.c(-2.0f, -2));
                            View view3 = new View(xcbVar.getContext());
                            xcbVar.x = view3;
                            linearLayout.addView(view3, n0f.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            qwb.h(svb.d7, null, view3);
                            iub iubVar = new iub(xcbVar.getContext());
                            xcbVar.E = iubVar;
                            linearLayout.addView(iubVar, n0f.o(-1, -2));
                            view = xcbVar;
                            break;
                        case 3:
                            view = new vj5(context);
                            break;
                        case 4:
                            nua nuaVar = new nua(context, null);
                            nuaVar.setCallback(new un0((byte) 15));
                            int i3 = fma.F;
                            nuaVar.b(i3 == 3 ? 0 : i3 + 1, null, fg6.G(3, "Days", new Object[0]), fg6.G(1, "Weeks", new Object[0]), fg6.G(1, "Months", new Object[0]), fg6.M0(2131748806, null));
                            view = nuaVar;
                            break;
                        case 5:
                            view = new c81(d81Var.getParentActivity(), d81Var.getResourceProvider());
                            break;
                        case 6:
                            wn4 wn4Var = new wn4(d81Var.getParentActivity(), null);
                            wn4Var.setIsSingleCell(true);
                            wn4Var.setItemsCount(3);
                            wn4Var.setIgnoreHeightCheck(true);
                            wn4Var.setViewType(25);
                            view = wn4Var;
                            break;
                        case 7:
                            view = new ksb(context);
                            break;
                        case 8:
                            gsa gsaVar = d81Var.c0;
                            gsaVar.getClass();
                            View ox8Var2 = new ox8((byte) 9, context, gsaVar);
                            ox8Var2.setTag(-33024);
                            ox8Var2.setLayoutParams(new qe9(-1, -1));
                            view2 = ox8Var2;
                            view = view2;
                            break;
                        case 9:
                            a81 a81Var = new a81(this, context);
                            d81Var.X = a81Var;
                            a81Var.setTag(-33024);
                            view2 = a81Var;
                            view = view2;
                            break;
                        case 10:
                            r71 r71Var = new r71(d81Var, context);
                            d81Var.Y = r71Var;
                            r71Var.setTag(-33024);
                            view = r71Var;
                            break;
                        case 11:
                            view2 = new ni2(this.e, 4, 21, false, d81Var.getResourceProvider());
                            view = view2;
                            break;
                        case 12:
                            wn4 wn4Var2 = new wn4(d81Var.getParentActivity(), null);
                            wn4Var2.setIsSingleCell(true);
                            wn4Var2.setItemsCount(1);
                            wn4Var2.setIgnoreHeightCheck(true);
                            wn4Var2.setViewType(26);
                            view = wn4Var2;
                            break;
                        case 13:
                            v71 v71Var = new v71(d81Var, context);
                            d81Var.Z = v71Var;
                            view = v71Var;
                            break;
                        case 14:
                            nua nuaVar2 = new nua(context, null);
                            float f = ((int) ((d81Var.I / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i4] = fg6.M0(2131747881, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            nuaVar2.setCallback(new wh0(arrayList, (byte) 23));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(fma.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            nuaVar2.b(indexOf2, null, strArr);
                            view = nuaVar2;
                            break;
                        default:
                            view = new atb(context);
                            break;
                    }
                } else {
                    view = new iub(context);
                }
                return new md9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        jv7Var = new vj5(context);
                        break;
                    case 1:
                        jv7Var = new osb(context);
                        break;
                    case 2:
                        jv7Var = new ric(context, 6, 0, false);
                        break;
                    case 3:
                        jv7Var = new qsb(context, null);
                        break;
                    case 4:
                        jv7Var = new atb(context);
                        break;
                    case 5:
                        jv7Var = new iub(context);
                        break;
                    case 6:
                        nvbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        jv7Var = new jv7(this.e, 21, 64, true, nvbVar);
                        break;
                    case 7:
                    default:
                        jv7Var = new ksb(context);
                        break;
                    case 8:
                        ew7 ew7Var = new ew7(context);
                        ImageView imageView = new ImageView(context);
                        ew7Var.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        qwb.s(imageView, svb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        ew7Var.addView(imageView, n0f.d(24, 24.0f, (fg6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        jv7Var = ew7Var;
                        break;
                }
                return new md9(jv7Var);
        }
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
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
                    int b = ef9Var.b();
                    View view = ef9Var.a;
                    fw7 fw7Var = (b < 0 || b >= arrayList3.size()) ? null : (fw7) arrayList3.get(b);
                    if (fw7Var == null || fw7Var.c != 102) {
                        int i2 = ef9Var.f;
                        if (i2 == 0) {
                            ((vj5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((osb) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((qsb) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((iub) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
