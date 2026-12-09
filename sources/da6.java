// default package

import android.animation.LayoutTransition;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class da6 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final un0 c;
    public LinearLayout d;
    public final /* synthetic */ fa6 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0d3d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0d5e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0d8a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0d74  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0d4f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0ba3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0baa  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0bfa  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0565 A[LOOP:0: B:229:0x0563->B:230:0x0565, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0442  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public da6(fa6 fa6Var, Context context) {
        super(context);
        String str;
        String a0;
        String str2;
        boolean z;
        int f;
        int i;
        int f2;
        int i2;
        int f3;
        int i3;
        int f4;
        int i4;
        int f5;
        int i5;
        int i6;
        int i7;
        float f6;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int min;
        int i8;
        String str3;
        int size;
        int size2;
        int i9;
        float f7;
        int i10;
        int i11;
        final byte b;
        boolean z2;
        int i12;
        float f8;
        float f9;
        float f10;
        e eVar = fa6Var.n1;
        this.e = fa6Var;
        setOrientation(1);
        int i13 = fa6.N2;
        setPadding(bm.M(6.0f) + fa6Var.s0, 0, bm.M(6.0f) + fa6Var.s0, 0);
        int i14 = fa6Var.Y1;
        ea6 a1 = fa6.a1(i14, fa6Var.a);
        fa6Var.D2 = a1;
        int i15 = a1.a;
        xi7 s1 = xi7.s1(fa6Var.a);
        fs fsVar = s1.n4;
        boolean N3 = s1.N3();
        boolean d1 = fa6Var.d1();
        if (i14 == 31) {
            str = kh6.M0(d1 ? 2131753588 : 2131753587, null);
        } else if (i14 == 32) {
            str = fa6Var.X0(true);
        } else if (i14 == 19) {
            vd2 vd2Var = fa6Var.X1;
            if (vd2Var != null) {
                int i16 = vd2Var.getMessageObject().k.from_boosts_applied;
                TLRPC.Chat Z0 = fa6Var.Z0();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) kh6.G(i16, "GroupBoostedByUserWithTimes", bkc.k(fa6Var.X1.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) kh6.a0(null, null, 2131749235, Z0 == null ? "" : Z0.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof qh5) {
                str = kh6.G(wo0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fa6Var.X0(true));
                if (we2.N(fa6Var.Z0()) && d1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) kh6.M0(2131753315, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i14 == 18) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = fa6Var.S1;
            if (tL_premium_boostsStatus.level == 0) {
                int i17 = d1 ? 2131749159 : 2131752318;
                int i18 = tL_premium_boostsStatus.next_level_boosts;
                str = kh6.a0(null, null, i17, kh6.G(i18, "MoreBoosts", Integer.valueOf(i18)));
            } else {
                int i19 = d1 ? 2131749157 : 2131752316;
                int i20 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts;
                str = kh6.a0(null, null, i19, kh6.G(i20, "MoreBoosts", Integer.valueOf(i20)), kh6.G(fa6Var.S1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i14 == 20) {
            str = kh6.a0(null, null, d1 ? 2131749156 : 2131752314, Integer.valueOf(fa6Var.V0()));
        } else if (i14 == 24) {
            str = kh6.a0(null, null, d1 ? 2131749152 : 2131752311, Integer.valueOf(fa6Var.V0()));
        } else if (i14 == 29) {
            str = kh6.a0(null, null, 2131749155, Integer.valueOf(fsVar.o2.f()));
        } else if (i14 == 30) {
            str = kh6.a0(null, null, 2131752308, Integer.valueOf(fsVar.e2.f()));
        } else if (i14 == 35) {
            str = kh6.a0(null, null, 2131752315, Integer.valueOf(fsVar.f2.f()));
        } else if (i14 == 25) {
            if (d1) {
                f5 = fsVar.n2.f();
                i5 = 2131749153;
            } else {
                f5 = fsVar.i2.f();
                i5 = 2131752312;
            }
            str = kh6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i14 == 26) {
            if (d1) {
                f4 = fsVar.n2.f();
                i4 = 2131749148;
            } else {
                f4 = fsVar.i2.f();
                i4 = 2131752306;
            }
            str = kh6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i14 == 27) {
            str = kh6.a0(null, null, d1 ? 2131749150 : 2131752309, Integer.valueOf(fsVar.g2.f()));
        } else if (i14 == 28) {
            if (d1) {
                f3 = fsVar.p2.f();
                i3 = 2131749151;
            } else {
                f3 = fsVar.h2.f();
                i3 = 2131752310;
            }
            str = kh6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i14 == 22) {
            if (d1) {
                f2 = fsVar.m2.f();
                i2 = 2131749149;
            } else {
                f2 = fsVar.q2.f();
                i2 = 2131752307;
            }
            str = kh6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i14 == 23) {
            if (d1) {
                f = fsVar.j2.f();
                i = 2131749154;
            } else {
                f = fsVar.r2.f();
                i = 2131752313;
            }
            str = kh6.a0(null, null, i, Integer.valueOf(f));
        } else if (i14 == 21) {
            int i21 = fa6Var.I2;
            str = kh6.G(i21, "ReactionReachLvlForReaction", Integer.valueOf(i21));
        } else {
            if (i14 == 11) {
                boolean z3 = fa6Var.P1;
                TLRPC.Chat chat = fa6Var.F2;
                if (z3) {
                    boolean V = we2.V(chat);
                    ArrayList arrayList4 = fa6Var.s2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = fa6Var.s2;
                        a0 = size3 == 1 ? kh6.a0(null, null, 2131748893, sx2.p((TLRPC.User) arrayList5.get(0))) : kh6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(fa6Var.s2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = fa6Var.s2;
                        a0 = size4 == 1 ? kh6.a0(null, null, 2131748858, sx2.p((TLRPC.User) arrayList6.get(0))) : kh6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(fa6Var.s2.size()));
                    }
                } else {
                    boolean V2 = we2.V(chat);
                    ArrayList arrayList7 = fa6Var.s2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = fa6Var.s2;
                        a0 = size5 == 1 ? kh6.a0(null, null, 2131748896, sx2.p((TLRPC.User) arrayList8.get(0))) : kh6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(fa6Var.s2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = fa6Var.s2;
                        a0 = size6 == 1 ? kh6.a0(null, null, 2131748861, sx2.p((TLRPC.User) arrayList9.get(0))) : kh6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(fa6Var.s2.size()));
                    }
                }
                str2 = a0;
                z = true;
                ea6 ea6Var = fa6Var.D2;
                int i22 = ea6Var.e;
                int i23 = ea6Var.f;
                i6 = fa6Var.n2;
                if (i14 != 3) {
                    i6 = xi7.s1(fa6Var.a).I0.size() - 1;
                } else if (i14 == 7) {
                    i6 = njc.c();
                } else if (i14 == 0) {
                    ArrayList W0 = xi7.s1(fa6Var.a).W0(0);
                    i7 = 1;
                    int size7 = W0.size();
                    int i24 = 0;
                    for (int i25 = 0; i25 < size7; i25++) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i25);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && dialog.pinned) {
                            i24++;
                        }
                    }
                    i6 = i24;
                    if (!njc.h(fa6Var.a).p() || fa6Var.E2) {
                        i6 = i23;
                        f6 = 1.0f;
                    } else {
                        i6 = i6 < 0 ? i22 : i6;
                        if (i14 != 7) {
                            f8 = i6;
                            f9 = i23;
                        } else if (i6 > i22) {
                            f8 = i6 - i22;
                            f9 = i23 - i22;
                        } else {
                            f10 = 0.5f;
                            f6 = f10;
                        }
                        f10 = f8 / f9;
                        f6 = f10;
                    }
                    float f11 = i22 / i23;
                    int i26 = (i14 != 18 || i14 == 20 || i14 == 24 || i14 == 25 || i14 == 26 || i14 == 29 || i14 == 22 || i14 == 23 || i14 == 19 || i14 == 30 || i14 == 35 || i14 == 21 || i14 == 27 || i14 == 28 || i14 == 32) ? i7 : 0;
                    int i27 = i26 != 0 ? 0 : i6;
                    if ((i14 != 11 || i14 == 34) && !xi7.s1(fa6Var.a).N3() && (!((arrayList = fa6Var.u2) == null || arrayList.isEmpty()) || ((arrayList2 = fa6Var.t2) != null && arrayList2.size() >= fa6Var.s2.size()))) {
                        arrayList3 = fa6Var.u2.isEmpty() ? fa6Var.t2 : fa6Var.u2;
                        rd0 rd0Var = new rd0(context, false);
                        rd0Var.a.q = bm.M(3.33f);
                        rd0Var.setSize(bm.M(72.0f));
                        rd0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        rd0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            rd0Var.b(i8, fa6Var.a, xi7.s1(fa6Var.a).X1(l));
                        }
                        rd0Var.a(false);
                        addView(rd0Var, k1f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        js8.v(textView, i7, 20.0f);
                        int i28 = nwb.j5;
                        js8.x(textView, i28, fa6Var.H0, null, 2131748866);
                        addView(textView, k1f.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        lxb.X(textView2, i28, fa6Var.H0);
                        addView(textView2, k1f.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i14 == 34;
                        ArrayList arrayList10 = fa6Var.t2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= fa6Var.u2.size();
                        if (arrayList3.size() == 1) {
                            str3 = kh6.a0(null, null, z4 ? 2131748905 : z5 ? 2131748875 : 2131748870, bkc.l(xi7.s1(fa6Var.a).X1((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = kh6.a0(null, null, z4 ? 2131748903 : z5 ? 2131748873 : 2131748865, bkc.l(xi7.s1(fa6Var.a).X1((Long) arrayList3.get(0))), bkc.l(xi7.s1(fa6Var.a).X1((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = kh6.a0(null, null, z4 ? 2131748904 : z5 ? 2131748874 : 2131748867, bkc.l(xi7.s1(fa6Var.a).X1((Long) arrayList3.get(0))), bkc.l(xi7.s1(fa6Var.a).X1((Long) arrayList3.get(1))), bkc.l(xi7.s1(fa6Var.a).X1((Long) arrayList3.get(2))));
                        } else {
                            String G = kh6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", bkc.l(xi7.s1(fa6Var.a).X1((Long) arrayList3.get(0))), bkc.l(xi7.s1(fa6Var.a).X1((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int w0 = nwb.w0(nwb.h5, fa6Var.H0);
                            rd0Var.b = new bt8(nwb.Ak, nwb.Bk, -1, -1, null);
                            rd0Var.c = new dtb(op9.k(size8, "+"), 12.0f, bm.q1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            rd0Var.d = paint;
                            paint.setColor(w0);
                            str3 = G;
                        }
                        textView2.setText(bm.V2(str3));
                        ArrayList arrayList11 = fa6Var.u2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = fa6Var.t2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !fa6Var.P1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = bm.M(8.0f);
                            fa6Var.a2 = true;
                        } else {
                            final byte b2 = 0;
                            ps8 ps8Var = new ps8(fa6Var.H0, context, false);
                            w7f.b(ps8Var, 0.02f, 1.2f);
                            ps8Var.b(kh6.M0(2131748868, null), new View.OnClickListener(this) { // from class: ba6
                                public final /* synthetic */ da6 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    da6 da6Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = da6Var.e.B2;
                                            if (eVar2 != null) {
                                                jh0 jh0Var = new jh0();
                                                jh0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), jh0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            fa6 fa6Var2 = da6Var.e;
                                            fa6Var2.n1.presentFragment(kw1.ga(fa6Var2.R1));
                                            fa6Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (fa6Var.s0 / bm.p) + 4.0f;
                            addView(ps8Var, k1f.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            v8 v8Var = new v8(this, context);
                            v8Var.setGravity(17);
                            lxb.X(v8Var, nwb.z6, fa6Var.H0);
                            v8Var.setText(" " + kh6.M0(2131748869, null) + " ");
                            v8Var.setTextSize(14.0f);
                            addView(v8Var, k1f.t(dv7.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            js8.v(textView3, 1, 20.0f);
                            js8.x(textView3, i28, fa6Var.H0, null, 2131748909);
                            addView(textView3, k1f.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            lxb.X(textView4, i28, fa6Var.H0);
                            if (fa6Var.u2.size() <= 1) {
                                textView4.setText(kh6.M0(2131748910, null));
                            } else {
                                textView4.setText(kh6.L0(2131748911));
                            }
                            addView(textView4, k1f.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        fa6Var.r1();
                    }
                    if (i14 == 31 || i14 == 34) {
                        i9 = 6;
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        ca6 ca6Var = new ca6(this, context, i15, i27, i23, f11, fa6Var.H0);
                        fa6Var.o2 = ca6Var;
                        if (i26 != 0) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = fa6Var.S1;
                            if (tL_premium_boostsStatus2 != null) {
                                hi1 hi1Var = fa6Var.T1;
                                ca6Var.h(tL_premium_boostsStatus2, hi1Var != null && hi1Var.l);
                            }
                        } else {
                            ca6Var.setBagePosition(f6);
                            fa6Var.o2.setType(i14);
                            fa6Var.o2.x.setVisibility(8);
                            if (z) {
                                ca6 ca6Var2 = fa6Var.o2;
                                ca6Var2.J.setVisibility(8);
                                l96 l96Var = ca6Var2.e;
                                if (l96Var != null) {
                                    l96Var.setPadding(bm.M(24.0f), bm.M(3.0f), bm.M(24.0f), bm.M(3.0f));
                                }
                                ca6Var2.K = true;
                            } else if (njc.h(fa6Var.a).p() || fa6Var.E2) {
                                fa6Var.o2.w.setVisibility(8);
                                ca6 ca6Var3 = fa6Var.o2;
                                i9 = 6;
                                if (i14 == 6) {
                                    ca6Var3.x.setText("2 GB");
                                } else {
                                    ca6Var3.x.setText(Integer.toString(i22));
                                }
                                z2 = false;
                                fa6Var.o2.x.setVisibility(0);
                                i12 = 2;
                                if (i14 != i12 || i14 == 5) {
                                    fa6Var.o2.I = z2;
                                }
                                addView(fa6Var.o2, k1f.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i12 = 2;
                        i9 = 6;
                        z2 = false;
                        if (i14 != i12) {
                        }
                        fa6Var.o2.I = z2;
                        addView(fa6Var.o2, k1f.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i14 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i10 = 17;
                        frameLayout.addView(imageView, k1f.e(-2, -2, 17));
                        int M = bm.M(79.0f);
                        int i29 = nwb.Di;
                        ShapeDrawable K = nwb.K(M, nwb.v0(i29));
                        hxb M2 = lxb.M(i29);
                        frameLayout.setBackground(K);
                        lxb.j(frameLayout, K, M2, null, null);
                        addView(frameLayout, k1f.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i10 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(bm.o());
                    if (i14 == 31) {
                        this.a.setText(kh6.L0(2131753586));
                    } else if (i14 == 32) {
                        this.a.setText(fa6Var.Y0());
                    } else if (i14 == 19) {
                        boolean z6 = eVar instanceof qh5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(kh6.L0(2131753339));
                        } else {
                            textView6.setText(fa6Var.Y0());
                        }
                    } else if (i14 == 30) {
                        this.a.setText(fa6Var.Y0());
                    } else if (i14 == 35) {
                        this.a.setText(kh6.L0(2131743463));
                    } else if (i14 == 18) {
                        int i30 = fa6Var.S1.level;
                        TextView textView7 = this.a;
                        if (i30 == 0) {
                            textView7.setText(kh6.L0(2131753515));
                        } else {
                            textView7.setText(kh6.L0(2131753330));
                        }
                    } else if (i14 == 21) {
                        this.a.setText(kh6.L0(2131746071));
                    } else if (i14 == 20) {
                        this.a.setText(kh6.L0(2131753521));
                    } else if (i14 == 24) {
                        this.a.setText(kh6.L0(2131753517));
                    } else if (i14 == 27) {
                        this.a.setText(kh6.L0(2131753518));
                    } else if (i14 == 28) {
                        this.a.setText(kh6.L0(2131753516));
                    } else if (i14 == 25) {
                        this.a.setText(kh6.L0(2131753520));
                    } else if (i14 == 26) {
                        this.a.setText(kh6.L0(2131753511));
                    } else {
                        if (i14 != 29) {
                            i11 = 22;
                            if (i14 == 22 || i14 == 23) {
                                this.a.setText(kh6.L0(2131753512));
                            } else if (i14 == 11) {
                                boolean z7 = fa6Var.P1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(kh6.L0(2131752367));
                                } else {
                                    textView8.setText(kh6.L0(2131752365));
                                }
                            } else if (i14 == 34) {
                                this.a.setText(kh6.L0(2131752595));
                            } else if (i14 == i9) {
                                this.a.setText(kh6.L0(2131750785));
                            } else if (i14 != 14 || fa6Var.O1 <= 1) {
                                this.a.setText(kh6.L0(2131748713));
                            } else {
                                this.a.setText(kh6.L0(2131751676));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i31 = nwb.G6;
                            lxb.X(textView9, i31, fa6Var.H0);
                            this.a.setGravity(i10);
                            if (i14 != 19 || i14 == 32 || fa6Var.e1()) {
                                un0 un0Var = new un0(context);
                                this.c = un0Var;
                                un0Var.a(fa6Var.T1.i, false);
                                if (i14 == 32) {
                                    un0Var.setVisibility(8);
                                }
                                if (fa6Var.V1) {
                                    addView(this.a, k1f.t(-2, -2, 1, 0, z ? 8 : i11, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M3 = bm.M(f7);
                                    int i32 = nwb.a7;
                                    lxb.B(frameLayout2, nwb.b0(M3, nwb.w0(i32, fa6Var.H0)), lxb.M(i32), fa6Var.H0);
                                    lf0 lf0Var = new lf0(getContext());
                                    lf0Var.setRoundRadius(bm.M(f7));
                                    TLRPC.Chat M0 = xi7.s1(fa6Var.a).M0(Long.valueOf(-fa6Var.R1));
                                    zc0 zc0Var = new zc0();
                                    zc0Var.p(M0);
                                    lf0Var.g(M0, zc0Var);
                                    frameLayout2.addView(lf0Var, k1f.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (M0 != null) {
                                        textView10.setText(M0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    lxb.X(textView10, i31, fa6Var.H0);
                                    frameLayout2.addView(textView10, k1f.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, k1f.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(un0Var, k1f.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, k1f.t(-2, 38, 17, 0, -4, 0, 12));
                                    w7f.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ba6
                                        public final /* synthetic */ da6 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            da6 da6Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = da6Var.e.B2;
                                                    if (eVar2 != null) {
                                                        jh0 jh0Var = new jh0();
                                                        jh0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), jh0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    fa6 fa6Var2 = da6Var.e;
                                                    fa6Var2.n1.presentFragment(kw1.ga(fa6Var2.R1));
                                                    fa6Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView11 = new TextView(context);
                                    this.b = textView11;
                                    textView11.setText(bm.V2(str2));
                                    this.b.setTextSize(b, f7);
                                    this.b.setGravity(b);
                                    TextView textView12 = this.b;
                                    textView12.setLineSpacing(textView12.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                                    if (i14 != 18) {
                                        iwb iwbVar = fa6Var.H0;
                                        boolean z8 = iwbVar instanceof g83;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            lxb.X(textView13, nwb.y6, iwbVar);
                                        } else {
                                            lxb.X(textView13, i31, iwbVar);
                                        }
                                    } else {
                                        lxb.X(this.b, i31, fa6Var.H0);
                                    }
                                    View view = this.b;
                                    if (i14 != 19) {
                                        addView(view, k1f.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, k1f.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i14 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = bm.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = bm.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = bm.M(12.0f);
                                    }
                                    fa6Var.r1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, k1f.p(-2, -2, 1.0f, 0));
                                this.d.addView(un0Var, k1f.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, k1f.t(-2, -2, 1, 12, z ? 8 : i11, 12, 9));
                            } else {
                                addView(this.a, k1f.t(-2, -2, 1, 0, z ? 8 : i11, 0, 10));
                            }
                            b = 1;
                            TextView textView112 = new TextView(context);
                            this.b = textView112;
                            textView112.setText(bm.V2(str2));
                            this.b.setTextSize(b, f7);
                            this.b.setGravity(b);
                            TextView textView122 = this.b;
                            textView122.setLineSpacing(textView122.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                            if (i14 != 18) {
                            }
                            View view2 = this.b;
                            if (i14 != 19) {
                            }
                            if (i14 == 31) {
                            }
                            fa6Var.r1();
                            return;
                        }
                        this.a.setText(kh6.L0(2131753519));
                    }
                    i11 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i312 = nwb.G6;
                    lxb.X(textView92, i312, fa6Var.H0);
                    this.a.setGravity(i10);
                    if (i14 != 19) {
                    }
                    un0 un0Var2 = new un0(context);
                    this.c = un0Var2;
                    un0Var2.a(fa6Var.T1.i, false);
                    if (i14 == 32) {
                    }
                    if (fa6Var.V1) {
                    }
                }
                i7 = 1;
                if (njc.h(fa6Var.a).p()) {
                }
                i6 = i23;
                f6 = 1.0f;
                float f112 = i22 / i23;
                if (i14 != 18) {
                }
                if (i26 != 0) {
                }
                if (i14 != 11) {
                }
                if (fa6Var.u2.isEmpty()) {
                }
                rd0 rd0Var2 = new rd0(context, false);
                rd0Var2.a.q = bm.M(3.33f);
                rd0Var2.setSize(bm.M(72.0f));
                rd0Var2.setStepFactor(0.4f);
                min = Math.min(arrayList3.size(), 3);
                rd0Var2.setCount(min);
                while (i8 < min) {
                }
                rd0Var2.a(false);
                addView(rd0Var2, k1f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                js8.v(textView14, i7, 20.0f);
                int i282 = nwb.j5;
                js8.x(textView14, i282, fa6Var.H0, null, 2131748866);
                addView(textView14, k1f.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                lxb.X(textView22, i282, fa6Var.H0);
                addView(textView22, k1f.t(-1, -2, 1, 32, 0, 32, 19));
                if (i14 == 34) {
                }
                ArrayList arrayList102 = fa6Var.t2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(bm.V2(str3));
                ArrayList arrayList112 = fa6Var.u2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = fa6Var.t2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = bm.M(8.0f);
                fa6Var.a2 = true;
                fa6Var.r1();
            }
            if (i14 == 34) {
                int size9 = fa6Var.s2.size();
                ArrayList arrayList13 = fa6Var.s2;
                str = size9 == 1 ? kh6.a0(null, null, 2131748901, sx2.p((TLRPC.User) arrayList13.get(0))) : kh6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(fa6Var.s2.size()));
            } else {
                str = N3 ? fa6Var.D2.d : (njc.h(fa6Var.a).p() || fa6Var.E2) ? fa6Var.D2.c : fa6Var.D2.b;
            }
        }
        z = N3;
        str2 = str;
        ea6 ea6Var2 = fa6Var.D2;
        int i222 = ea6Var2.e;
        int i232 = ea6Var2.f;
        i6 = fa6Var.n2;
        if (i14 != 3) {
        }
        i7 = 1;
        if (njc.h(fa6Var.a).p()) {
        }
        i6 = i232;
        f6 = 1.0f;
        float f1122 = i222 / i232;
        if (i14 != 18) {
        }
        if (i26 != 0) {
        }
        if (i14 != 11) {
        }
        if (fa6Var.u2.isEmpty()) {
        }
        rd0 rd0Var22 = new rd0(context, false);
        rd0Var22.a.q = bm.M(3.33f);
        rd0Var22.setSize(bm.M(72.0f));
        rd0Var22.setStepFactor(0.4f);
        min = Math.min(arrayList3.size(), 3);
        rd0Var22.setCount(min);
        while (i8 < min) {
        }
        rd0Var22.a(false);
        addView(rd0Var22, k1f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        js8.v(textView142, i7, 20.0f);
        int i2822 = nwb.j5;
        js8.x(textView142, i2822, fa6Var.H0, null, 2131748866);
        addView(textView142, k1f.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        lxb.X(textView222, i2822, fa6Var.H0);
        addView(textView222, k1f.t(-1, -2, 1, 32, 0, 32, 19));
        if (i14 == 34) {
        }
        ArrayList arrayList1022 = fa6Var.t2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(bm.V2(str3));
        ArrayList arrayList1122 = fa6Var.u2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = fa6Var.t2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = bm.M(8.0f);
        fa6Var.a2 = true;
        fa6Var.r1();
    }
}
