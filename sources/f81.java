// default package

import android.animation.ValueAnimator;
import android.app.Activity;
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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f81 extends oa {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ f81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = rc9Var.b();
                h81 h81Var = (h81) this.f;
                if (b == h81Var.N || (((i = rc9Var.f) == 2 && h81Var.K > 0 && !h81Var.O) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            case 1:
                int i2 = rc9Var.f;
                if (i2 != 3 && i2 != 0 && i2 != 2 && i2 != 5 && i2 != 9 && i2 != 11) {
                    break;
                }
                break;
            default:
                int i3 = rc9Var.f;
                if (i3 != 0 && i3 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // vb9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((h81) eVar).j0.size();
            case 1:
                return ((yh4) eVar).T.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).M.size();
        }
    }

    @Override // vb9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((c81) ((h81) eVar).j0.get(i)).a;
            case 1:
                th4 th4Var = (th4) ((yh4) eVar).T.get(i);
                if (th4Var == null) {
                    return 3;
                }
                return th4Var.a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((dv7) arrayList.get(i)).a;
        }
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        long j;
        rre rreVar;
        String M0;
        int i2;
        byte b = this.d;
        e eVar = this.f;
        boolean z = false;
        z = false;
        switch (b) {
            case 0:
                h81 h81Var = (h81) eVar;
                ArrayList arrayList = h81Var.j0;
                c81 c81Var = (c81) arrayList.get(i);
                int i3 = rc9Var.f;
                View view = rc9Var.a;
                if (i3 == 0) {
                    pte pteVar = (pte) view;
                    if (i == h81Var.N) {
                        pteVar.c(rf6.M0(2131748035, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((hse) view).setText(pm.X2(c81Var.e));
                    break;
                } else if (i3 == 2) {
                    final v7b v7bVar = (v7b) view;
                    boolean z2 = h81Var.O;
                    long j2 = h81Var.e;
                    long j3 = h81Var.K;
                    long j4 = h81Var.M;
                    long j5 = h81Var.L;
                    gk4 gk4Var = v7bVar.M;
                    View view2 = v7bVar.x;
                    TextView textView = v7bVar.n;
                    TextView textView2 = v7bVar.h;
                    TextView textView3 = v7bVar.w;
                    pte pteVar2 = v7bVar.H;
                    v7bVar.e = z2;
                    TextView textView4 = v7bVar.r;
                    textView4.setText(rf6.a0("TotalDeviceFreeSize", null, 2131743386, pm.j0(j4, false, false)));
                    TextView textView5 = v7bVar.s;
                    long j6 = j5 - j4;
                    textView5.setText(rf6.a0("TotalDeviceSize", null, 2131743385, pm.j0(j6, false, false)));
                    if (z2) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        pteVar2.setVisibility(8);
                        v7bVar.I = 0.0f;
                        v7bVar.J = 0.0f;
                        if (gk4Var != null) {
                            gk4Var.c(textView3);
                        }
                    } else {
                        if (gk4Var != null) {
                            gk4Var.Q(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j3 > 0) {
                            view2.setVisibility(0);
                            pteVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            pteVar2.c(rf6.M0(2131751970, null), pm.j0(j3, false, false), false, true);
                            textView2.setText(rf6.a0("TelegramCacheSize", null, 2131743659, pm.j0(j3 + j2, false, false)));
                            j = j2;
                        } else {
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            j = j2;
                            textView.setText(rf6.a0("LocalDatabaseSize", null, 2131748405, pm.j0(j, false, false)));
                            view2.setVisibility(8);
                            pteVar2.setVisibility(8);
                        }
                        textView4.setVisibility(0);
                        textView5.setVisibility(0);
                        float f = j5;
                        float f2 = (j3 + j) / f;
                        float f3 = j6 / f;
                        if (v7bVar.I != f2) {
                            ValueAnimator valueAnimator = v7bVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(v7bVar.I, f2);
                            v7bVar.K = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: u7b
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    v7b v7bVar2 = v7bVar;
                                    v7bVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            v7bVar2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            v7bVar2.invalidate();
                                            break;
                                        default:
                                            v7bVar2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            v7bVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            v7bVar.K.start();
                        }
                        if (v7bVar.J != f3) {
                            ValueAnimator valueAnimator2 = v7bVar.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(v7bVar.J, f3);
                            v7bVar.L = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: u7b
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    v7b v7bVar2 = v7bVar;
                                    v7bVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            v7bVar2.I = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            v7bVar2.invalidate();
                                            break;
                                        default:
                                            v7bVar2.J = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            v7bVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            v7bVar.L.start();
                        }
                    }
                    bwe.X(pteVar2.getTextView(), ave.A6, null);
                    v7bVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    xi5 xi5Var = (xi5) view;
                    xi5Var.setText(((c81) arrayList.get(i)).d);
                    ((c81) arrayList.get(i)).getClass();
                    xi5Var.setTopMargin(15);
                    ((c81) arrayList.get(i)).getClass();
                    xi5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    rre rreVar2 = (rre) view;
                    e71 e71Var = h81Var.getMessagesController().n4;
                    int i4 = c81Var.c;
                    int size = e71Var.d(((c81) arrayList.get(i)).c).size();
                    String G = size > 0 ? rf6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f4 = e71.f(e71Var.c(i4));
                    if (((c81) arrayList.get(i)).c == 0) {
                        rreVar = rreVar2;
                        rreVar.r(rf6.M0(2131746286, null), f4, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else if (((c81) arrayList.get(i)).c == 1) {
                        rreVar = rreVar2;
                        rreVar.r(rf6.M0(2131749099, null), f4, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                    } else if (((c81) arrayList.get(i)).c == 2) {
                        rreVar = rreVar2;
                        rreVar.r(rf6.M0(2131752593, null), f4, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                    } else if (((c81) arrayList.get(i)).c == 3) {
                        rreVar = rreVar2;
                        rreVar.r(rf6.M0(2131752589, null), f4, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                    } else {
                        rreVar = rreVar2;
                    }
                    rreVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            h81Var.F0();
                            break;
                        case 10:
                            u71 u71Var = h81Var.b0;
                            if (u71Var != null && !h81Var.O) {
                                long j7 = h81Var.K;
                                boolean z3 = j7 > 0;
                                long j8 = h81Var.L;
                                u71Var.b(j8 <= 0 ? 0.0f : j7 / j8, (h81Var.M <= 0 || j8 <= 0) ? 0.0f : (j8 - r6) / j8, z3);
                                break;
                            }
                            break;
                        case 11:
                            bh2 bh2Var = (bh2) view;
                            int i5 = c81Var.f;
                            boolean v0 = i5 < 0 ? h81Var.v0() : h81Var.d[i5];
                            String str = c81Var.d;
                            int[] iArr = h81Var.Y;
                            int i6 = c81Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new xef(pm.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            bh2Var.e(spannableStringBuilder, pm.j0(c81Var.g, false, false), v0, c81Var.f >= 0 ? !c81Var.j : !h81Var.P, false);
                            int i8 = c81Var.h;
                            int i9 = ave.e7;
                            xg2 xg2Var = bh2Var.r;
                            if (xg2Var != null) {
                                xg2Var.b(i8, i8, i9);
                            }
                            bh2Var.setCollapsed(c81Var.f < 0 ? Boolean.valueOf(h81Var.P) : null);
                            if (c81Var.f == -1) {
                                bh2Var.d(new d81(this, z ? (byte) 1 : (byte) 0), new s(this, bh2Var, (byte) 27));
                            } else {
                                bh2Var.d(null, null);
                            }
                            bh2Var.setPad(c81Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            case 1:
                yh4 yh4Var = (yh4) eVar;
                ArrayList arrayList2 = yh4Var.T;
                th4 th4Var = (th4) arrayList2.get(i);
                if (th4Var != null) {
                    int i10 = i + 1;
                    boolean z4 = (i10 >= arrayList2.size() || (i2 = ((th4) arrayList2.get(i10)).a) == 3 || i2 == 6) ? false : true;
                    int i11 = rc9Var.f;
                    View view3 = rc9Var.a;
                    if (i11 == 0) {
                        xi5 xi5Var2 = (xi5) view3;
                        boolean z5 = th4Var.f;
                        String str2 = th4Var.d;
                        if (!z5) {
                            xi5Var2.setText(str2);
                            break;
                        } else {
                            xi5Var2.setText(yh4.M0(0, str2, false));
                            break;
                        }
                    } else if (i11 == 1) {
                        whf whfVar = (whf) view3;
                        String str3 = th4Var.i;
                        if (str3 == null) {
                            long j9 = th4Var.h;
                            if (j9 <= 0) {
                                iqb O0 = yh4Var.getMessagesController().O0(Long.valueOf(-j9));
                                if (O0 != null) {
                                    if (gd2.Y(O0)) {
                                        M0 = rf6.M0(2131751913, null);
                                    } else if (O0.participants_count != 0) {
                                        boolean V = gd2.V(O0);
                                        int i12 = O0.participants_count;
                                        M0 = V ? rf6.H(',', "Subscribers", i12) : rf6.H(',', "Members", i12);
                                    } else {
                                        M0 = !gd2.t0(O0) ? (!gd2.T(O0) || O0.megagroup) ? rf6.M0(2131748247, null) : rf6.M0(2131752258, null) : (!gd2.T(O0) || O0.megagroup) ? rf6.M0(2131748244, null) : rf6.M0(2131752247, null);
                                    }
                                    whfVar.e(O0, null, M0, z4);
                                    break;
                                }
                            } else {
                                s8d b22 = yh4Var.getMessagesController().b2(Long.valueOf(j9));
                                if (b22 != null) {
                                    whfVar.e(b22, null, b22.bot ? rf6.M0(2131753111, null) : b22.contact ? rf6.M0(2131750715, null) : rf6.M0(2131750642, null), z4);
                                    break;
                                }
                            }
                        } else {
                            whfVar.e(str3, th4Var.d, null, z4);
                            break;
                        }
                    } else if (i11 == 4) {
                        kh4 kh4Var = (kh4) view3;
                        boolean z6 = th4Var.l;
                        ImageView imageView = kh4Var.a;
                        TextView textView6 = kh4Var.b;
                        bwe.s(imageView, z6 ? ave.k7 : ave.i6, null, PorterDuff.Mode.MULTIPLY);
                        bwe.X(textView6, z6 ? ave.j7 : ave.k6, null);
                        int i13 = th4Var.k;
                        String str4 = th4Var.d;
                        ImageView imageView2 = kh4Var.a;
                        int i14 = rf6.a0 ? -1 : 1;
                        if (i13 == 0) {
                            imageView2.setVisibility(8);
                        } else {
                            imageView2.setVisibility(0);
                            imageView2.setImageResource(i13);
                        }
                        if (rf6.a0) {
                            ((ViewGroup.MarginLayoutParams) textView6.getLayoutParams()).rightMargin = pm.M(i13 == 0 ? 24.0f : 72.0f);
                        } else {
                            ((ViewGroup.MarginLayoutParams) textView6.getLayoutParams()).leftMargin = pm.M(i13 == 0 ? 24.0f : 72.0f);
                        }
                        textView6.setText(str4);
                        if (!z4 && i13 != 0) {
                            z = true;
                        }
                        Boolean bool = kh4Var.e;
                        if (bool == null || bool.booleanValue() != z) {
                            kh4Var.e = Boolean.valueOf(z);
                            if (kh4Var.c == i13) {
                                textView6.clearAnimation();
                                textView6.animate().translationX(z ? pm.M(i14 * (-7)) : 0.0f).setDuration(180L).setInterpolator(t43.h).start();
                            } else {
                                textView6.setTranslationX(z ? pm.M(i14 * (-7)) : 0.0f);
                            }
                        }
                        kh4Var.d = z4;
                        kh4Var.setWillNotDraw(!z4);
                        kh4Var.c = i13;
                        break;
                    } else {
                        switch (i11) {
                            case 6:
                                ((hse) view3).setText(th4Var.d);
                                break;
                            case 7:
                                ((oh4) view3).c(th4Var.m, z4);
                                break;
                            case 8:
                                mh4 mh4Var = (mh4) view3;
                                if (mh4Var.c != z4) {
                                    mh4Var.c = z4;
                                    mh4Var.setWillNotDraw(!z4);
                                    break;
                                }
                                break;
                            case 9:
                                rh4 rh4Var = (rh4) view3;
                                yh4Var.M = rh4Var;
                                rh4Var.e(pn.cloneSpans(yh4Var.x, -1, rh4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                yh4Var.M.d(yh4Var.getUserConfig().p() ? yh4Var.I : -1, false);
                                yh4Var.M.setText(rf6.M0(2131750540, null));
                                break;
                            case 10:
                                r98 r98Var = (r98) view3;
                                r98Var.setCloseAsLock(!yh4Var.getUserConfig().p());
                                r98Var.a(yh4Var.getUserConfig().p() ? yh4Var.I : -1, false);
                                r98Var.setOnColorClick(new mw1(this, r98Var, (byte) 23));
                                break;
                            case 11:
                                sh4 sh4Var = (sh4) view3;
                                yh4Var.N = sh4Var;
                                sh4Var.setText(th4Var.d);
                                ek ekVar = sh4Var.r;
                                ekVar.setText(th4Var.e);
                                ekVar.setOnClickListener(th4Var.c);
                                break;
                        }
                    }
                }
                break;
            default:
                ArrayList arrayList3 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList3.size()) {
                    dv7 dv7Var = (dv7) arrayList3.get(i);
                    int i15 = i + 1;
                    boolean z7 = i15 < arrayList3.size() && ((dv7) arrayList3.get(i15)).a != 4;
                    int i16 = rc9Var.f;
                    View view4 = rc9Var.a;
                    switch (i16) {
                        case 0:
                            ((xi5) view4).setText(dv7Var.e);
                            break;
                        case 1:
                            ((vre) view4).f(String.valueOf(dv7Var.e), dv7Var.i, z7);
                            break;
                        case 2:
                            ((whf) view4).f(dv7Var.g, null, z7);
                            break;
                        case 3:
                            ((xre) view4).b(dv7Var.h, String.valueOf(dv7Var.e), z7);
                            break;
                        case 4:
                            hse hseVar = (hse) view4;
                            if (dv7Var.e != null) {
                                hseVar.setFixedSize(0);
                                hseVar.setText(dv7Var.e);
                                break;
                            } else {
                                hseVar.setFixedSize(12);
                                hseVar.setText(null);
                                break;
                            }
                        case 5:
                            ((pte) view4).c(dv7Var.e, dv7Var.f, false, z7);
                            break;
                        case 6:
                            iu7 iu7Var = (iu7) view4;
                            iu7Var.setDrawLine(true);
                            iu7Var.setChecked(dv7Var.i);
                            iu7Var.b(dv7Var.e, dv7Var.f, dv7Var.d, dv7Var.i, 0, false, z7, true);
                            break;
                        case 7:
                            rre rreVar3 = (rre) view4;
                            if (dv7Var.d != 0) {
                                rreVar3.g(ave.p6, ave.o6);
                                rreVar3.o(dv7Var.d, String.valueOf(dv7Var.e), z7);
                                break;
                            } else {
                                rreVar3.g(-1, ave.j7);
                                rreVar3.k(String.valueOf(dv7Var.e), z7);
                                break;
                            }
                        case 8:
                            cv7 cv7Var = (cv7) view4;
                            cv7Var.g(ave.p6, ave.o6);
                            String str5 = dv7Var.e;
                            qp8.u(cv7Var.e0.animate().rotation(dv7Var.d == 1 ? 0.0f : 180.0f), t43.h, 340L);
                            cv7Var.k(str5, z7);
                            break;
                    }
                }
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        wue wueVar;
        int i2;
        View view3;
        int i3;
        int i4;
        int i5;
        wue wueVar2;
        wue wueVar3;
        wue wueVar4;
        FrameLayout iu7Var;
        byte b = this.d;
        byte b2 = 15;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                h81 h81Var = (h81) eVar;
                if (i != 0) {
                    byte b3 = 26;
                    switch (i) {
                        case 2:
                            v7b v7bVar = new v7b(context);
                            Paint paint = new Paint(1);
                            v7bVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            v7bVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            v7bVar.c = paint4;
                            v7bVar.d = new Paint();
                            gf1 gf1Var = new gf1(ws7.w3, ws7.d4);
                            v7bVar.P = gf1Var;
                            v7bVar.setWillNotDraw(false);
                            gf1Var.k = false;
                            paint.setStrokeWidth(pm.M(6.0f));
                            paint2.setStrokeWidth(pm.M(6.0f));
                            paint3.setStrokeWidth(pm.M(6.0f));
                            paint4.setStrokeWidth(pm.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            ti8 ti8Var = new ti8((byte) 15, context, v7bVar);
                            v7bVar.f = ti8Var;
                            v7bVar.addView(ti8Var, g2i.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            v7bVar.addView(linearLayout, g2i.c(-2.0f, -1));
                            yi8 yi8Var = new yi8(context, (byte) 19);
                            linearLayout.addView(yi8Var, g2i.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            v7bVar.w = textView;
                            int i6 = ave.s6;
                            bwe.X(textView, i6, null);
                            String M0 = rf6.M0(2131752586, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                gk4 gk4Var = new gk4(textView);
                                v7bVar.M = gk4Var;
                                gk4Var.a0(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            v7bVar.h = textView2;
                            textView2.setCompoundDrawablePadding(pm.M(6.0f));
                            bwe.X(textView2, i6, null);
                            TextView textView3 = new TextView(context);
                            v7bVar.n = textView3;
                            textView3.setCompoundDrawablePadding(pm.M(6.0f));
                            bwe.X(textView3, i6, null);
                            TextView textView4 = new TextView(context);
                            v7bVar.r = textView4;
                            textView4.setCompoundDrawablePadding(pm.M(6.0f));
                            bwe.X(textView4, i6, null);
                            TextView textView5 = new TextView(context);
                            v7bVar.s = textView5;
                            textView5.setCompoundDrawablePadding(pm.M(6.0f));
                            bwe.X(textView5, i6, null);
                            v7bVar.y = ave.v0(null, ave.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(ave.I(pm.M(10.0f), v7bVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(pm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(ave.I(pm.M(10.0f), en2.p(v7bVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(pm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(ave.I(pm.M(10.0f), en2.p(v7bVar.y, ws7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(pm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(ave.I(pm.M(10.0f), v7bVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(pm.M(6.0f));
                            yi8Var.addView(textView, g2i.c(-2.0f, -2));
                            yi8Var.addView(textView3, g2i.c(-2.0f, -2));
                            yi8Var.addView(textView2, g2i.c(-2.0f, -2));
                            yi8Var.addView(textView5, g2i.c(-2.0f, -2));
                            yi8Var.addView(textView4, g2i.c(-2.0f, -2));
                            View view4 = new View(v7bVar.getContext());
                            v7bVar.x = view4;
                            linearLayout.addView(view4, g2i.t(-1, -2, 0, 21, 0, 0, 0));
                            view4.getLayoutParams().height = 1;
                            bwe.h(ave.X6, null, view4);
                            pte pteVar = new pte(v7bVar.getContext());
                            v7bVar.H = pteVar;
                            linearLayout.addView(pteVar, g2i.o(-1, -2));
                            view = v7bVar;
                            break;
                        case 3:
                            view = new xi5(context);
                            break;
                        case 4:
                            fqa fqaVar = new fqa(context, null);
                            fqaVar.setCallback(new jn0((byte) 17));
                            int i7 = oia.E;
                            fqaVar.b(i7 == 3 ? 0 : i7 + 1, null, rf6.G(3, "Days", new Object[0]), rf6.G(1, "Weeks", new Object[0]), rf6.G(1, "Months", new Object[0]), rf6.M0(2131748701, null));
                            view = fqaVar;
                            break;
                        case 5:
                            view = new g81(h81Var.getParentActivity(), h81Var.getResourceProvider());
                            break;
                        case 6:
                            zm4 zm4Var = new zm4(h81Var.getParentActivity(), null);
                            zm4Var.setIsSingleCell(true);
                            zm4Var.setItemsCount(3);
                            zm4Var.setIgnoreHeightCheck(true);
                            zm4Var.setViewType(25);
                            view = zm4Var;
                            break;
                        case 7:
                            view = new rre(context);
                            break;
                        case 8:
                            ona onaVar = h81Var.f0;
                            onaVar.getClass();
                            View ti8Var2 = new ti8((byte) 12, context, onaVar);
                            ti8Var2.setTag(-33024);
                            ti8Var2.setLayoutParams(new dc9(-1, -1));
                            view2 = ti8Var2;
                            view = view2;
                            break;
                        case 9:
                            e81 e81Var = new e81(this, context);
                            h81Var.a0 = e81Var;
                            e81Var.setTag(-33024);
                            view2 = e81Var;
                            view = view2;
                            break;
                        case 10:
                            u71 u71Var = new u71(h81Var, context);
                            h81Var.b0 = u71Var;
                            u71Var.setTag(-33024);
                            view = u71Var;
                            break;
                        case 11:
                            view = new bh2(4, 21, h81Var.getResourceProvider(), this.e, false);
                            break;
                        case 12:
                            zm4 zm4Var2 = new zm4(h81Var.getParentActivity(), null);
                            zm4Var2.setIsSingleCell(true);
                            zm4Var2.setItemsCount(1);
                            zm4Var2.setIgnoreHeightCheck(true);
                            zm4Var2.setViewType(26);
                            view = zm4Var2;
                            break;
                        case 13:
                            y71 y71Var = new y71(h81Var, context);
                            h81Var.c0 = y71Var;
                            view = y71Var;
                            break;
                        case 14:
                            fqa fqaVar2 = new fqa(context, null);
                            float f = ((int) ((h81Var.L / 1024) / 1024)) / 1000.0f;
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
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                if (((Integer) arrayList.get(i8)).intValue() == 1) {
                                    strArr[i8] = "300 MB";
                                } else if (((Integer) arrayList.get(i8)).intValue() == Integer.MAX_VALUE) {
                                    strArr[i8] = rf6.M0(2131747738, null);
                                } else {
                                    strArr[i8] = String.format("%d GB", arrayList.get(i8));
                                }
                            }
                            fqaVar2.setCallback(new uf0(arrayList, b3));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(oia.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            fqaVar2.b(indexOf2, null, strArr);
                            view = fqaVar2;
                            break;
                        default:
                            view = new hse(context);
                            break;
                    }
                } else {
                    view = new pte(context);
                }
                return new bb9(view);
            case 1:
                yh4 yh4Var = (yh4) eVar;
                switch (i) {
                    case 0:
                        view3 = new xi5(context, 22);
                        break;
                    case 1:
                        whf whfVar = new whf(context, 6, 0, false);
                        whfVar.setSelfAsSavedMessages(true);
                        view3 = whfVar;
                        break;
                    case 2:
                        cqa cqaVar = (cqa) yh4Var.fragmentView;
                        String M02 = rf6.M0(2131750655, null);
                        wueVar = ((e) yh4Var).resourceProvider;
                        vh4 vh4Var = new vh4(this.e, cqaVar, M02, false, 12, wueVar);
                        yh4Var.O = vh4Var;
                        vh4Var.r = false;
                        vh4Var.s = true;
                        lv3 lv3Var = vh4Var.b;
                        lv3Var.getEditText().setEmojiColor(Integer.valueOf(yh4Var.getThemedColor(ave.xi)));
                        lv3Var.setEmojiViewCacheType(25);
                        lv3Var.setText(yh4Var.x);
                        i2 = ((e) yh4Var).currentAccount;
                        en.r(i2, yh4Var.y);
                        xv3 editText = lv3Var.getEditText();
                        editText.addTextChangedListener(new tj());
                        editText.addTextChangedListener(new u(this, (byte) 28));
                        editText.setPadding(pm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                        lv3Var.getEditText().setImeOptions(268435462);
                        view3 = vh4Var;
                        break;
                    case 3:
                        view3 = new iga(context, (dd8) null);
                        break;
                    case 4:
                        kh4 kh4Var = new kh4(context);
                        kh4Var.d = true;
                        kh4Var.e = null;
                        ImageView imageView = new ImageView(context);
                        kh4Var.a = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        kh4Var.addView(imageView, g2i.d(24, 24.0f, (rf6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                        TextView textView6 = new TextView(context);
                        kh4Var.b = textView6;
                        textView6.setTextSize(1, 16.0f);
                        textView6.setLines(1);
                        textView6.setSingleLine();
                        int i9 = 24;
                        if (rf6.a0) {
                            i3 = 24;
                            i9 = 0;
                        } else {
                            i3 = 0;
                        }
                        textView6.setPadding(i3, 0, i9, 0);
                        textView6.setGravity(rf6.a0 ? 5 : 3);
                        boolean z = rf6.a0;
                        kh4Var.addView(textView6, g2i.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                        view3 = kh4Var;
                        break;
                    case 5:
                        ke keVar = new ke(context, (byte) 23);
                        d79 d79Var = new d79(context);
                        keVar.b = d79Var;
                        d79Var.f(R.raw.filter_new, 100, 100, null);
                        d79Var.setScaleType(ImageView.ScaleType.CENTER);
                        d79Var.d();
                        keVar.addView(d79Var, g2i.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                        d79Var.setOnClickListener(new dg3(keVar, b2));
                        view3 = keVar;
                        break;
                    case 6:
                    default:
                        view3 = new hse(context);
                        break;
                    case 7:
                        i4 = ((e) yh4Var).currentAccount;
                        view3 = new oh4(this, this.e, yh4Var, i4, yh4Var.r.a);
                        break;
                    case 8:
                        view3 = new mh4(context);
                        break;
                    case 9:
                        view3 = new rh4(yh4Var, context);
                        break;
                    case 10:
                        Activity parentActivity = yh4Var.getParentActivity();
                        i5 = ((e) yh4Var).currentAccount;
                        wueVar2 = ((e) yh4Var).resourceProvider;
                        view3 = new r98(2, i5, wueVar2, parentActivity);
                        break;
                    case 11:
                        wueVar3 = ((e) yh4Var).resourceProvider;
                        view3 = new sh4(context, wueVar3);
                        break;
                }
                return new bb9(view3);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        iu7Var = new xi5(context);
                        break;
                    case 1:
                        iu7Var = new vre(context);
                        break;
                    case 2:
                        iu7Var = new whf(context, 6, 0, false);
                        break;
                    case 3:
                        iu7Var = new xre(context, null);
                        break;
                    case 4:
                        iu7Var = new hse(context);
                        break;
                    case 5:
                        iu7Var = new pte(context);
                        break;
                    case 6:
                        wueVar4 = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        iu7Var = new iu7(21, 64, wueVar4, this.e, true);
                        break;
                    case 7:
                    default:
                        iu7Var = new rre(context);
                        break;
                    case 8:
                        cv7 cv7Var = new cv7(context);
                        ImageView imageView2 = new ImageView(context);
                        cv7Var.e0 = imageView2;
                        imageView2.setScaleType(ImageView.ScaleType.CENTER);
                        bwe.s(imageView2, ave.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView2.setImageResource(R.drawable.msg_expand);
                        cv7Var.addView(imageView2, g2i.d(24, 24.0f, (rf6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        iu7Var = cv7Var;
                        break;
                }
                return new bb9(iu7Var);
        }
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        boolean y;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 1:
                int i = rc9Var.f;
                if (i != 2 && i == 9) {
                    yh4 yh4Var = (yh4) eVar;
                    ((rh4) rc9Var.a).e(pn.cloneSpans(yh4Var.x, -1, yh4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    break;
                }
                break;
            case 2:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                int i2 = notificationsCustomSettingsActivity.s;
                if (i2 == 3 || ((arrayList2 = notificationsCustomSettingsActivity.x) != null && arrayList2.isEmpty())) {
                    if (i2 == 3) {
                        Boolean bool = notificationsCustomSettingsActivity.n;
                        y = bool == null || bool.booleanValue() || !((arrayList = notificationsCustomSettingsActivity.x) == null || arrayList.isEmpty());
                    } else {
                        y = notificationsCustomSettingsActivity.getNotificationsController().y(i2);
                    }
                    int b2 = rc9Var.b();
                    View view = rc9Var.a;
                    dv7 dv7Var = (b2 < 0 || b2 >= arrayList3.size()) ? null : (dv7) arrayList3.get(b2);
                    if (dv7Var == null || dv7Var.c != 102) {
                        int i3 = rc9Var.f;
                        if (i3 == 0) {
                            ((xi5) view).a(null, y);
                            break;
                        } else if (i3 == 1) {
                            ((vre) view).e(null, y);
                            break;
                        } else if (i3 == 3) {
                            ((xre) view).a(null, y);
                            break;
                        } else if (i3 == 5) {
                            ((pte) view).a(null, y);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // vb9
    public final void z(rc9 rc9Var) {
        switch (this.d) {
            case 1:
                if (rc9Var.f == 2) {
                    nv3 nv3Var = (nv3) rc9Var.a;
                    nv3Var.b.m(true);
                    nv3Var.b.l();
                    break;
                }
                break;
        }
    }
}
