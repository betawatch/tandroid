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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s56 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final do0 c;
    public LinearLayout d;
    public final /* synthetic */ u56 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0d40  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0d61  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0d8d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0d77  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0d52  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0ba6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0bad  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0bfd  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0568 A[LOOP:0: B:230:0x0566->B:231:0x0568, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0445  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s56(u56 u56Var, Context context) {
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
        float f7;
        int i9;
        int i10;
        final byte b;
        boolean z2;
        int i11;
        float f8;
        float f9;
        float f10;
        e eVar = u56Var.q1;
        this.e = u56Var;
        setOrientation(1);
        int i12 = u56.Q2;
        setPadding(pm.M(6.0f) + u56Var.v0, 0, pm.M(6.0f) + u56Var.v0, 0);
        int i13 = u56Var.b2;
        t56 b1 = u56.b1(i13, u56Var.a);
        u56Var.G2 = b1;
        int i14 = b1.a;
        rd7 w1 = rd7.w1(u56Var.a);
        us usVar = w1.r4;
        boolean R3 = w1.R3();
        boolean e1 = u56Var.e1();
        if (i13 == 31) {
            str = md6.M0(e1 ? 2131753557 : 2131753556, null);
        } else if (i13 == 32) {
            str = u56Var.Y0(true);
        } else if (i13 == 19) {
            nb2 nb2Var = u56Var.a2;
            if (nb2Var != null) {
                int i15 = nb2Var.getMessageObject().k.from_boosts_applied;
                jlb a1 = u56Var.a1();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) md6.G(i15, "GroupBoostedByUserWithTimes", hif.k(u56Var.a2.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) md6.a0(null, null, 2131749139, a1 == null ? "" : a1.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof de5) {
                str = md6.G(cp0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(u56Var.Y0(true));
                if (lc2.N(u56Var.a1()) && e1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) md6.M0(2131753284, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i13 == 18) {
            usd usdVar = u56Var.V1;
            if (usdVar.level == 0) {
                int i16 = e1 ? 2131749063 : 2131752284;
                int i17 = usdVar.next_level_boosts;
                str = md6.a0(null, null, i16, md6.G(i17, "MoreBoosts", Integer.valueOf(i17)));
            } else {
                int i18 = e1 ? 2131749061 : 2131752282;
                int i19 = usdVar.next_level_boosts - usdVar.boosts;
                str = md6.a0(null, null, i18, md6.G(i19, "MoreBoosts", Integer.valueOf(i19)), md6.G(u56Var.V1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i13 == 20) {
            str = md6.a0(null, null, e1 ? 2131749060 : 2131752280, Integer.valueOf(u56Var.W0()));
        } else if (i13 == 24) {
            str = md6.a0(null, null, e1 ? 2131749056 : 2131752277, Integer.valueOf(u56Var.W0()));
        } else if (i13 == 29) {
            str = md6.a0(null, null, 2131749059, Integer.valueOf(usVar.v2.f()));
        } else if (i13 == 30) {
            str = md6.a0(null, null, 2131752274, Integer.valueOf(usVar.l2.f()));
        } else if (i13 == 35) {
            str = md6.a0(null, null, 2131752281, Integer.valueOf(usVar.m2.f()));
        } else if (i13 == 25) {
            if (e1) {
                f5 = usVar.u2.f();
                i5 = 2131749057;
            } else {
                f5 = usVar.p2.f();
                i5 = 2131752278;
            }
            str = md6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i13 == 26) {
            if (e1) {
                f4 = usVar.u2.f();
                i4 = 2131749052;
            } else {
                f4 = usVar.p2.f();
                i4 = 2131752272;
            }
            str = md6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i13 == 27) {
            str = md6.a0(null, null, e1 ? 2131749054 : 2131752275, Integer.valueOf(usVar.n2.f()));
        } else if (i13 == 28) {
            if (e1) {
                f3 = usVar.w2.f();
                i3 = 2131749055;
            } else {
                f3 = usVar.o2.f();
                i3 = 2131752276;
            }
            str = md6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i13 == 22) {
            if (e1) {
                f2 = usVar.t2.f();
                i2 = 2131749053;
            } else {
                f2 = usVar.x2.f();
                i2 = 2131752273;
            }
            str = md6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i13 == 23) {
            if (e1) {
                f = usVar.q2.f();
                i = 2131749058;
            } else {
                f = usVar.y2.f();
                i = 2131752279;
            }
            str = md6.a0(null, null, i, Integer.valueOf(f));
        } else if (i13 == 21) {
            int i20 = u56Var.L2;
            str = md6.G(i20, "ReactionReachLvlForReaction", Integer.valueOf(i20));
        } else {
            if (i13 == 11) {
                boolean z3 = u56Var.S1;
                jlb jlbVar = u56Var.I2;
                if (z3) {
                    boolean V = lc2.V(jlbVar);
                    ArrayList arrayList4 = u56Var.v2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = u56Var.v2;
                        a0 = size3 == 1 ? md6.a0(null, null, 2131748797, wu2.n((w8d) arrayList5.get(0))) : md6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(u56Var.v2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = u56Var.v2;
                        a0 = size4 == 1 ? md6.a0(null, null, 2131748762, wu2.n((w8d) arrayList6.get(0))) : md6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(u56Var.v2.size()));
                    }
                } else {
                    boolean V2 = lc2.V(jlbVar);
                    ArrayList arrayList7 = u56Var.v2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = u56Var.v2;
                        a0 = size5 == 1 ? md6.a0(null, null, 2131748800, wu2.n((w8d) arrayList8.get(0))) : md6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(u56Var.v2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = u56Var.v2;
                        a0 = size6 == 1 ? md6.a0(null, null, 2131748765, wu2.n((w8d) arrayList9.get(0))) : md6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(u56Var.v2.size()));
                    }
                }
                str2 = a0;
                z = true;
                t56 t56Var = u56Var.G2;
                int i21 = t56Var.b;
                int i22 = t56Var.c;
                i6 = u56Var.q2;
                if (i13 != 3) {
                    i6 = rd7.w1(u56Var.a).L0.size() - 1;
                } else if (i13 == 7) {
                    i6 = yhf.c();
                } else if (i13 == 0) {
                    ArrayList Y0 = rd7.w1(u56Var.a).Y0(0);
                    i7 = 1;
                    int size7 = Y0.size();
                    int i23 = 0;
                    for (int i24 = 0; i24 < size7; i24++) {
                        krb krbVar = (krb) Y0.get(i24);
                        if (!(krbVar instanceof asb) && krbVar.pinned) {
                            i23++;
                        }
                    }
                    i6 = i23;
                    if (!yhf.h(u56Var.a).p() || u56Var.H2) {
                        i6 = i22;
                        f6 = 1.0f;
                    } else {
                        i6 = i6 < 0 ? i21 : i6;
                        if (i13 != 7) {
                            f8 = i6;
                            f9 = i22;
                        } else if (i6 > i21) {
                            f8 = i6 - i21;
                            f9 = i22 - i21;
                        } else {
                            f10 = 0.5f;
                            f6 = f10;
                        }
                        f10 = f8 / f9;
                        f6 = f10;
                    }
                    float f11 = i21 / i22;
                    int i25 = (i13 != 18 || i13 == 20 || i13 == 24 || i13 == 25 || i13 == 26 || i13 == 29 || i13 == 22 || i13 == 23 || i13 == 19 || i13 == 30 || i13 == 35 || i13 == 21 || i13 == 27 || i13 == 28 || i13 == 32) ? i7 : 0;
                    int i26 = i25 != 0 ? 0 : i6;
                    if ((i13 != 11 || i13 == 34) && !rd7.w1(u56Var.a).R3() && (!((arrayList = u56Var.x2) == null || arrayList.isEmpty()) || ((arrayList2 = u56Var.w2) != null && arrayList2.size() >= u56Var.v2.size()))) {
                        arrayList3 = u56Var.x2.isEmpty() ? u56Var.w2 : u56Var.x2;
                        ce0 ce0Var = new ce0(context, false);
                        ce0Var.a.q = pm.M(3.33f);
                        ce0Var.setSize(pm.M(72.0f));
                        ce0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        ce0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            ce0Var.b(i8, u56Var.a, rd7.w1(u56Var.a).b2(l));
                        }
                        ce0Var.a(false);
                        addView(ce0Var, f2i.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        qm8.w(textView, i7, 20.0f);
                        int i27 = eve.d5;
                        qm8.y(textView, i27, u56Var.K0, null, 2131748770);
                        addView(textView, f2i.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        fwe.X(textView2, i27, u56Var.K0);
                        addView(textView2, f2i.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i13 == 34;
                        ArrayList arrayList10 = u56Var.w2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= u56Var.x2.size();
                        if (arrayList3.size() == 1) {
                            str3 = md6.a0(null, null, z4 ? 2131748809 : z5 ? 2131748779 : 2131748774, hif.l(rd7.w1(u56Var.a).b2((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = md6.a0(null, null, z4 ? 2131748807 : z5 ? 2131748777 : 2131748769, hif.l(rd7.w1(u56Var.a).b2((Long) arrayList3.get(0))), hif.l(rd7.w1(u56Var.a).b2((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = md6.a0(null, null, z4 ? 2131748808 : z5 ? 2131748778 : 2131748771, hif.l(rd7.w1(u56Var.a).b2((Long) arrayList3.get(0))), hif.l(rd7.w1(u56Var.a).b2((Long) arrayList3.get(1))), hif.l(rd7.w1(u56Var.a).b2((Long) arrayList3.get(2))));
                        } else {
                            String G = md6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", hif.l(rd7.w1(u56Var.a).b2((Long) arrayList3.get(0))), hif.l(rd7.w1(u56Var.a).b2((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int u0 = eve.u0(eve.b5, u56Var.K0);
                            ce0Var.b = new jn8(eve.uk, eve.vk, -1, -1, null);
                            ce0Var.c = new tre(dja.j(size8, "+"), 12.0f, pm.r1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            ce0Var.d = paint;
                            paint.setColor(u0);
                            str3 = G;
                        }
                        textView2.setText(pm.X2(str3));
                        ArrayList arrayList11 = u56Var.x2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = u56Var.w2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !u56Var.S1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = pm.M(8.0f);
                            u56Var.d2 = true;
                        } else {
                            final byte b2 = 0;
                            xm8 xm8Var = new xm8(u56Var.K0, context, false);
                            bai.b(xm8Var, 0.02f, 1.2f);
                            xm8Var.b(md6.L0(2131748772), new View.OnClickListener(this) { // from class: q56
                                public final /* synthetic */ s56 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    s56 s56Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = s56Var.e.E2;
                                            if (eVar2 != null) {
                                                th0 th0Var = new th0();
                                                th0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), th0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            u56 u56Var2 = s56Var.e;
                                            u56Var2.q1.presentFragment(ku1.ra(u56Var2.U1));
                                            u56Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (u56Var.v0 / pm.p) + 4.0f;
                            addView(xm8Var, f2i.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            w8 w8Var = new w8(this, context);
                            w8Var.setGravity(17);
                            fwe.X(w8Var, eve.t6, u56Var.K0);
                            w8Var.setText(" " + md6.L0(2131748773) + " ");
                            w8Var.setTextSize(14.0f);
                            addView(w8Var, f2i.t(jq7.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            qm8.w(textView3, 1, 20.0f);
                            fwe.X(textView3, i27, u56Var.K0);
                            textView3.setText(md6.L0(2131748813));
                            addView(textView3, f2i.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            fwe.X(textView4, i27, u56Var.K0);
                            if (u56Var.x2.size() <= 1) {
                                textView4.setText(md6.L0(2131748814));
                            } else {
                                textView4.setText(md6.L0(2131748815));
                            }
                            addView(textView4, f2i.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        u56Var.s1();
                    }
                    if (i13 == 31 || i13 == 34) {
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        r56 r56Var = new r56(this, context, i14, i26, i22, f11, u56Var.K0);
                        u56Var.r2 = r56Var;
                        if (i25 != 0) {
                            usd usdVar2 = u56Var.V1;
                            if (usdVar2 != null) {
                                ph1 ph1Var = u56Var.W1;
                                r56Var.h(usdVar2, ph1Var != null && ph1Var.l);
                            }
                        } else {
                            r56Var.setBagePosition(f6);
                            u56Var.r2.setType(i13);
                            u56Var.r2.x.setVisibility(8);
                            if (z) {
                                r56 r56Var2 = u56Var.r2;
                                r56Var2.M.setVisibility(8);
                                c56 c56Var = r56Var2.e;
                                if (c56Var != null) {
                                    c56Var.setPadding(pm.M(24.0f), pm.M(3.0f), pm.M(24.0f), pm.M(3.0f));
                                }
                                r56Var2.N = true;
                            } else if (yhf.h(u56Var.a).p() || u56Var.H2) {
                                u56Var.r2.w.setVisibility(8);
                                r56 r56Var3 = u56Var.r2;
                                if (i13 == 6) {
                                    r56Var3.x.setText("2 GB");
                                } else {
                                    r56Var3.x.setText(Integer.toString(i21));
                                }
                                z2 = false;
                                u56Var.r2.x.setVisibility(0);
                                i11 = 2;
                                if (i13 != i11 || i13 == 5) {
                                    u56Var.r2.L = z2;
                                }
                                addView(u56Var.r2, f2i.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i11 = 2;
                        z2 = false;
                        if (i13 != i11) {
                        }
                        u56Var.r2.L = z2;
                        addView(u56Var.r2, f2i.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i13 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i9 = 17;
                        frameLayout.addView(imageView, f2i.e(-2, -2, 17));
                        int M = pm.M(79.0f);
                        int i28 = eve.xi;
                        ShapeDrawable I = eve.I(M, eve.t0(i28));
                        bwe M2 = fwe.M(i28);
                        frameLayout.setBackground(I);
                        fwe.j(frameLayout, I, M2, null, null);
                        addView(frameLayout, f2i.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i9 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(pm.o());
                    if (i13 == 31) {
                        this.a.setText(md6.L0(2131753555));
                    } else if (i13 == 32) {
                        this.a.setText(u56Var.Z0());
                    } else if (i13 == 19) {
                        boolean z6 = eVar instanceof de5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(md6.L0(2131753308));
                        } else {
                            textView6.setText(u56Var.Z0());
                        }
                    } else if (i13 == 30) {
                        this.a.setText(u56Var.Z0());
                    } else if (i13 == 35) {
                        this.a.setText(md6.L0(2131743226));
                    } else if (i13 == 18) {
                        int i29 = u56Var.V1.level;
                        TextView textView7 = this.a;
                        if (i29 == 0) {
                            textView7.setText(md6.L0(2131753484));
                        } else {
                            textView7.setText(md6.L0(2131753299));
                        }
                    } else if (i13 == 21) {
                        this.a.setText(md6.L0(2131745936));
                    } else if (i13 == 20) {
                        this.a.setText(md6.L0(2131753490));
                    } else if (i13 == 24) {
                        this.a.setText(md6.L0(2131753486));
                    } else if (i13 == 27) {
                        this.a.setText(md6.L0(2131753487));
                    } else if (i13 == 28) {
                        this.a.setText(md6.L0(2131753485));
                    } else if (i13 == 25) {
                        this.a.setText(md6.L0(2131753489));
                    } else if (i13 == 26) {
                        this.a.setText(md6.L0(2131753480));
                    } else {
                        if (i13 != 29) {
                            i10 = 22;
                            if (i13 == 22 || i13 == 23) {
                                this.a.setText(md6.L0(2131753481));
                            } else if (i13 == 11) {
                                boolean z7 = u56Var.S1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(md6.L0(2131752333));
                                } else {
                                    textView8.setText(md6.L0(2131752331));
                                }
                            } else if (i13 == 34) {
                                this.a.setText(md6.L0(2131752564));
                            } else if (i13 == 6) {
                                this.a.setText(md6.L0(2131750750));
                            } else if (i13 != 14 || u56Var.R1 <= 1) {
                                this.a.setText(md6.L0(2131748614));
                            } else {
                                this.a.setText(md6.L0(2131751641));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i30 = eve.A6;
                            fwe.X(textView9, i30, u56Var.K0);
                            this.a.setGravity(i9);
                            if (i13 != 19 || i13 == 32 || u56Var.f1()) {
                                do0 do0Var = new do0(context);
                                this.c = do0Var;
                                do0Var.a(u56Var.W1.i, false);
                                if (i13 == 32) {
                                    do0Var.setVisibility(8);
                                }
                                if (u56Var.Y1) {
                                    addView(this.a, f2i.t(-2, -2, 1, 0, z ? 8 : i10, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M3 = pm.M(f7);
                                    int i31 = eve.U6;
                                    fwe.B(frameLayout2, eve.Z(M3, eve.u0(i31, u56Var.K0)), fwe.M(i31), u56Var.K0);
                                    vf0 vf0Var = new vf0(getContext());
                                    vf0Var.setRoundRadius(pm.M(f7));
                                    jlb O0 = rd7.w1(u56Var.a).O0(Long.valueOf(-u56Var.U1));
                                    md0 md0Var = new md0();
                                    md0Var.o(O0);
                                    vf0Var.h(O0, md0Var);
                                    frameLayout2.addView(vf0Var, f2i.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (O0 != null) {
                                        textView10.setText(O0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    fwe.X(textView10, i30, u56Var.K0);
                                    frameLayout2.addView(textView10, f2i.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, f2i.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(do0Var, f2i.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, f2i.t(-2, 38, 17, 0, -4, 0, 12));
                                    bai.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: q56
                                        public final /* synthetic */ s56 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            s56 s56Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = s56Var.e.E2;
                                                    if (eVar2 != null) {
                                                        th0 th0Var = new th0();
                                                        th0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), th0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    u56 u56Var2 = s56Var.e;
                                                    u56Var2.q1.presentFragment(ku1.ra(u56Var2.U1));
                                                    u56Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView11 = new TextView(context);
                                    this.b = textView11;
                                    textView11.setText(pm.X2(str2));
                                    this.b.setTextSize(b, f7);
                                    this.b.setGravity(b);
                                    TextView textView12 = this.b;
                                    textView12.setLineSpacing(textView12.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                                    if (i13 != 18) {
                                        ave aveVar = u56Var.K0;
                                        boolean z8 = aveVar instanceof e53;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            fwe.X(textView13, eve.s6, aveVar);
                                        } else {
                                            fwe.X(textView13, i30, aveVar);
                                        }
                                    } else {
                                        fwe.X(this.b, i30, u56Var.K0);
                                    }
                                    View view = this.b;
                                    if (i13 != 19) {
                                        addView(view, f2i.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, f2i.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i13 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = pm.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = pm.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = pm.M(12.0f);
                                    }
                                    u56Var.s1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, f2i.p(-2, -2, 1.0f, 0));
                                this.d.addView(do0Var, f2i.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, f2i.t(-2, -2, 1, 12, z ? 8 : i10, 12, 9));
                            } else {
                                addView(this.a, f2i.t(-2, -2, 1, 0, z ? 8 : i10, 0, 10));
                            }
                            b = 1;
                            TextView textView112 = new TextView(context);
                            this.b = textView112;
                            textView112.setText(pm.X2(str2));
                            this.b.setTextSize(b, f7);
                            this.b.setGravity(b);
                            TextView textView122 = this.b;
                            textView122.setLineSpacing(textView122.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                            if (i13 != 18) {
                            }
                            View view2 = this.b;
                            if (i13 != 19) {
                            }
                            if (i13 == 31) {
                            }
                            u56Var.s1();
                            return;
                        }
                        this.a.setText(md6.L0(2131753488));
                    }
                    i10 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i302 = eve.A6;
                    fwe.X(textView92, i302, u56Var.K0);
                    this.a.setGravity(i9);
                    if (i13 != 19) {
                    }
                    do0 do0Var2 = new do0(context);
                    this.c = do0Var2;
                    do0Var2.a(u56Var.W1.i, false);
                    if (i13 == 32) {
                    }
                    if (u56Var.Y1) {
                    }
                }
                i7 = 1;
                if (yhf.h(u56Var.a).p()) {
                }
                i6 = i22;
                f6 = 1.0f;
                float f112 = i21 / i22;
                if (i13 != 18) {
                }
                if (i25 != 0) {
                }
                if (i13 != 11) {
                }
                if (u56Var.x2.isEmpty()) {
                }
                ce0 ce0Var2 = new ce0(context, false);
                ce0Var2.a.q = pm.M(3.33f);
                ce0Var2.setSize(pm.M(72.0f));
                ce0Var2.setStepFactor(0.4f);
                min = Math.min(arrayList3.size(), 3);
                ce0Var2.setCount(min);
                while (i8 < min) {
                }
                ce0Var2.a(false);
                addView(ce0Var2, f2i.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                qm8.w(textView14, i7, 20.0f);
                int i272 = eve.d5;
                qm8.y(textView14, i272, u56Var.K0, null, 2131748770);
                addView(textView14, f2i.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                fwe.X(textView22, i272, u56Var.K0);
                addView(textView22, f2i.t(-1, -2, 1, 32, 0, 32, 19));
                if (i13 == 34) {
                }
                ArrayList arrayList102 = u56Var.w2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(pm.X2(str3));
                ArrayList arrayList112 = u56Var.x2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = u56Var.w2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = pm.M(8.0f);
                u56Var.d2 = true;
                u56Var.s1();
            }
            if (i13 == 34) {
                int size9 = u56Var.v2.size();
                ArrayList arrayList13 = u56Var.v2;
                str = size9 == 1 ? md6.a0(null, null, 2131748805, wu2.n((w8d) arrayList13.get(0))) : md6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(u56Var.v2.size()));
            } else if (R3) {
                str = (String) u56Var.G2.f;
            } else {
                str = (String) ((yhf.h(u56Var.a).p() || u56Var.H2) ? u56Var.G2.e : u56Var.G2.d);
            }
        }
        z = R3;
        str2 = str;
        t56 t56Var2 = u56Var.G2;
        int i212 = t56Var2.b;
        int i222 = t56Var2.c;
        i6 = u56Var.q2;
        if (i13 != 3) {
        }
        i7 = 1;
        if (yhf.h(u56Var.a).p()) {
        }
        i6 = i222;
        f6 = 1.0f;
        float f1122 = i212 / i222;
        if (i13 != 18) {
        }
        if (i25 != 0) {
        }
        if (i13 != 11) {
        }
        if (u56Var.x2.isEmpty()) {
        }
        ce0 ce0Var22 = new ce0(context, false);
        ce0Var22.a.q = pm.M(3.33f);
        ce0Var22.setSize(pm.M(72.0f));
        ce0Var22.setStepFactor(0.4f);
        min = Math.min(arrayList3.size(), 3);
        ce0Var22.setCount(min);
        while (i8 < min) {
        }
        ce0Var22.a(false);
        addView(ce0Var22, f2i.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        qm8.w(textView142, i7, 20.0f);
        int i2722 = eve.d5;
        qm8.y(textView142, i2722, u56Var.K0, null, 2131748770);
        addView(textView142, f2i.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        fwe.X(textView222, i2722, u56Var.K0);
        addView(textView222, f2i.t(-1, -2, 1, 32, 0, 32, 19));
        if (i13 == 34) {
        }
        ArrayList arrayList1022 = u56Var.w2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(pm.X2(str3));
        ArrayList arrayList1122 = u56Var.x2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = u56Var.w2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = pm.M(8.0f);
        u56Var.d2 = true;
        u56Var.s1();
    }
}
