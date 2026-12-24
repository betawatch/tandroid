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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ph6 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final mp0 c;
    public LinearLayout d;
    public final /* synthetic */ rh6 e;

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
    public ph6(rh6 rh6Var, Context context) {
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
        e eVar = rh6Var.q1;
        this.e = rh6Var;
        setOrientation(1);
        int i13 = rh6.Q2;
        setPadding(cn.M(6.0f) + rh6Var.v0, 0, cn.M(6.0f) + rh6Var.v0, 0);
        int i14 = rh6Var.b2;
        qh6 b1 = rh6.b1(i14, rh6Var.a);
        rh6Var.G2 = b1;
        int i15 = b1.a;
        pq7 v1 = pq7.v1(rh6Var.a);
        ht htVar = v1.r4;
        boolean R3 = v1.R3();
        boolean e1 = rh6Var.e1();
        if (i14 == 31) {
            str = xo6.M0(e1 ? 2131753557 : 2131753556, null);
        } else if (i14 == 32) {
            str = rh6Var.Y0(true);
        } else if (i14 == 19) {
            eg2 eg2Var = rh6Var.a2;
            if (eg2Var != null) {
                int i16 = eg2Var.getMessageObject().k.from_boosts_applied;
                TLRPC.Chat a1 = rh6Var.a1();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) xo6.G(i16, "GroupBoostedByUserWithTimes", uwc.k(rh6Var.a2.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) xo6.a0(null, null, 2131749136, a1 == null ? "" : a1.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof qo5) {
                str = xo6.G(nq0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rh6Var.Y0(true));
                if (hh2.N(rh6Var.a1()) && e1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) xo6.M0(2131753284, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i14 == 18) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = rh6Var.V1;
            if (tL_premium_boostsStatus.level == 0) {
                int i17 = e1 ? 2131749060 : 2131752284;
                int i18 = tL_premium_boostsStatus.next_level_boosts;
                str = xo6.a0(null, null, i17, xo6.G(i18, "MoreBoosts", Integer.valueOf(i18)));
            } else {
                int i19 = e1 ? 2131749058 : 2131752282;
                int i20 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts;
                str = xo6.a0(null, null, i19, xo6.G(i20, "MoreBoosts", Integer.valueOf(i20)), xo6.G(rh6Var.V1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i14 == 20) {
            str = xo6.a0(null, null, e1 ? 2131749057 : 2131752280, Integer.valueOf(rh6Var.W0()));
        } else if (i14 == 24) {
            str = xo6.a0(null, null, e1 ? 2131749053 : 2131752277, Integer.valueOf(rh6Var.W0()));
        } else if (i14 == 29) {
            str = xo6.a0(null, null, 2131749056, Integer.valueOf(htVar.s2.f()));
        } else if (i14 == 30) {
            str = xo6.a0(null, null, 2131752274, Integer.valueOf(htVar.i2.f()));
        } else if (i14 == 35) {
            str = xo6.a0(null, null, 2131752281, Integer.valueOf(htVar.j2.f()));
        } else if (i14 == 25) {
            if (e1) {
                f5 = htVar.r2.f();
                i5 = 2131749054;
            } else {
                f5 = htVar.m2.f();
                i5 = 2131752278;
            }
            str = xo6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i14 == 26) {
            if (e1) {
                f4 = htVar.r2.f();
                i4 = 2131749049;
            } else {
                f4 = htVar.m2.f();
                i4 = 2131752272;
            }
            str = xo6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i14 == 27) {
            str = xo6.a0(null, null, e1 ? 2131749051 : 2131752275, Integer.valueOf(htVar.k2.f()));
        } else if (i14 == 28) {
            if (e1) {
                f3 = htVar.t2.f();
                i3 = 2131749052;
            } else {
                f3 = htVar.l2.f();
                i3 = 2131752276;
            }
            str = xo6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i14 == 22) {
            if (e1) {
                f2 = htVar.q2.f();
                i2 = 2131749050;
            } else {
                f2 = htVar.u2.f();
                i2 = 2131752273;
            }
            str = xo6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i14 == 23) {
            if (e1) {
                f = htVar.n2.f();
                i = 2131749055;
            } else {
                f = htVar.v2.f();
                i = 2131752279;
            }
            str = xo6.a0(null, null, i, Integer.valueOf(f));
        } else if (i14 == 21) {
            int i21 = rh6Var.L2;
            str = xo6.G(i21, "ReactionReachLvlForReaction", Integer.valueOf(i21));
        } else {
            if (i14 == 11) {
                boolean z3 = rh6Var.S1;
                TLRPC.Chat chat = rh6Var.I2;
                if (z3) {
                    boolean V = hh2.V(chat);
                    ArrayList arrayList4 = rh6Var.v2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = rh6Var.v2;
                        a0 = size3 == 1 ? xo6.a0(null, null, 2131748794, j03.p((TLRPC.User) arrayList5.get(0))) : xo6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(rh6Var.v2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = rh6Var.v2;
                        a0 = size4 == 1 ? xo6.a0(null, null, 2131748759, j03.p((TLRPC.User) arrayList6.get(0))) : xo6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(rh6Var.v2.size()));
                    }
                } else {
                    boolean V2 = hh2.V(chat);
                    ArrayList arrayList7 = rh6Var.v2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = rh6Var.v2;
                        a0 = size5 == 1 ? xo6.a0(null, null, 2131748797, j03.p((TLRPC.User) arrayList8.get(0))) : xo6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(rh6Var.v2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = rh6Var.v2;
                        a0 = size6 == 1 ? xo6.a0(null, null, 2131748762, j03.p((TLRPC.User) arrayList9.get(0))) : xo6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(rh6Var.v2.size()));
                    }
                }
                str2 = a0;
                z = true;
                qh6 qh6Var = rh6Var.G2;
                int i22 = qh6Var.b;
                int i23 = qh6Var.c;
                i6 = rh6Var.q2;
                if (i14 != 3) {
                    i6 = pq7.v1(rh6Var.a).L0.size() - 1;
                } else if (i14 == 7) {
                    i6 = hwc.c();
                } else if (i14 == 0) {
                    ArrayList X0 = pq7.v1(rh6Var.a).X0(0);
                    i7 = 1;
                    int size7 = X0.size();
                    int i24 = 0;
                    for (int i25 = 0; i25 < size7; i25++) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) X0.get(i25);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && dialog.pinned) {
                            i24++;
                        }
                    }
                    i6 = i24;
                    if (!hwc.h(rh6Var.a).p() || rh6Var.H2) {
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
                    if ((i14 != 11 || i14 == 34) && !pq7.v1(rh6Var.a).R3() && (!((arrayList = rh6Var.x2) == null || arrayList.isEmpty()) || ((arrayList2 = rh6Var.w2) != null && arrayList2.size() >= rh6Var.v2.size()))) {
                        arrayList3 = rh6Var.x2.isEmpty() ? rh6Var.w2 : rh6Var.x2;
                        df0 df0Var = new df0(context, false);
                        df0Var.a.q = cn.M(3.33f);
                        df0Var.setSize(cn.M(72.0f));
                        df0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        df0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            df0Var.b(i8, rh6Var.a, pq7.v1(rh6Var.a).a2(l));
                        }
                        df0Var.a(false);
                        addView(df0Var, mgf.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        j19.w(textView, i7, 20.0f);
                        int i28 = l8c.d5;
                        j19.y(textView, i28, rh6Var.K0, null, 2131748767);
                        addView(textView, mgf.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        n9c.X(textView2, i28, rh6Var.K0);
                        addView(textView2, mgf.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i14 == 34;
                        ArrayList arrayList10 = rh6Var.w2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= rh6Var.x2.size();
                        if (arrayList3.size() == 1) {
                            str3 = xo6.a0(null, null, z4 ? 2131748806 : z5 ? 2131748776 : 2131748771, uwc.l(pq7.v1(rh6Var.a).a2((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = xo6.a0(null, null, z4 ? 2131748804 : z5 ? 2131748774 : 2131748766, uwc.l(pq7.v1(rh6Var.a).a2((Long) arrayList3.get(0))), uwc.l(pq7.v1(rh6Var.a).a2((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = xo6.a0(null, null, z4 ? 2131748805 : z5 ? 2131748775 : 2131748768, uwc.l(pq7.v1(rh6Var.a).a2((Long) arrayList3.get(0))), uwc.l(pq7.v1(rh6Var.a).a2((Long) arrayList3.get(1))), uwc.l(pq7.v1(rh6Var.a).a2((Long) arrayList3.get(2))));
                        } else {
                            String G = xo6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", uwc.l(pq7.v1(rh6Var.a).a2((Long) arrayList3.get(0))), uwc.l(pq7.v1(rh6Var.a).a2((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int u0 = l8c.u0(l8c.b5, rh6Var.K0);
                            df0Var.b = new c29(l8c.uk, l8c.vk, -1, -1, null);
                            df0Var.c = new z4c(dg9.m(size8, "+"), 12.0f, cn.r1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            df0Var.d = paint;
                            paint.setColor(u0);
                            str3 = G;
                        }
                        textView2.setText(cn.W2(str3));
                        ArrayList arrayList11 = rh6Var.x2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = rh6Var.w2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !rh6Var.S1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = cn.M(8.0f);
                            rh6Var.d2 = true;
                        } else {
                            final byte b2 = 0;
                            q19 q19Var = new q19(rh6Var.K0, context, false);
                            anf.b(q19Var, 0.02f, 1.2f);
                            q19Var.b(xo6.M0(2131748769, null), new View.OnClickListener(this) { // from class: nh6
                                public final /* synthetic */ ph6 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    ph6 ph6Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = ph6Var.e.E2;
                                            if (eVar2 != null) {
                                                wi0 wi0Var = new wi0();
                                                wi0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), wi0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            rh6 rh6Var2 = ph6Var.e;
                                            rh6Var2.q1.presentFragment(yx1.na(rh6Var2.U1));
                                            rh6Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (rh6Var.v0 / cn.p) + 4.0f;
                            addView(q19Var, mgf.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            w8 w8Var = new w8(this, context);
                            w8Var.setGravity(17);
                            n9c.X(w8Var, l8c.t6, rh6Var.K0);
                            w8Var.setText(" " + xo6.M0(2131748770, null) + " ");
                            w8Var.setTextSize(14.0f);
                            addView(w8Var, mgf.t(j38.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            j19.w(textView3, 1, 20.0f);
                            j19.y(textView3, i28, rh6Var.K0, null, 2131748810);
                            addView(textView3, mgf.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            n9c.X(textView4, i28, rh6Var.K0);
                            if (rh6Var.x2.size() <= 1) {
                                textView4.setText(xo6.M0(2131748811, null));
                            } else {
                                textView4.setText(xo6.L0(2131748812));
                            }
                            addView(textView4, mgf.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        rh6Var.s1();
                    }
                    if (i14 == 31 || i14 == 34) {
                        i9 = 6;
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        oh6 oh6Var = new oh6(this, context, i15, i27, i23, f11, rh6Var.K0);
                        rh6Var.r2 = oh6Var;
                        if (i26 != 0) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = rh6Var.V1;
                            if (tL_premium_boostsStatus2 != null) {
                                ak1 ak1Var = rh6Var.W1;
                                oh6Var.h(tL_premium_boostsStatus2, ak1Var != null && ak1Var.l);
                            }
                        } else {
                            oh6Var.setBagePosition(f6);
                            rh6Var.r2.setType(i14);
                            rh6Var.r2.x.setVisibility(8);
                            if (z) {
                                oh6 oh6Var2 = rh6Var.r2;
                                oh6Var2.M.setVisibility(8);
                                xg6 xg6Var = oh6Var2.e;
                                if (xg6Var != null) {
                                    xg6Var.setPadding(cn.M(24.0f), cn.M(3.0f), cn.M(24.0f), cn.M(3.0f));
                                }
                                oh6Var2.N = true;
                            } else if (hwc.h(rh6Var.a).p() || rh6Var.H2) {
                                rh6Var.r2.w.setVisibility(8);
                                oh6 oh6Var3 = rh6Var.r2;
                                i9 = 6;
                                if (i14 == 6) {
                                    oh6Var3.x.setText("2 GB");
                                } else {
                                    oh6Var3.x.setText(Integer.toString(i22));
                                }
                                z2 = false;
                                rh6Var.r2.x.setVisibility(0);
                                i12 = 2;
                                if (i14 != i12 || i14 == 5) {
                                    rh6Var.r2.L = z2;
                                }
                                addView(rh6Var.r2, mgf.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i12 = 2;
                        i9 = 6;
                        z2 = false;
                        if (i14 != i12) {
                        }
                        rh6Var.r2.L = z2;
                        addView(rh6Var.r2, mgf.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i14 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i10 = 17;
                        frameLayout.addView(imageView, mgf.e(-2, -2, 17));
                        int M = cn.M(79.0f);
                        int i29 = l8c.xi;
                        ShapeDrawable I = l8c.I(M, l8c.t0(i29));
                        j9c M2 = n9c.M(i29);
                        frameLayout.setBackground(I);
                        n9c.j(frameLayout, I, M2, null, null);
                        addView(frameLayout, mgf.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i10 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(cn.o());
                    if (i14 == 31) {
                        this.a.setText(xo6.L0(2131753555));
                    } else if (i14 == 32) {
                        this.a.setText(rh6Var.Z0());
                    } else if (i14 == 19) {
                        boolean z6 = eVar instanceof qo5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(xo6.L0(2131753308));
                        } else {
                            textView6.setText(rh6Var.Z0());
                        }
                    } else if (i14 == 30) {
                        this.a.setText(rh6Var.Z0());
                    } else if (i14 == 35) {
                        this.a.setText(xo6.L0(2131743321));
                    } else if (i14 == 18) {
                        int i30 = rh6Var.V1.level;
                        TextView textView7 = this.a;
                        if (i30 == 0) {
                            textView7.setText(xo6.L0(2131753484));
                        } else {
                            textView7.setText(xo6.L0(2131753299));
                        }
                    } else if (i14 == 21) {
                        this.a.setText(xo6.L0(2131745966));
                    } else if (i14 == 20) {
                        this.a.setText(xo6.L0(2131753490));
                    } else if (i14 == 24) {
                        this.a.setText(xo6.L0(2131753486));
                    } else if (i14 == 27) {
                        this.a.setText(xo6.L0(2131753487));
                    } else if (i14 == 28) {
                        this.a.setText(xo6.L0(2131753485));
                    } else if (i14 == 25) {
                        this.a.setText(xo6.L0(2131753489));
                    } else if (i14 == 26) {
                        this.a.setText(xo6.L0(2131753480));
                    } else {
                        if (i14 != 29) {
                            i11 = 22;
                            if (i14 == 22 || i14 == 23) {
                                this.a.setText(xo6.L0(2131753481));
                            } else if (i14 == 11) {
                                boolean z7 = rh6Var.S1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(xo6.L0(2131752333));
                                } else {
                                    textView8.setText(xo6.L0(2131752331));
                                }
                            } else if (i14 == 34) {
                                this.a.setText(xo6.L0(2131752564));
                            } else if (i14 == i9) {
                                this.a.setText(xo6.L0(2131750750));
                            } else if (i14 != 14 || rh6Var.R1 <= 1) {
                                this.a.setText(xo6.L0(2131748614));
                            } else {
                                this.a.setText(xo6.L0(2131751641));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i31 = l8c.A6;
                            n9c.X(textView9, i31, rh6Var.K0);
                            this.a.setGravity(i10);
                            if (i14 != 19 || i14 == 32 || rh6Var.f1()) {
                                mp0 mp0Var = new mp0(context);
                                this.c = mp0Var;
                                mp0Var.a(rh6Var.W1.i, false);
                                if (i14 == 32) {
                                    mp0Var.setVisibility(8);
                                }
                                if (rh6Var.Y1) {
                                    addView(this.a, mgf.t(-2, -2, 1, 0, z ? 8 : i11, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M3 = cn.M(f7);
                                    int i32 = l8c.U6;
                                    n9c.B(frameLayout2, l8c.Z(M3, l8c.u0(i32, rh6Var.K0)), n9c.M(i32), rh6Var.K0);
                                    yg0 yg0Var = new yg0(getContext());
                                    yg0Var.setRoundRadius(cn.M(f7));
                                    TLRPC.Chat N0 = pq7.v1(rh6Var.a).N0(Long.valueOf(-rh6Var.U1));
                                    le0 le0Var = new le0();
                                    le0Var.p(N0);
                                    yg0Var.g(N0, le0Var);
                                    frameLayout2.addView(yg0Var, mgf.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (N0 != null) {
                                        textView10.setText(N0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    n9c.X(textView10, i31, rh6Var.K0);
                                    frameLayout2.addView(textView10, mgf.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, mgf.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(mp0Var, mgf.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, mgf.t(-2, 38, 17, 0, -4, 0, 12));
                                    anf.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: nh6
                                        public final /* synthetic */ ph6 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            ph6 ph6Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = ph6Var.e.E2;
                                                    if (eVar2 != null) {
                                                        wi0 wi0Var = new wi0();
                                                        wi0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), wi0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    rh6 rh6Var2 = ph6Var.e;
                                                    rh6Var2.q1.presentFragment(yx1.na(rh6Var2.U1));
                                                    rh6Var2.dismiss();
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
                                        h8c h8cVar = rh6Var.K0;
                                        boolean z8 = h8cVar instanceof cb3;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            n9c.X(textView13, l8c.s6, h8cVar);
                                        } else {
                                            n9c.X(textView13, i31, h8cVar);
                                        }
                                    } else {
                                        n9c.X(this.b, i31, rh6Var.K0);
                                    }
                                    View view = this.b;
                                    if (i14 != 19) {
                                        addView(view, mgf.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, mgf.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i14 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = cn.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = cn.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = cn.M(12.0f);
                                    }
                                    rh6Var.s1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, mgf.p(-2, -2, 1.0f, 0));
                                this.d.addView(mp0Var, mgf.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, mgf.t(-2, -2, 1, 12, z ? 8 : i11, 12, 9));
                            } else {
                                addView(this.a, mgf.t(-2, -2, 1, 0, z ? 8 : i11, 0, 10));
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
                            rh6Var.s1();
                            return;
                        }
                        this.a.setText(xo6.L0(2131753488));
                    }
                    i11 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i312 = l8c.A6;
                    n9c.X(textView92, i312, rh6Var.K0);
                    this.a.setGravity(i10);
                    if (i14 != 19) {
                    }
                    mp0 mp0Var2 = new mp0(context);
                    this.c = mp0Var2;
                    mp0Var2.a(rh6Var.W1.i, false);
                    if (i14 == 32) {
                    }
                    if (rh6Var.Y1) {
                    }
                }
                i7 = 1;
                if (hwc.h(rh6Var.a).p()) {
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
                if (rh6Var.x2.isEmpty()) {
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
                addView(df0Var2, mgf.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                j19.w(textView14, i7, 20.0f);
                int i282 = l8c.d5;
                j19.y(textView14, i282, rh6Var.K0, null, 2131748767);
                addView(textView14, mgf.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                n9c.X(textView22, i282, rh6Var.K0);
                addView(textView22, mgf.t(-1, -2, 1, 32, 0, 32, 19));
                if (i14 == 34) {
                }
                ArrayList arrayList102 = rh6Var.w2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(cn.W2(str3));
                ArrayList arrayList112 = rh6Var.x2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = rh6Var.w2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = cn.M(8.0f);
                rh6Var.d2 = true;
                rh6Var.s1();
            }
            if (i14 == 34) {
                int size9 = rh6Var.v2.size();
                ArrayList arrayList13 = rh6Var.v2;
                str = size9 == 1 ? xo6.a0(null, null, 2131748802, j03.p((TLRPC.User) arrayList13.get(0))) : xo6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(rh6Var.v2.size()));
            } else if (R3) {
                str = (String) rh6Var.G2.f;
            } else {
                str = (String) ((hwc.h(rh6Var.a).p() || rh6Var.H2) ? rh6Var.G2.e : rh6Var.G2.d);
            }
        }
        z = R3;
        str2 = str;
        qh6 qh6Var2 = rh6Var.G2;
        int i222 = qh6Var2.b;
        int i232 = qh6Var2.c;
        i6 = rh6Var.q2;
        if (i14 != 3) {
        }
        i7 = 1;
        if (hwc.h(rh6Var.a).p()) {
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
        if (rh6Var.x2.isEmpty()) {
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
        addView(df0Var22, mgf.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        j19.w(textView142, i7, 20.0f);
        int i2822 = l8c.d5;
        j19.y(textView142, i2822, rh6Var.K0, null, 2131748767);
        addView(textView142, mgf.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        n9c.X(textView222, i2822, rh6Var.K0);
        addView(textView222, mgf.t(-1, -2, 1, 32, 0, 32, 19));
        if (i14 == 34) {
        }
        ArrayList arrayList1022 = rh6Var.w2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(cn.W2(str3));
        ArrayList arrayList1122 = rh6Var.x2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = rh6Var.w2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = cn.M(8.0f);
        rh6Var.d2 = true;
        rh6Var.s1();
    }
}
