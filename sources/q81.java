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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q81 extends ma {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ q81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = kg9Var.b();
                s81 s81Var = (s81) this.f;
                if (b == s81Var.N || (((i = kg9Var.f) == 2 && s81Var.K > 0 && !s81Var.O) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = kg9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // of9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((s81) eVar).j0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).M.size();
        }
    }

    @Override // of9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((n81) ((s81) eVar).j0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((fy7) arrayList.get(i)).a;
        }
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2;
        tfe tfeVar;
        byte b = this.d;
        e eVar = this.f;
        byte b2 = 0;
        switch (b) {
            case 0:
                s81 s81Var = (s81) eVar;
                ArrayList arrayList = s81Var.j0;
                n81 n81Var = (n81) arrayList.get(i);
                int i3 = kg9Var.f;
                View view = kg9Var.a;
                if (i3 == 0) {
                    rhe rheVar = (rhe) view;
                    if (i == s81Var.N) {
                        rheVar.c(ki6.M0(2131748068, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((jge) view).setText(nm.X2(n81Var.e));
                    break;
                } else if (i3 == 2) {
                    final fdb fdbVar = (fdb) view;
                    boolean z = s81Var.O;
                    long j = s81Var.e;
                    long j2 = s81Var.K;
                    long j3 = s81Var.M;
                    long j4 = s81Var.L;
                    sm4 sm4Var = fdbVar.M;
                    View view2 = fdbVar.x;
                    TextView textView = fdbVar.n;
                    TextView textView2 = fdbVar.h;
                    TextView textView3 = fdbVar.w;
                    rhe rheVar2 = fdbVar.H;
                    fdbVar.e = z;
                    TextView textView4 = fdbVar.r;
                    textView4.setText(ki6.a0("TotalDeviceFreeSize", null, 2131743422, nm.j0(j3, false, false)));
                    TextView textView5 = fdbVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(ki6.a0("TotalDeviceSize", null, 2131743421, nm.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        rheVar2.setVisibility(8);
                        fdbVar.I = 0.0f;
                        fdbVar.J = 0.0f;
                        if (sm4Var != null) {
                            sm4Var.c(textView3);
                        }
                    } else {
                        if (sm4Var != null) {
                            sm4Var.J(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            rheVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            rheVar2.c(ki6.M0(2131751970, null), nm.j0(j2, false, false), false, true);
                            textView2.setText(ki6.a0("TelegramCacheSize", null, 2131743695, nm.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(ki6.a0("LocalDatabaseSize", null, 2131748408, nm.j0(j, false, false)));
                            view2.setVisibility(8);
                            rheVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (fdbVar.I != f3) {
                            ValueAnimator valueAnimator = fdbVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b3 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fdbVar.I, f3);
                            fdbVar.K = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: edb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b4 = b3;
                                    fdb fdbVar2 = fdbVar;
                                    fdbVar2.getClass();
                                    switch (b4) {
                                        case 0:
                                            fdbVar2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            fdbVar2.invalidate();
                                            break;
                                        default:
                                            fdbVar2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            fdbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            fdbVar.K.start();
                        }
                        if (fdbVar.J != f4) {
                            ValueAnimator valueAnimator2 = fdbVar.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b4 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fdbVar.J, f4);
                            fdbVar.L = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: edb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b42 = b4;
                                    fdb fdbVar2 = fdbVar;
                                    fdbVar2.getClass();
                                    switch (b42) {
                                        case 0:
                                            fdbVar2.I = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            fdbVar2.invalidate();
                                            break;
                                        default:
                                            fdbVar2.J = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            fdbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            fdbVar.L.start();
                        }
                    }
                    cke.X(rheVar2.getTextView(), aje.A6, null);
                    fdbVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    zl5 zl5Var = (zl5) view;
                    zl5Var.setText(((n81) arrayList.get(i)).d);
                    ((n81) arrayList.get(i)).getClass();
                    zl5Var.setTopMargin(15);
                    ((n81) arrayList.get(i)).getClass();
                    zl5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    tfe tfeVar2 = (tfe) view;
                    p71 p71Var = s81Var.getMessagesController().n4;
                    int i4 = n81Var.c;
                    int size = p71Var.d(((n81) arrayList.get(i)).c).size();
                    String G = size > 0 ? ki6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = p71.f(p71Var.c(i4));
                    if (((n81) arrayList.get(i)).c == 0) {
                        tfeVar = tfeVar2;
                        tfeVar.r(ki6.M0(2131746319, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        tfeVar = tfeVar2;
                        if (((n81) arrayList.get(i)).c == 1) {
                            tfeVar.r(ki6.M0(2131749099, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((n81) arrayList.get(i)).c == 2) {
                            tfeVar.r(ki6.M0(2131752593, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((n81) arrayList.get(i)).c == 3) {
                            tfeVar.r(ki6.M0(2131752589, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    tfeVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            s81Var.G0();
                            break;
                        case 10:
                            f81 f81Var = s81Var.b0;
                            if (f81Var != null && !s81Var.O) {
                                long j6 = s81Var.K;
                                boolean z2 = j6 > 0;
                                long j7 = s81Var.L;
                                f81Var.b(j7 <= 0 ? 0.0f : j6 / j7, (s81Var.M <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            ni2 ni2Var = (ni2) view;
                            int i5 = n81Var.f;
                            boolean w0 = i5 < 0 ? s81Var.w0() : s81Var.d[i5];
                            String str = n81Var.d;
                            int[] iArr = s81Var.Y;
                            int i6 = n81Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new a3f(nm.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            ni2Var.e(spannableStringBuilder, nm.j0(n81Var.g, false, false), w0, n81Var.f >= 0 ? !n81Var.j : !s81Var.P, false);
                            int i8 = n81Var.h;
                            int i9 = aje.e7;
                            ji2 ji2Var = ni2Var.r;
                            if (ji2Var != null) {
                                ji2Var.b(i8, i8, i9);
                            }
                            ni2Var.setCollapsed(n81Var.f < 0 ? Boolean.valueOf(s81Var.P) : null);
                            if (n81Var.f == -1) {
                                ni2Var.d(new o81(this, b2), new s(this, ni2Var, (byte) 27));
                            } else {
                                ni2Var.d(null, null);
                            }
                            ni2Var.setPad(n81Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList2.size()) {
                    fy7 fy7Var = (fy7) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((fy7) arrayList2.get(i10)).a != 4;
                    int i11 = kg9Var.f;
                    View view3 = kg9Var.a;
                    switch (i11) {
                        case 0:
                            ((zl5) view3).setText(fy7Var.e);
                            break;
                        case 1:
                            ((xfe) view3).f(String.valueOf(fy7Var.e), fy7Var.i, z3);
                            break;
                        case 2:
                            ((y5f) view3).f(fy7Var.g, null, z3);
                            break;
                        case 3:
                            ((zfe) view3).b(fy7Var.h, String.valueOf(fy7Var.e), z3);
                            break;
                        case 4:
                            jge jgeVar = (jge) view3;
                            if (fy7Var.e != null) {
                                jgeVar.setFixedSize(0);
                                jgeVar.setText(fy7Var.e);
                                break;
                            } else {
                                jgeVar.setFixedSize(12);
                                jgeVar.setText(null);
                                break;
                            }
                        case 5:
                            ((rhe) view3).c(fy7Var.e, fy7Var.f, false, z3);
                            break;
                        case 6:
                            kx7 kx7Var = (kx7) view3;
                            kx7Var.setDrawLine(true);
                            kx7Var.setChecked(fy7Var.i);
                            kx7Var.b(fy7Var.e, fy7Var.f, fy7Var.d, fy7Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            tfe tfeVar3 = (tfe) view3;
                            if (fy7Var.d != 0) {
                                tfeVar3.g(aje.p6, aje.o6);
                                tfeVar3.o(fy7Var.d, String.valueOf(fy7Var.e), z3);
                                break;
                            } else {
                                tfeVar3.g(-1, aje.j7);
                                tfeVar3.k(String.valueOf(fy7Var.e), z3);
                                break;
                            }
                        case 8:
                            ey7 ey7Var = (ey7) view3;
                            ey7Var.g(aje.p6, aje.o6);
                            String str2 = fy7Var.e;
                            vs8.u(ey7Var.e0.animate().rotation(fy7Var.d == 1 ? 0.0f : 180.0f), h63.h, 340L);
                            ey7Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        wie wieVar;
        FrameLayout kx7Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                s81 s81Var = (s81) eVar;
                if (i != 0) {
                    byte b2 = 26;
                    switch (i) {
                        case 2:
                            fdb fdbVar = new fdb(context);
                            Paint paint = new Paint(1);
                            fdbVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            fdbVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            fdbVar.c = paint4;
                            fdbVar.d = new Paint();
                            uf1 uf1Var = new uf1(yv7.w3, yv7.d4);
                            fdbVar.P = uf1Var;
                            fdbVar.setWillNotDraw(false);
                            uf1Var.k = false;
                            paint.setStrokeWidth(nm.M(6.0f));
                            paint2.setStrokeWidth(nm.M(6.0f));
                            paint3.setStrokeWidth(nm.M(6.0f));
                            paint4.setStrokeWidth(nm.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            cu8 cu8Var = new cu8((byte) 13, context, fdbVar);
                            fdbVar.f = cu8Var;
                            fdbVar.addView(cu8Var, nqh.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            fdbVar.addView(linearLayout, nqh.c(-2.0f, -1));
                            am8 am8Var = new am8(context, (byte) 19);
                            linearLayout.addView(am8Var, nqh.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            fdbVar.w = textView;
                            int i2 = aje.s6;
                            cke.X(textView, i2, null);
                            String M0 = ki6.M0(2131752586, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                sm4 sm4Var = new sm4(textView);
                                fdbVar.M = sm4Var;
                                sm4Var.S(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            fdbVar.h = textView2;
                            textView2.setCompoundDrawablePadding(nm.M(6.0f));
                            cke.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            fdbVar.n = textView3;
                            textView3.setCompoundDrawablePadding(nm.M(6.0f));
                            cke.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            fdbVar.r = textView4;
                            textView4.setCompoundDrawablePadding(nm.M(6.0f));
                            cke.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            fdbVar.s = textView5;
                            textView5.setCompoundDrawablePadding(nm.M(6.0f));
                            cke.X(textView5, i2, null);
                            fdbVar.y = aje.v0(null, aje.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(aje.I(nm.M(10.0f), fdbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(nm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(aje.I(nm.M(10.0f), ro2.p(fdbVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(nm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(aje.I(nm.M(10.0f), ro2.p(fdbVar.y, yv7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(nm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(aje.I(nm.M(10.0f), fdbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(nm.M(6.0f));
                            am8Var.addView(textView, nqh.c(-2.0f, -2));
                            am8Var.addView(textView3, nqh.c(-2.0f, -2));
                            am8Var.addView(textView2, nqh.c(-2.0f, -2));
                            am8Var.addView(textView5, nqh.c(-2.0f, -2));
                            am8Var.addView(textView4, nqh.c(-2.0f, -2));
                            View view3 = new View(fdbVar.getContext());
                            fdbVar.x = view3;
                            linearLayout.addView(view3, nqh.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            cke.h(aje.X6, null, view3);
                            rhe rheVar = new rhe(fdbVar.getContext());
                            fdbVar.H = rheVar;
                            linearLayout.addView(rheVar, nqh.o(-1, -2));
                            view = fdbVar;
                            break;
                        case 3:
                            view = new zl5(context);
                            break;
                        case 4:
                            cva cvaVar = new cva(context, null);
                            cvaVar.setCallback(new pn0((byte) 17));
                            int i3 = fna.E;
                            cvaVar.b(i3 == 3 ? 0 : i3 + 1, null, ki6.G(3, "Days", new Object[0]), ki6.G(1, "Weeks", new Object[0]), ki6.G(1, "Months", new Object[0]), ki6.M0(2131748701, null));
                            view = cvaVar;
                            break;
                        case 5:
                            view = new r81(s81Var.getParentActivity(), s81Var.getResourceProvider());
                            break;
                        case 6:
                            kp4 kp4Var = new kp4(s81Var.getParentActivity(), null);
                            kp4Var.setIsSingleCell(true);
                            kp4Var.setItemsCount(3);
                            kp4Var.setIgnoreHeightCheck(true);
                            kp4Var.setViewType(25);
                            view = kp4Var;
                            break;
                        case 7:
                            view = new tfe(context);
                            break;
                        case 8:
                            msa msaVar = s81Var.f0;
                            msaVar.getClass();
                            View cu8Var2 = new cu8((byte) 10, context, msaVar);
                            cu8Var2.setTag(-33024);
                            cu8Var2.setLayoutParams(new wf9(-1, -1));
                            view2 = cu8Var2;
                            view = view2;
                            break;
                        case 9:
                            p81 p81Var = new p81(this, context);
                            s81Var.a0 = p81Var;
                            p81Var.setTag(-33024);
                            view2 = p81Var;
                            view = view2;
                            break;
                        case 10:
                            f81 f81Var = new f81(s81Var, context);
                            s81Var.b0 = f81Var;
                            f81Var.setTag(-33024);
                            view = f81Var;
                            break;
                        case 11:
                            view = new ni2(4, 21, s81Var.getResourceProvider(), this.e, false);
                            break;
                        case 12:
                            kp4 kp4Var2 = new kp4(s81Var.getParentActivity(), null);
                            kp4Var2.setIsSingleCell(true);
                            kp4Var2.setItemsCount(1);
                            kp4Var2.setIgnoreHeightCheck(true);
                            kp4Var2.setViewType(26);
                            view = kp4Var2;
                            break;
                        case 13:
                            j81 j81Var = new j81(s81Var, context);
                            s81Var.c0 = j81Var;
                            view = j81Var;
                            break;
                        case 14:
                            cva cvaVar2 = new cva(context, null);
                            float f = ((int) ((s81Var.L / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i4] = ki6.M0(2131747771, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            cvaVar2.setCallback(new ag0(arrayList, b2));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(fna.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            cvaVar2.b(indexOf2, null, strArr);
                            view = cvaVar2;
                            break;
                        default:
                            view = new jge(context);
                            break;
                    }
                } else {
                    view = new rhe(context);
                }
                return new ue9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        kx7Var = new zl5(context);
                        break;
                    case 1:
                        kx7Var = new xfe(context);
                        break;
                    case 2:
                        kx7Var = new y5f(context, 6, 0, false);
                        break;
                    case 3:
                        kx7Var = new zfe(context, null);
                        break;
                    case 4:
                        kx7Var = new jge(context);
                        break;
                    case 5:
                        kx7Var = new rhe(context);
                        break;
                    case 6:
                        wieVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        kx7Var = new kx7(21, 64, wieVar, this.e, true);
                        break;
                    case 7:
                    default:
                        kx7Var = new tfe(context);
                        break;
                    case 8:
                        ey7 ey7Var = new ey7(context);
                        ImageView imageView = new ImageView(context);
                        ey7Var.e0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        cke.s(imageView, aje.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        ey7Var.addView(imageView, nqh.d(24, 24.0f, (ki6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        kx7Var = ey7Var;
                        break;
                }
                return new ue9(kx7Var);
        }
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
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
                    int b = kg9Var.b();
                    View view = kg9Var.a;
                    fy7 fy7Var = (b < 0 || b >= arrayList3.size()) ? null : (fy7) arrayList3.get(b);
                    if (fy7Var == null || fy7Var.c != 102) {
                        int i2 = kg9Var.f;
                        if (i2 == 0) {
                            ((zl5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((xfe) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((zfe) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((rhe) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
