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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nh6 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final lp0 c;
    public LinearLayout d;
    public final /* synthetic */ ph6 e;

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
    public nh6(ph6 ph6Var, Context context) {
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
        e eVar = ph6Var.q1;
        this.e = ph6Var;
        setOrientation(1);
        int i13 = ph6.Q2;
        setPadding(cn.M(6.0f) + ph6Var.v0, 0, cn.M(6.0f) + ph6Var.v0, 0);
        int i14 = ph6Var.b2;
        oh6 b1 = ph6.b1(i14, ph6Var.a);
        ph6Var.G2 = b1;
        int i15 = b1.a;
        cq7 w1 = cq7.w1(ph6Var.a);
        ht htVar = w1.r4;
        boolean S3 = w1.S3();
        boolean e1 = ph6Var.e1();
        if (i14 == 31) {
            str = uo6.M0(e1 ? 2131753557 : 2131753556, null);
        } else if (i14 == 32) {
            str = ph6Var.Y0(true);
        } else if (i14 == 19) {
            dg2 dg2Var = ph6Var.a2;
            if (dg2Var != null) {
                int i16 = dg2Var.getMessageObject().k.from_boosts_applied;
                TLRPC.Chat a1 = ph6Var.a1();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) uo6.G(i16, "GroupBoostedByUserWithTimes", lvc.k(ph6Var.a2.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) uo6.a0(null, null, 2131749139, a1 == null ? "" : a1.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof mo5) {
                str = uo6.G(mq0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ph6Var.Y0(true));
                if (fh2.N(ph6Var.a1()) && e1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) uo6.M0(2131753284, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i14 == 18) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ph6Var.V1;
            if (tL_premium_boostsStatus.level == 0) {
                int i17 = e1 ? 2131749063 : 2131752284;
                int i18 = tL_premium_boostsStatus.next_level_boosts;
                str = uo6.a0(null, null, i17, uo6.G(i18, "MoreBoosts", Integer.valueOf(i18)));
            } else {
                int i19 = e1 ? 2131749061 : 2131752282;
                int i20 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts;
                str = uo6.a0(null, null, i19, uo6.G(i20, "MoreBoosts", Integer.valueOf(i20)), uo6.G(ph6Var.V1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i14 == 20) {
            str = uo6.a0(null, null, e1 ? 2131749060 : 2131752280, Integer.valueOf(ph6Var.W0()));
        } else if (i14 == 24) {
            str = uo6.a0(null, null, e1 ? 2131749056 : 2131752277, Integer.valueOf(ph6Var.W0()));
        } else if (i14 == 29) {
            str = uo6.a0(null, null, 2131749059, Integer.valueOf(htVar.s2.f()));
        } else if (i14 == 30) {
            str = uo6.a0(null, null, 2131752274, Integer.valueOf(htVar.i2.f()));
        } else if (i14 == 35) {
            str = uo6.a0(null, null, 2131752281, Integer.valueOf(htVar.j2.f()));
        } else if (i14 == 25) {
            if (e1) {
                f5 = htVar.r2.f();
                i5 = 2131749057;
            } else {
                f5 = htVar.m2.f();
                i5 = 2131752278;
            }
            str = uo6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i14 == 26) {
            if (e1) {
                f4 = htVar.r2.f();
                i4 = 2131749052;
            } else {
                f4 = htVar.m2.f();
                i4 = 2131752272;
            }
            str = uo6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i14 == 27) {
            str = uo6.a0(null, null, e1 ? 2131749054 : 2131752275, Integer.valueOf(htVar.k2.f()));
        } else if (i14 == 28) {
            if (e1) {
                f3 = htVar.t2.f();
                i3 = 2131749055;
            } else {
                f3 = htVar.l2.f();
                i3 = 2131752276;
            }
            str = uo6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i14 == 22) {
            if (e1) {
                f2 = htVar.q2.f();
                i2 = 2131749053;
            } else {
                f2 = htVar.u2.f();
                i2 = 2131752273;
            }
            str = uo6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i14 == 23) {
            if (e1) {
                f = htVar.n2.f();
                i = 2131749058;
            } else {
                f = htVar.v2.f();
                i = 2131752279;
            }
            str = uo6.a0(null, null, i, Integer.valueOf(f));
        } else if (i14 == 21) {
            int i21 = ph6Var.L2;
            str = uo6.G(i21, "ReactionReachLvlForReaction", Integer.valueOf(i21));
        } else {
            if (i14 == 11) {
                boolean z3 = ph6Var.S1;
                TLRPC.Chat chat = ph6Var.I2;
                if (z3) {
                    boolean V = fh2.V(chat);
                    ArrayList arrayList4 = ph6Var.v2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = ph6Var.v2;
                        a0 = size3 == 1 ? uo6.a0(null, null, 2131748797, h03.p((TLRPC.User) arrayList5.get(0))) : uo6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(ph6Var.v2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = ph6Var.v2;
                        a0 = size4 == 1 ? uo6.a0(null, null, 2131748762, h03.p((TLRPC.User) arrayList6.get(0))) : uo6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(ph6Var.v2.size()));
                    }
                } else {
                    boolean V2 = fh2.V(chat);
                    ArrayList arrayList7 = ph6Var.v2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = ph6Var.v2;
                        a0 = size5 == 1 ? uo6.a0(null, null, 2131748800, h03.p((TLRPC.User) arrayList8.get(0))) : uo6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(ph6Var.v2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = ph6Var.v2;
                        a0 = size6 == 1 ? uo6.a0(null, null, 2131748765, h03.p((TLRPC.User) arrayList9.get(0))) : uo6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(ph6Var.v2.size()));
                    }
                }
                str2 = a0;
                z = true;
                oh6 oh6Var = ph6Var.G2;
                int i22 = oh6Var.b;
                int i23 = oh6Var.c;
                i6 = ph6Var.q2;
                if (i14 != 3) {
                    i6 = cq7.w1(ph6Var.a).L0.size() - 1;
                } else if (i14 == 7) {
                    i6 = yuc.c();
                } else if (i14 == 0) {
                    ArrayList Y0 = cq7.w1(ph6Var.a).Y0(0);
                    i7 = 1;
                    int size7 = Y0.size();
                    int i24 = 0;
                    for (int i25 = 0; i25 < size7; i25++) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) Y0.get(i25);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && dialog.pinned) {
                            i24++;
                        }
                    }
                    i6 = i24;
                    if (!yuc.h(ph6Var.a).p() || ph6Var.H2) {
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
                    if ((i14 != 11 || i14 == 34) && !cq7.w1(ph6Var.a).S3() && (!((arrayList = ph6Var.x2) == null || arrayList.isEmpty()) || ((arrayList2 = ph6Var.w2) != null && arrayList2.size() >= ph6Var.v2.size()))) {
                        arrayList3 = ph6Var.x2.isEmpty() ? ph6Var.w2 : ph6Var.x2;
                        df0 df0Var = new df0(context, false);
                        df0Var.a.q = cn.M(3.33f);
                        df0Var.setSize(cn.M(72.0f));
                        df0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        df0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            df0Var.b(i8, ph6Var.a, cq7.w1(ph6Var.a).b2(l));
                        }
                        df0Var.a(false);
                        addView(df0Var, eff.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        k09.w(textView, i7, 20.0f);
                        int i28 = d7c.d5;
                        k09.y(textView, i28, ph6Var.K0, null, 2131748770);
                        addView(textView, eff.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        f8c.X(textView2, i28, ph6Var.K0);
                        addView(textView2, eff.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i14 == 34;
                        ArrayList arrayList10 = ph6Var.w2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= ph6Var.x2.size();
                        if (arrayList3.size() == 1) {
                            str3 = uo6.a0(null, null, z4 ? 2131748809 : z5 ? 2131748779 : 2131748774, lvc.l(cq7.w1(ph6Var.a).b2((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = uo6.a0(null, null, z4 ? 2131748807 : z5 ? 2131748777 : 2131748769, lvc.l(cq7.w1(ph6Var.a).b2((Long) arrayList3.get(0))), lvc.l(cq7.w1(ph6Var.a).b2((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = uo6.a0(null, null, z4 ? 2131748808 : z5 ? 2131748778 : 2131748771, lvc.l(cq7.w1(ph6Var.a).b2((Long) arrayList3.get(0))), lvc.l(cq7.w1(ph6Var.a).b2((Long) arrayList3.get(1))), lvc.l(cq7.w1(ph6Var.a).b2((Long) arrayList3.get(2))));
                        } else {
                            String G = uo6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", lvc.l(cq7.w1(ph6Var.a).b2((Long) arrayList3.get(0))), lvc.l(cq7.w1(ph6Var.a).b2((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int u0 = d7c.u0(d7c.b5, ph6Var.K0);
                            df0Var.b = new d19(d7c.uk, d7c.vk, -1, -1, null);
                            df0Var.c = new t3c(bxb.i(size8, "+"), 12.0f, cn.r1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            df0Var.d = paint;
                            paint.setColor(u0);
                            str3 = G;
                        }
                        textView2.setText(cn.W2(str3));
                        ArrayList arrayList11 = ph6Var.x2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = ph6Var.w2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !ph6Var.S1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = cn.M(8.0f);
                            ph6Var.d2 = true;
                        } else {
                            final byte b2 = 0;
                            r09 r09Var = new r09(ph6Var.K0, context, false);
                            slf.b(r09Var, 0.02f, 1.2f);
                            r09Var.b(uo6.M0(2131748772, null), new View.OnClickListener(this) { // from class: lh6
                                public final /* synthetic */ nh6 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    nh6 nh6Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = nh6Var.e.E2;
                                            if (eVar2 != null) {
                                                wi0 wi0Var = new wi0();
                                                wi0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), wi0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            ph6 ph6Var2 = nh6Var.e;
                                            ph6Var2.q1.presentFragment(wx1.oa(ph6Var2.U1));
                                            ph6Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (ph6Var.v0 / cn.p) + 4.0f;
                            addView(r09Var, eff.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            w8 w8Var = new w8(this, context);
                            w8Var.setGravity(17);
                            f8c.X(w8Var, d7c.t6, ph6Var.K0);
                            w8Var.setText(" " + uo6.M0(2131748773, null) + " ");
                            w8Var.setTextSize(14.0f);
                            addView(w8Var, eff.t(v28.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            k09.w(textView3, 1, 20.0f);
                            k09.y(textView3, i28, ph6Var.K0, null, 2131748813);
                            addView(textView3, eff.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            f8c.X(textView4, i28, ph6Var.K0);
                            if (ph6Var.x2.size() <= 1) {
                                textView4.setText(uo6.M0(2131748814, null));
                            } else {
                                textView4.setText(uo6.L0(2131748815));
                            }
                            addView(textView4, eff.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        ph6Var.s1();
                    }
                    if (i14 == 31 || i14 == 34) {
                        i9 = 6;
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        mh6 mh6Var = new mh6(this, context, i15, i27, i23, f11, ph6Var.K0);
                        ph6Var.r2 = mh6Var;
                        if (i26 != 0) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = ph6Var.V1;
                            if (tL_premium_boostsStatus2 != null) {
                                yj1 yj1Var = ph6Var.W1;
                                mh6Var.h(tL_premium_boostsStatus2, yj1Var != null && yj1Var.l);
                            }
                        } else {
                            mh6Var.setBagePosition(f6);
                            ph6Var.r2.setType(i14);
                            ph6Var.r2.x.setVisibility(8);
                            if (z) {
                                mh6 mh6Var2 = ph6Var.r2;
                                mh6Var2.M.setVisibility(8);
                                vg6 vg6Var = mh6Var2.e;
                                if (vg6Var != null) {
                                    vg6Var.setPadding(cn.M(24.0f), cn.M(3.0f), cn.M(24.0f), cn.M(3.0f));
                                }
                                mh6Var2.N = true;
                            } else if (yuc.h(ph6Var.a).p() || ph6Var.H2) {
                                ph6Var.r2.w.setVisibility(8);
                                mh6 mh6Var3 = ph6Var.r2;
                                i9 = 6;
                                if (i14 == 6) {
                                    mh6Var3.x.setText("2 GB");
                                } else {
                                    mh6Var3.x.setText(Integer.toString(i22));
                                }
                                z2 = false;
                                ph6Var.r2.x.setVisibility(0);
                                i12 = 2;
                                if (i14 != i12 || i14 == 5) {
                                    ph6Var.r2.L = z2;
                                }
                                addView(ph6Var.r2, eff.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i12 = 2;
                        i9 = 6;
                        z2 = false;
                        if (i14 != i12) {
                        }
                        ph6Var.r2.L = z2;
                        addView(ph6Var.r2, eff.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i14 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i10 = 17;
                        frameLayout.addView(imageView, eff.e(-2, -2, 17));
                        int M = cn.M(79.0f);
                        int i29 = d7c.xi;
                        ShapeDrawable I = d7c.I(M, d7c.t0(i29));
                        b8c M2 = f8c.M(i29);
                        frameLayout.setBackground(I);
                        f8c.j(frameLayout, I, M2, null, null);
                        addView(frameLayout, eff.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i10 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(cn.o());
                    if (i14 == 31) {
                        this.a.setText(uo6.L0(2131753555));
                    } else if (i14 == 32) {
                        this.a.setText(ph6Var.Z0());
                    } else if (i14 == 19) {
                        boolean z6 = eVar instanceof mo5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(uo6.L0(2131753308));
                        } else {
                            textView6.setText(ph6Var.Z0());
                        }
                    } else if (i14 == 30) {
                        this.a.setText(ph6Var.Z0());
                    } else if (i14 == 35) {
                        this.a.setText(uo6.L0(2131743324));
                    } else if (i14 == 18) {
                        int i30 = ph6Var.V1.level;
                        TextView textView7 = this.a;
                        if (i30 == 0) {
                            textView7.setText(uo6.L0(2131753484));
                        } else {
                            textView7.setText(uo6.L0(2131753299));
                        }
                    } else if (i14 == 21) {
                        this.a.setText(uo6.L0(2131745969));
                    } else if (i14 == 20) {
                        this.a.setText(uo6.L0(2131753490));
                    } else if (i14 == 24) {
                        this.a.setText(uo6.L0(2131753486));
                    } else if (i14 == 27) {
                        this.a.setText(uo6.L0(2131753487));
                    } else if (i14 == 28) {
                        this.a.setText(uo6.L0(2131753485));
                    } else if (i14 == 25) {
                        this.a.setText(uo6.L0(2131753489));
                    } else if (i14 == 26) {
                        this.a.setText(uo6.L0(2131753480));
                    } else {
                        if (i14 != 29) {
                            i11 = 22;
                            if (i14 == 22 || i14 == 23) {
                                this.a.setText(uo6.L0(2131753481));
                            } else if (i14 == 11) {
                                boolean z7 = ph6Var.S1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(uo6.L0(2131752333));
                                } else {
                                    textView8.setText(uo6.L0(2131752331));
                                }
                            } else if (i14 == 34) {
                                this.a.setText(uo6.L0(2131752564));
                            } else if (i14 == i9) {
                                this.a.setText(uo6.L0(2131750750));
                            } else if (i14 != 14 || ph6Var.R1 <= 1) {
                                this.a.setText(uo6.L0(2131748617));
                            } else {
                                this.a.setText(uo6.L0(2131751641));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i31 = d7c.A6;
                            f8c.X(textView9, i31, ph6Var.K0);
                            this.a.setGravity(i10);
                            if (i14 != 19 || i14 == 32 || ph6Var.f1()) {
                                lp0 lp0Var = new lp0(context);
                                this.c = lp0Var;
                                lp0Var.a(ph6Var.W1.i, false);
                                if (i14 == 32) {
                                    lp0Var.setVisibility(8);
                                }
                                if (ph6Var.Y1) {
                                    addView(this.a, eff.t(-2, -2, 1, 0, z ? 8 : i11, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M3 = cn.M(f7);
                                    int i32 = d7c.U6;
                                    f8c.B(frameLayout2, d7c.Z(M3, d7c.u0(i32, ph6Var.K0)), f8c.M(i32), ph6Var.K0);
                                    yg0 yg0Var = new yg0(getContext());
                                    yg0Var.setRoundRadius(cn.M(f7));
                                    TLRPC.Chat O0 = cq7.w1(ph6Var.a).O0(Long.valueOf(-ph6Var.U1));
                                    le0 le0Var = new le0();
                                    le0Var.p(O0);
                                    yg0Var.g(O0, le0Var);
                                    frameLayout2.addView(yg0Var, eff.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (O0 != null) {
                                        textView10.setText(O0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    f8c.X(textView10, i31, ph6Var.K0);
                                    frameLayout2.addView(textView10, eff.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, eff.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(lp0Var, eff.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, eff.t(-2, 38, 17, 0, -4, 0, 12));
                                    slf.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: lh6
                                        public final /* synthetic */ nh6 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            nh6 nh6Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = nh6Var.e.E2;
                                                    if (eVar2 != null) {
                                                        wi0 wi0Var = new wi0();
                                                        wi0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), wi0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ph6 ph6Var2 = nh6Var.e;
                                                    ph6Var2.q1.presentFragment(wx1.oa(ph6Var2.U1));
                                                    ph6Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView11 = new TextView(context);
                                    this.b = textView11;
                                    textView11.setText(cn.W2(str2));
                                    this.b.setTextSize(b, f7);
                                    this.b.setGravity(b);
                                    TextView textView12 = this.b;
                                    textView12.setLineSpacing(textView12.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                                    if (i14 != 18) {
                                        z6c z6cVar = ph6Var.K0;
                                        boolean z8 = z6cVar instanceof ab3;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            f8c.X(textView13, d7c.s6, z6cVar);
                                        } else {
                                            f8c.X(textView13, i31, z6cVar);
                                        }
                                    } else {
                                        f8c.X(this.b, i31, ph6Var.K0);
                                    }
                                    View view = this.b;
                                    if (i14 != 19) {
                                        addView(view, eff.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, eff.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i14 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = cn.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = cn.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = cn.M(12.0f);
                                    }
                                    ph6Var.s1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, eff.p(-2, -2, 1.0f, 0));
                                this.d.addView(lp0Var, eff.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, eff.t(-2, -2, 1, 12, z ? 8 : i11, 12, 9));
                            } else {
                                addView(this.a, eff.t(-2, -2, 1, 0, z ? 8 : i11, 0, 10));
                            }
                            b = 1;
                            TextView textView112 = new TextView(context);
                            this.b = textView112;
                            textView112.setText(cn.W2(str2));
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
                            ph6Var.s1();
                            return;
                        }
                        this.a.setText(uo6.L0(2131753488));
                    }
                    i11 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i312 = d7c.A6;
                    f8c.X(textView92, i312, ph6Var.K0);
                    this.a.setGravity(i10);
                    if (i14 != 19) {
                    }
                    lp0 lp0Var2 = new lp0(context);
                    this.c = lp0Var2;
                    lp0Var2.a(ph6Var.W1.i, false);
                    if (i14 == 32) {
                    }
                    if (ph6Var.Y1) {
                    }
                }
                i7 = 1;
                if (yuc.h(ph6Var.a).p()) {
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
                if (ph6Var.x2.isEmpty()) {
                }
                df0 df0Var2 = new df0(context, false);
                df0Var2.a.q = cn.M(3.33f);
                df0Var2.setSize(cn.M(72.0f));
                df0Var2.setStepFactor(0.4f);
                min = Math.min(arrayList3.size(), 3);
                df0Var2.setCount(min);
                while (i8 < min) {
                }
                df0Var2.a(false);
                addView(df0Var2, eff.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                k09.w(textView14, i7, 20.0f);
                int i282 = d7c.d5;
                k09.y(textView14, i282, ph6Var.K0, null, 2131748770);
                addView(textView14, eff.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                f8c.X(textView22, i282, ph6Var.K0);
                addView(textView22, eff.t(-1, -2, 1, 32, 0, 32, 19));
                if (i14 == 34) {
                }
                ArrayList arrayList102 = ph6Var.w2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(cn.W2(str3));
                ArrayList arrayList112 = ph6Var.x2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = ph6Var.w2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = cn.M(8.0f);
                ph6Var.d2 = true;
                ph6Var.s1();
            }
            if (i14 == 34) {
                int size9 = ph6Var.v2.size();
                ArrayList arrayList13 = ph6Var.v2;
                str = size9 == 1 ? uo6.a0(null, null, 2131748805, h03.p((TLRPC.User) arrayList13.get(0))) : uo6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(ph6Var.v2.size()));
            } else if (S3) {
                str = (String) ph6Var.G2.f;
            } else {
                str = (String) ((yuc.h(ph6Var.a).p() || ph6Var.H2) ? ph6Var.G2.e : ph6Var.G2.d);
            }
        }
        z = S3;
        str2 = str;
        oh6 oh6Var2 = ph6Var.G2;
        int i222 = oh6Var2.b;
        int i232 = oh6Var2.c;
        i6 = ph6Var.q2;
        if (i14 != 3) {
        }
        i7 = 1;
        if (yuc.h(ph6Var.a).p()) {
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
        if (ph6Var.x2.isEmpty()) {
        }
        df0 df0Var22 = new df0(context, false);
        df0Var22.a.q = cn.M(3.33f);
        df0Var22.setSize(cn.M(72.0f));
        df0Var22.setStepFactor(0.4f);
        min = Math.min(arrayList3.size(), 3);
        df0Var22.setCount(min);
        while (i8 < min) {
        }
        df0Var22.a(false);
        addView(df0Var22, eff.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        k09.w(textView142, i7, 20.0f);
        int i2822 = d7c.d5;
        k09.y(textView142, i2822, ph6Var.K0, null, 2131748770);
        addView(textView142, eff.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        f8c.X(textView222, i2822, ph6Var.K0);
        addView(textView222, eff.t(-1, -2, 1, 32, 0, 32, 19));
        if (i14 == 34) {
        }
        ArrayList arrayList1022 = ph6Var.w2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(cn.W2(str3));
        ArrayList arrayList1122 = ph6Var.x2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = ph6Var.w2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = cn.M(8.0f);
        ph6Var.d2 = true;
        ph6Var.s1();
    }
}
