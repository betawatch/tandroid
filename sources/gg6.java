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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gg6 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final mo0 c;
    public LinearLayout d;
    public final /* synthetic */ ig6 e;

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
    /* JADX WARN: Removed duplicated region for block: B:227:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0568 A[LOOP:0: B:229:0x0566->B:230:0x0568, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0445  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gg6(ig6 ig6Var, Context context) {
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
        e eVar = ig6Var.q1;
        this.e = ig6Var;
        setOrientation(1);
        int i13 = ig6.Q2;
        setPadding(cm.M(6.0f) + ig6Var.v0, 0, cm.M(6.0f) + ig6Var.v0, 0);
        int i14 = ig6Var.b2;
        hg6 a1 = ig6.a1(i14, ig6Var.a);
        ig6Var.G2 = a1;
        int i15 = a1.a;
        ep7 s1 = ep7.s1(ig6Var.a);
        hs hsVar = s1.q4;
        boolean N3 = s1.N3();
        boolean d1 = ig6Var.d1();
        if (i14 == 31) {
            str = on6.M0(d1 ? 2131753589 : 2131753588, null);
        } else if (i14 == 32) {
            str = ig6Var.X0(true);
        } else if (i14 == 19) {
            bf2 bf2Var = ig6Var.a2;
            if (bf2Var != null) {
                int i16 = bf2Var.getMessageObject().k.from_boosts_applied;
                TLRPC.Chat Z0 = ig6Var.Z0();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) on6.G(i16, "GroupBoostedByUserWithTimes", muc.k(ig6Var.a2.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) on6.a0(null, null, 2131749182, Z0 == null ? "" : Z0.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof jn5) {
                str = on6.G(np0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ig6Var.X0(true));
                if (dg2.N(ig6Var.Z0()) && d1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) on6.M0(2131753316, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i14 == 18) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ig6Var.V1;
            if (tL_premium_boostsStatus.level == 0) {
                int i17 = d1 ? 2131749106 : 2131752319;
                int i18 = tL_premium_boostsStatus.next_level_boosts;
                str = on6.a0(null, null, i17, on6.G(i18, "MoreBoosts", Integer.valueOf(i18)));
            } else {
                int i19 = d1 ? 2131749104 : 2131752317;
                int i20 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts;
                str = on6.a0(null, null, i19, on6.G(i20, "MoreBoosts", Integer.valueOf(i20)), on6.G(ig6Var.V1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i14 == 20) {
            str = on6.a0(null, null, d1 ? 2131749103 : 2131752315, Integer.valueOf(ig6Var.V0()));
        } else if (i14 == 24) {
            str = on6.a0(null, null, d1 ? 2131749099 : 2131752312, Integer.valueOf(ig6Var.V0()));
        } else if (i14 == 29) {
            str = on6.a0(null, null, 2131749102, Integer.valueOf(hsVar.n2.f()));
        } else if (i14 == 30) {
            str = on6.a0(null, null, 2131752309, Integer.valueOf(hsVar.d2.f()));
        } else if (i14 == 35) {
            str = on6.a0(null, null, 2131752316, Integer.valueOf(hsVar.e2.f()));
        } else if (i14 == 25) {
            if (d1) {
                f5 = hsVar.m2.f();
                i5 = 2131749100;
            } else {
                f5 = hsVar.h2.f();
                i5 = 2131752313;
            }
            str = on6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i14 == 26) {
            if (d1) {
                f4 = hsVar.m2.f();
                i4 = 2131749095;
            } else {
                f4 = hsVar.h2.f();
                i4 = 2131752307;
            }
            str = on6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i14 == 27) {
            str = on6.a0(null, null, d1 ? 2131749097 : 2131752310, Integer.valueOf(hsVar.f2.f()));
        } else if (i14 == 28) {
            if (d1) {
                f3 = hsVar.o2.f();
                i3 = 2131749098;
            } else {
                f3 = hsVar.g2.f();
                i3 = 2131752311;
            }
            str = on6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i14 == 22) {
            if (d1) {
                f2 = hsVar.l2.f();
                i2 = 2131749096;
            } else {
                f2 = hsVar.p2.f();
                i2 = 2131752308;
            }
            str = on6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i14 == 23) {
            if (d1) {
                f = hsVar.i2.f();
                i = 2131749101;
            } else {
                f = hsVar.q2.f();
                i = 2131752314;
            }
            str = on6.a0(null, null, i, Integer.valueOf(f));
        } else if (i14 == 21) {
            int i21 = ig6Var.L2;
            str = on6.G(i21, "ReactionReachLvlForReaction", Integer.valueOf(i21));
        } else {
            if (i14 == 11) {
                boolean z3 = ig6Var.S1;
                TLRPC.Chat chat = ig6Var.I2;
                if (z3) {
                    boolean V = dg2.V(chat);
                    ArrayList arrayList4 = ig6Var.v2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = ig6Var.v2;
                        a0 = size3 == 1 ? on6.a0(null, null, 2131748840, gz2.p((TLRPC.User) arrayList5.get(0))) : on6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(ig6Var.v2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = ig6Var.v2;
                        a0 = size4 == 1 ? on6.a0(null, null, 2131748805, gz2.p((TLRPC.User) arrayList6.get(0))) : on6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(ig6Var.v2.size()));
                    }
                } else {
                    boolean V2 = dg2.V(chat);
                    ArrayList arrayList7 = ig6Var.v2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = ig6Var.v2;
                        a0 = size5 == 1 ? on6.a0(null, null, 2131748843, gz2.p((TLRPC.User) arrayList8.get(0))) : on6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(ig6Var.v2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = ig6Var.v2;
                        a0 = size6 == 1 ? on6.a0(null, null, 2131748808, gz2.p((TLRPC.User) arrayList9.get(0))) : on6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(ig6Var.v2.size()));
                    }
                }
                str2 = a0;
                z = true;
                hg6 hg6Var = ig6Var.G2;
                int i22 = hg6Var.b;
                int i23 = hg6Var.c;
                i6 = ig6Var.q2;
                if (i14 != 3) {
                    i6 = ep7.s1(ig6Var.a).L0.size() - 1;
                } else if (i14 == 7) {
                    i6 = ztc.c();
                } else if (i14 == 0) {
                    ArrayList W0 = ep7.s1(ig6Var.a).W0(0);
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
                    if (!ztc.h(ig6Var.a).p() || ig6Var.H2) {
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
                    if ((i14 != 11 || i14 == 34) && !ep7.s1(ig6Var.a).N3() && (!((arrayList = ig6Var.x2) == null || arrayList.isEmpty()) || ((arrayList2 = ig6Var.w2) != null && arrayList2.size() >= ig6Var.v2.size()))) {
                        arrayList3 = ig6Var.x2.isEmpty() ? ig6Var.w2 : ig6Var.x2;
                        de0 de0Var = new de0(context, false);
                        de0Var.a.q = cm.M(3.33f);
                        de0Var.setSize(cm.M(72.0f));
                        de0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        de0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            de0Var.b(i8, ig6Var.a, ep7.s1(ig6Var.a).X1(l));
                        }
                        de0Var.a(false);
                        addView(de0Var, zdf.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        wz8.w(textView, i7, 20.0f);
                        int i28 = j6c.d5;
                        wz8.y(textView, i28, ig6Var.K0, null, 2131748813);
                        addView(textView, zdf.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        m7c.X(textView2, i28, ig6Var.K0);
                        addView(textView2, zdf.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i14 == 34;
                        ArrayList arrayList10 = ig6Var.w2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= ig6Var.x2.size();
                        if (arrayList3.size() == 1) {
                            str3 = on6.a0(null, null, z4 ? 2131748852 : z5 ? 2131748822 : 2131748817, muc.l(ep7.s1(ig6Var.a).X1((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = on6.a0(null, null, z4 ? 2131748850 : z5 ? 2131748820 : 2131748812, muc.l(ep7.s1(ig6Var.a).X1((Long) arrayList3.get(0))), muc.l(ep7.s1(ig6Var.a).X1((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = on6.a0(null, null, z4 ? 2131748851 : z5 ? 2131748821 : 2131748814, muc.l(ep7.s1(ig6Var.a).X1((Long) arrayList3.get(0))), muc.l(ep7.s1(ig6Var.a).X1((Long) arrayList3.get(1))), muc.l(ep7.s1(ig6Var.a).X1((Long) arrayList3.get(2))));
                        } else {
                            String G = on6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", muc.l(ep7.s1(ig6Var.a).X1((Long) arrayList3.get(0))), muc.l(ep7.s1(ig6Var.a).X1((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int u0 = j6c.u0(j6c.b5, ig6Var.K0);
                            de0Var.b = new p09(j6c.uk, j6c.vk, -1, -1, null);
                            de0Var.c = new y2c(le9.l(size8, "+"), 12.0f, cm.q1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            de0Var.d = paint;
                            paint.setColor(u0);
                            str3 = G;
                        }
                        textView2.setText(cm.V2(str3));
                        ArrayList arrayList11 = ig6Var.x2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = ig6Var.w2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !ig6Var.S1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = cm.M(8.0f);
                            ig6Var.d2 = true;
                        } else {
                            final byte b2 = 0;
                            d09 d09Var = new d09(ig6Var.K0, context, false);
                            nkf.b(d09Var, 0.02f, 1.2f);
                            d09Var.b(on6.M0(2131748815, null), new View.OnClickListener(this) { // from class: eg6
                                public final /* synthetic */ gg6 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    gg6 gg6Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = gg6Var.e.E2;
                                            if (eVar2 != null) {
                                                vh0 vh0Var = new vh0();
                                                vh0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), vh0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            ig6 ig6Var2 = gg6Var.e;
                                            ig6Var2.q1.presentFragment(zw1.ka(ig6Var2.U1));
                                            ig6Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (ig6Var.v0 / cm.p) + 4.0f;
                            addView(d09Var, zdf.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            w8 w8Var = new w8(this, context);
                            w8Var.setGravity(17);
                            m7c.X(w8Var, j6c.t6, ig6Var.K0);
                            w8Var.setText(" " + on6.M0(2131748816, null) + " ");
                            w8Var.setTextSize(14.0f);
                            addView(w8Var, zdf.t(v18.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            wz8.w(textView3, 1, 20.0f);
                            wz8.y(textView3, i28, ig6Var.K0, null, 2131748856);
                            addView(textView3, zdf.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            m7c.X(textView4, i28, ig6Var.K0);
                            if (ig6Var.x2.size() <= 1) {
                                textView4.setText(on6.M0(2131748857, null));
                            } else {
                                textView4.setText(on6.L0(2131748858));
                            }
                            addView(textView4, zdf.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        ig6Var.r1();
                    }
                    if (i14 == 31 || i14 == 34) {
                        i9 = 6;
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        fg6 fg6Var = new fg6(this, context, i15, i27, i23, f11, ig6Var.K0);
                        ig6Var.r2 = fg6Var;
                        if (i26 != 0) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = ig6Var.V1;
                            if (tL_premium_boostsStatus2 != null) {
                                cj1 cj1Var = ig6Var.W1;
                                fg6Var.h(tL_premium_boostsStatus2, cj1Var != null && cj1Var.l);
                            }
                        } else {
                            fg6Var.setBagePosition(f6);
                            ig6Var.r2.setType(i14);
                            ig6Var.r2.x.setVisibility(8);
                            if (z) {
                                fg6 fg6Var2 = ig6Var.r2;
                                fg6Var2.M.setVisibility(8);
                                of6 of6Var = fg6Var2.e;
                                if (of6Var != null) {
                                    of6Var.setPadding(cm.M(24.0f), cm.M(3.0f), cm.M(24.0f), cm.M(3.0f));
                                }
                                fg6Var2.N = true;
                            } else if (ztc.h(ig6Var.a).p() || ig6Var.H2) {
                                ig6Var.r2.w.setVisibility(8);
                                fg6 fg6Var3 = ig6Var.r2;
                                i9 = 6;
                                if (i14 == 6) {
                                    fg6Var3.x.setText("2 GB");
                                } else {
                                    fg6Var3.x.setText(Integer.toString(i22));
                                }
                                z2 = false;
                                ig6Var.r2.x.setVisibility(0);
                                i12 = 2;
                                if (i14 != i12 || i14 == 5) {
                                    ig6Var.r2.L = z2;
                                }
                                addView(ig6Var.r2, zdf.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i12 = 2;
                        i9 = 6;
                        z2 = false;
                        if (i14 != i12) {
                        }
                        ig6Var.r2.L = z2;
                        addView(ig6Var.r2, zdf.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i14 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i10 = 17;
                        frameLayout.addView(imageView, zdf.e(-2, -2, 17));
                        int M = cm.M(79.0f);
                        int i29 = j6c.xi;
                        ShapeDrawable H = j6c.H(M, j6c.t0(i29));
                        i7c M2 = m7c.M(i29);
                        frameLayout.setBackground(H);
                        m7c.j(frameLayout, H, M2, null, null);
                        addView(frameLayout, zdf.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i10 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(cm.o());
                    if (i14 == 31) {
                        this.a.setText(on6.L0(2131753587));
                    } else if (i14 == 32) {
                        this.a.setText(ig6Var.Y0());
                    } else if (i14 == 19) {
                        boolean z6 = eVar instanceof jn5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(on6.L0(2131753340));
                        } else {
                            textView6.setText(ig6Var.Y0());
                        }
                    } else if (i14 == 30) {
                        this.a.setText(ig6Var.Y0());
                    } else if (i14 == 35) {
                        this.a.setText(on6.L0(2131743397));
                    } else if (i14 == 18) {
                        int i30 = ig6Var.V1.level;
                        TextView textView7 = this.a;
                        if (i30 == 0) {
                            textView7.setText(on6.L0(2131753516));
                        } else {
                            textView7.setText(on6.L0(2131753331));
                        }
                    } else if (i14 == 21) {
                        this.a.setText(on6.L0(2131746011));
                    } else if (i14 == 20) {
                        this.a.setText(on6.L0(2131753522));
                    } else if (i14 == 24) {
                        this.a.setText(on6.L0(2131753518));
                    } else if (i14 == 27) {
                        this.a.setText(on6.L0(2131753519));
                    } else if (i14 == 28) {
                        this.a.setText(on6.L0(2131753517));
                    } else if (i14 == 25) {
                        this.a.setText(on6.L0(2131753521));
                    } else if (i14 == 26) {
                        this.a.setText(on6.L0(2131753512));
                    } else {
                        if (i14 != 29) {
                            i11 = 22;
                            if (i14 == 22 || i14 == 23) {
                                this.a.setText(on6.L0(2131753513));
                            } else if (i14 == 11) {
                                boolean z7 = ig6Var.S1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(on6.L0(2131752368));
                                } else {
                                    textView8.setText(on6.L0(2131752366));
                                }
                            } else if (i14 == 34) {
                                this.a.setText(on6.L0(2131752596));
                            } else if (i14 == i9) {
                                this.a.setText(on6.L0(2131750786));
                            } else if (i14 != 14 || ig6Var.R1 <= 1) {
                                this.a.setText(on6.L0(2131748660));
                            } else {
                                this.a.setText(on6.L0(2131751677));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i31 = j6c.A6;
                            m7c.X(textView9, i31, ig6Var.K0);
                            this.a.setGravity(i10);
                            if (i14 != 19 || i14 == 32 || ig6Var.e1()) {
                                mo0 mo0Var = new mo0(context);
                                this.c = mo0Var;
                                mo0Var.a(ig6Var.W1.i, false);
                                if (i14 == 32) {
                                    mo0Var.setVisibility(8);
                                }
                                if (ig6Var.Y1) {
                                    addView(this.a, zdf.t(-2, -2, 1, 0, z ? 8 : i11, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M3 = cm.M(f7);
                                    int i32 = j6c.U6;
                                    m7c.B(frameLayout2, j6c.Y(M3, j6c.u0(i32, ig6Var.K0)), m7c.M(i32), ig6Var.K0);
                                    xf0 xf0Var = new xf0(getContext());
                                    xf0Var.setRoundRadius(cm.M(f7));
                                    TLRPC.Chat M0 = ep7.s1(ig6Var.a).M0(Long.valueOf(-ig6Var.U1));
                                    ld0 ld0Var = new ld0();
                                    ld0Var.p(M0);
                                    xf0Var.g(M0, ld0Var);
                                    frameLayout2.addView(xf0Var, zdf.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (M0 != null) {
                                        textView10.setText(M0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    m7c.X(textView10, i31, ig6Var.K0);
                                    frameLayout2.addView(textView10, zdf.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, zdf.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(mo0Var, zdf.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, zdf.t(-2, 38, 17, 0, -4, 0, 12));
                                    nkf.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: eg6
                                        public final /* synthetic */ gg6 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            gg6 gg6Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = gg6Var.e.E2;
                                                    if (eVar2 != null) {
                                                        vh0 vh0Var = new vh0();
                                                        vh0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), vh0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ig6 ig6Var2 = gg6Var.e;
                                                    ig6Var2.q1.presentFragment(zw1.ka(ig6Var2.U1));
                                                    ig6Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView11 = new TextView(context);
                                    this.b = textView11;
                                    textView11.setText(cm.V2(str2));
                                    this.b.setTextSize(b, f7);
                                    this.b.setGravity(b);
                                    TextView textView12 = this.b;
                                    textView12.setLineSpacing(textView12.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                                    if (i14 != 18) {
                                        f6c f6cVar = ig6Var.K0;
                                        boolean z8 = f6cVar instanceof y93;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            m7c.X(textView13, j6c.s6, f6cVar);
                                        } else {
                                            m7c.X(textView13, i31, f6cVar);
                                        }
                                    } else {
                                        m7c.X(this.b, i31, ig6Var.K0);
                                    }
                                    View view = this.b;
                                    if (i14 != 19) {
                                        addView(view, zdf.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, zdf.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i14 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = cm.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = cm.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = cm.M(12.0f);
                                    }
                                    ig6Var.r1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, zdf.p(-2, -2, 1.0f, 0));
                                this.d.addView(mo0Var, zdf.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, zdf.t(-2, -2, 1, 12, z ? 8 : i11, 12, 9));
                            } else {
                                addView(this.a, zdf.t(-2, -2, 1, 0, z ? 8 : i11, 0, 10));
                            }
                            b = 1;
                            TextView textView112 = new TextView(context);
                            this.b = textView112;
                            textView112.setText(cm.V2(str2));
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
                            ig6Var.r1();
                            return;
                        }
                        this.a.setText(on6.L0(2131753520));
                    }
                    i11 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i312 = j6c.A6;
                    m7c.X(textView92, i312, ig6Var.K0);
                    this.a.setGravity(i10);
                    if (i14 != 19) {
                    }
                    mo0 mo0Var2 = new mo0(context);
                    this.c = mo0Var2;
                    mo0Var2.a(ig6Var.W1.i, false);
                    if (i14 == 32) {
                    }
                    if (ig6Var.Y1) {
                    }
                }
                i7 = 1;
                if (ztc.h(ig6Var.a).p()) {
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
                if (ig6Var.x2.isEmpty()) {
                }
                de0 de0Var2 = new de0(context, false);
                de0Var2.a.q = cm.M(3.33f);
                de0Var2.setSize(cm.M(72.0f));
                de0Var2.setStepFactor(0.4f);
                min = Math.min(arrayList3.size(), 3);
                de0Var2.setCount(min);
                while (i8 < min) {
                }
                de0Var2.a(false);
                addView(de0Var2, zdf.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                wz8.w(textView14, i7, 20.0f);
                int i282 = j6c.d5;
                wz8.y(textView14, i282, ig6Var.K0, null, 2131748813);
                addView(textView14, zdf.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                m7c.X(textView22, i282, ig6Var.K0);
                addView(textView22, zdf.t(-1, -2, 1, 32, 0, 32, 19));
                if (i14 == 34) {
                }
                ArrayList arrayList102 = ig6Var.w2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(cm.V2(str3));
                ArrayList arrayList112 = ig6Var.x2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = ig6Var.w2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = cm.M(8.0f);
                ig6Var.d2 = true;
                ig6Var.r1();
            }
            if (i14 == 34) {
                int size9 = ig6Var.v2.size();
                ArrayList arrayList13 = ig6Var.v2;
                str = size9 == 1 ? on6.a0(null, null, 2131748848, gz2.p((TLRPC.User) arrayList13.get(0))) : on6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(ig6Var.v2.size()));
            } else if (N3) {
                str = (String) ig6Var.G2.f;
            } else {
                str = (String) ((ztc.h(ig6Var.a).p() || ig6Var.H2) ? ig6Var.G2.e : ig6Var.G2.d);
            }
        }
        z = N3;
        str2 = str;
        hg6 hg6Var2 = ig6Var.G2;
        int i222 = hg6Var2.b;
        int i232 = hg6Var2.c;
        i6 = ig6Var.q2;
        if (i14 != 3) {
        }
        i7 = 1;
        if (ztc.h(ig6Var.a).p()) {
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
        if (ig6Var.x2.isEmpty()) {
        }
        de0 de0Var22 = new de0(context, false);
        de0Var22.a.q = cm.M(3.33f);
        de0Var22.setSize(cm.M(72.0f));
        de0Var22.setStepFactor(0.4f);
        min = Math.min(arrayList3.size(), 3);
        de0Var22.setCount(min);
        while (i8 < min) {
        }
        de0Var22.a(false);
        addView(de0Var22, zdf.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        wz8.w(textView142, i7, 20.0f);
        int i2822 = j6c.d5;
        wz8.y(textView142, i2822, ig6Var.K0, null, 2131748813);
        addView(textView142, zdf.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        m7c.X(textView222, i2822, ig6Var.K0);
        addView(textView222, zdf.t(-1, -2, 1, 32, 0, 32, 19));
        if (i14 == 34) {
        }
        ArrayList arrayList1022 = ig6Var.w2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(cm.V2(str3));
        ArrayList arrayList1122 = ig6Var.x2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = ig6Var.w2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = cm.M(8.0f);
        ig6Var.d2 = true;
        ig6Var.r1();
    }
}
