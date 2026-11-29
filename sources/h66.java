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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h66 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final mn0 c;
    public LinearLayout d;
    public final /* synthetic */ j66 e;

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
    public h66(j66 j66Var, Context context) {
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
        e eVar = j66Var.r1;
        this.e = j66Var;
        setOrientation(1);
        int i13 = j66.R2;
        setPadding(hm.L(6.0f) + j66Var.u0, 0, hm.L(6.0f) + j66Var.u0, 0);
        int i14 = j66Var.c2;
        i66 g1 = j66.g1(i14, j66Var.a);
        j66Var.H2 = g1;
        int i15 = g1.a;
        ye7 t1 = ye7.t1(j66Var.a);
        gs gsVar = t1.m4;
        boolean N3 = t1.N3();
        boolean j1 = j66Var.j1();
        if (i14 == 31) {
            str = nd6.M0(j1 ? 2131753563 : 2131753562, null);
        } else if (i14 == 32) {
            str = j66Var.d1(true);
        } else if (i14 == 19) {
            bd2 bd2Var = j66Var.b2;
            if (bd2Var != null) {
                int i16 = bd2Var.getMessageObject().k.from_boosts_applied;
                TLRPC.Chat f1 = j66Var.f1();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) nd6.G(i16, "GroupBoostedByUserWithTimes", nec.k(j66Var.b2.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) nd6.a0(null, null, 2131749219, f1 == null ? "" : f1.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof xd5) {
                str = nd6.G(oo0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(j66Var.d1(true));
                if (de2.N(j66Var.f1()) && j1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) nd6.M0(2131753290, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i14 == 18) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = j66Var.W1;
            if (tL_premium_boostsStatus.level == 0) {
                int i17 = j1 ? 2131749143 : 2131752293;
                int i18 = tL_premium_boostsStatus.next_level_boosts;
                str = nd6.a0(null, null, i17, nd6.G(i18, "MoreBoosts", Integer.valueOf(i18)));
            } else {
                int i19 = j1 ? 2131749141 : 2131752291;
                int i20 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts;
                str = nd6.a0(null, null, i19, nd6.G(i20, "MoreBoosts", Integer.valueOf(i20)), nd6.G(j66Var.W1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i14 == 20) {
            str = nd6.a0(null, null, j1 ? 2131749140 : 2131752289, Integer.valueOf(j66Var.b1()));
        } else if (i14 == 24) {
            str = nd6.a0(null, null, j1 ? 2131749136 : 2131752286, Integer.valueOf(j66Var.b1()));
        } else if (i14 == 29) {
            str = nd6.a0(null, null, 2131749139, Integer.valueOf(gsVar.l2.f()));
        } else if (i14 == 30) {
            str = nd6.a0(null, null, 2131752283, Integer.valueOf(gsVar.b2.f()));
        } else if (i14 == 35) {
            str = nd6.a0(null, null, 2131752290, Integer.valueOf(gsVar.c2.f()));
        } else if (i14 == 25) {
            if (j1) {
                f5 = gsVar.k2.f();
                i5 = 2131749137;
            } else {
                f5 = gsVar.f2.f();
                i5 = 2131752287;
            }
            str = nd6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i14 == 26) {
            if (j1) {
                f4 = gsVar.k2.f();
                i4 = 2131749132;
            } else {
                f4 = gsVar.f2.f();
                i4 = 2131752281;
            }
            str = nd6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i14 == 27) {
            str = nd6.a0(null, null, j1 ? 2131749134 : 2131752284, Integer.valueOf(gsVar.d2.f()));
        } else if (i14 == 28) {
            if (j1) {
                f3 = gsVar.m2.f();
                i3 = 2131749135;
            } else {
                f3 = gsVar.e2.f();
                i3 = 2131752285;
            }
            str = nd6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i14 == 22) {
            if (j1) {
                f2 = gsVar.j2.f();
                i2 = 2131749133;
            } else {
                f2 = gsVar.n2.f();
                i2 = 2131752282;
            }
            str = nd6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i14 == 23) {
            if (j1) {
                f = gsVar.g2.f();
                i = 2131749138;
            } else {
                f = gsVar.o2.f();
                i = 2131752288;
            }
            str = nd6.a0(null, null, i, Integer.valueOf(f));
        } else if (i14 == 21) {
            int i21 = j66Var.M2;
            str = nd6.G(i21, "ReactionReachLvlForReaction", Integer.valueOf(i21));
        } else {
            if (i14 == 11) {
                boolean z3 = j66Var.T1;
                TLRPC.Chat chat = j66Var.J2;
                if (z3) {
                    boolean V = de2.V(chat);
                    ArrayList arrayList4 = j66Var.w2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = j66Var.w2;
                        a0 = size3 == 1 ? nd6.a0(null, null, 2131748877, rw2.p((TLRPC.User) arrayList5.get(0))) : nd6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(j66Var.w2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = j66Var.w2;
                        a0 = size4 == 1 ? nd6.a0(null, null, 2131748842, rw2.p((TLRPC.User) arrayList6.get(0))) : nd6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(j66Var.w2.size()));
                    }
                } else {
                    boolean V2 = de2.V(chat);
                    ArrayList arrayList7 = j66Var.w2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = j66Var.w2;
                        a0 = size5 == 1 ? nd6.a0(null, null, 2131748880, rw2.p((TLRPC.User) arrayList8.get(0))) : nd6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(j66Var.w2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = j66Var.w2;
                        a0 = size6 == 1 ? nd6.a0(null, null, 2131748845, rw2.p((TLRPC.User) arrayList9.get(0))) : nd6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(j66Var.w2.size()));
                    }
                }
                str2 = a0;
                z = true;
                i66 i66Var = j66Var.H2;
                int i22 = i66Var.e;
                int i23 = i66Var.f;
                i6 = j66Var.r2;
                if (i14 != 3) {
                    i6 = ye7.t1(j66Var.a).G0.size() - 1;
                } else if (i14 == 7) {
                    i6 = aec.c();
                } else if (i14 == 0) {
                    ArrayList X0 = ye7.t1(j66Var.a).X0(0);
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
                    if (!aec.h(j66Var.a).p() || j66Var.I2) {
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
                    if ((i14 != 11 || i14 == 34) && !ye7.t1(j66Var.a).N3() && (!((arrayList = j66Var.y2) == null || arrayList.isEmpty()) || ((arrayList2 = j66Var.x2) != null && arrayList2.size() >= j66Var.w2.size()))) {
                        arrayList3 = j66Var.y2.isEmpty() ? j66Var.x2 : j66Var.y2;
                        jd0 jd0Var = new jd0(context, false);
                        jd0Var.a.q = hm.L(3.33f);
                        jd0Var.setSize(hm.L(72.0f));
                        jd0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        jd0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            jd0Var.b(i8, j66Var.a, ye7.t1(j66Var.a).Y1(l));
                        }
                        jd0Var.a(false);
                        addView(jd0Var, dve.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        um8.v(textView, i7, 20.0f);
                        int i28 = brb.j5;
                        um8.x(textView, i28, j66Var.J0, null, 2131748850);
                        addView(textView, dve.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        asb.X(textView2, i28, j66Var.J0);
                        addView(textView2, dve.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i14 == 34;
                        ArrayList arrayList10 = j66Var.x2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= j66Var.y2.size();
                        if (arrayList3.size() == 1) {
                            str3 = nd6.a0(null, null, z4 ? 2131748889 : z5 ? 2131748859 : 2131748854, nec.l(ye7.t1(j66Var.a).Y1((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = nd6.a0(null, null, z4 ? 2131748887 : z5 ? 2131748857 : 2131748849, nec.l(ye7.t1(j66Var.a).Y1((Long) arrayList3.get(0))), nec.l(ye7.t1(j66Var.a).Y1((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = nd6.a0(null, null, z4 ? 2131748888 : z5 ? 2131748858 : 2131748851, nec.l(ye7.t1(j66Var.a).Y1((Long) arrayList3.get(0))), nec.l(ye7.t1(j66Var.a).Y1((Long) arrayList3.get(1))), nec.l(ye7.t1(j66Var.a).Y1((Long) arrayList3.get(2))));
                        } else {
                            String G = nd6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", nec.l(ye7.t1(j66Var.a).Y1((Long) arrayList3.get(0))), nec.l(ye7.t1(j66Var.a).Y1((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int v0 = brb.v0(brb.h5, j66Var.J0);
                            jd0Var.b = new mn8(brb.Ck, brb.Dk, -1, -1, null);
                            jd0Var.c = new qnb(mk9.k(size8, "+"), 12.0f, hm.n1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            jd0Var.d = paint;
                            paint.setColor(v0);
                            str3 = G;
                        }
                        textView2.setText(hm.S2(str3));
                        ArrayList arrayList11 = j66Var.y2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = j66Var.x2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !j66Var.T1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = hm.L(8.0f);
                            j66Var.e2 = true;
                        } else {
                            final byte b2 = 0;
                            an8 an8Var = new an8(j66Var.J0, context, false);
                            s1f.b(an8Var, 0.02f, 1.2f);
                            an8Var.b(nd6.M0(2131748852, null), new View.OnClickListener(this) { // from class: f66
                                public final /* synthetic */ h66 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    h66 h66Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = h66Var.e.F2;
                                            if (eVar2 != null) {
                                                ch0 ch0Var = new ch0();
                                                ch0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), ch0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            j66 j66Var2 = h66Var.e;
                                            j66Var2.r1.presentFragment(zv1.ha(j66Var2.V1));
                                            j66Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (j66Var.u0 / hm.p) + 4.0f;
                            addView(an8Var, dve.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            t8 t8Var = new t8(this, context);
                            t8Var.setGravity(17);
                            asb.X(t8Var, brb.z6, j66Var.J0);
                            t8Var.setText(" " + nd6.M0(2131748853, null) + " ");
                            t8Var.setTextSize(14.0f);
                            addView(t8Var, dve.t(op7.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            um8.v(textView3, 1, 20.0f);
                            um8.x(textView3, i28, j66Var.J0, null, 2131748893);
                            addView(textView3, dve.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            asb.X(textView4, i28, j66Var.J0);
                            if (j66Var.y2.size() <= 1) {
                                textView4.setText(nd6.M0(2131748894, null));
                            } else {
                                textView4.setText(nd6.L0(2131748895));
                            }
                            addView(textView4, dve.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        j66Var.x1();
                    }
                    if (i14 == 31 || i14 == 34) {
                        i9 = 6;
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        g66 g66Var = new g66(this, context, i15, i27, i23, f11, j66Var.J0);
                        j66Var.s2 = g66Var;
                        if (i26 != 0) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = j66Var.W1;
                            if (tL_premium_boostsStatus2 != null) {
                                wh1 wh1Var = j66Var.X1;
                                g66Var.h(tL_premium_boostsStatus2, wh1Var != null && wh1Var.l);
                            }
                        } else {
                            g66Var.setBagePosition(f6);
                            j66Var.s2.setType(i14);
                            j66Var.s2.x.setVisibility(8);
                            if (z) {
                                g66 g66Var2 = j66Var.s2;
                                g66Var2.J.setVisibility(8);
                                p56 p56Var = g66Var2.e;
                                if (p56Var != null) {
                                    p56Var.setPadding(hm.L(24.0f), hm.L(3.0f), hm.L(24.0f), hm.L(3.0f));
                                }
                                g66Var2.K = true;
                            } else if (aec.h(j66Var.a).p() || j66Var.I2) {
                                j66Var.s2.w.setVisibility(8);
                                g66 g66Var3 = j66Var.s2;
                                i9 = 6;
                                if (i14 == 6) {
                                    g66Var3.x.setText("2 GB");
                                } else {
                                    g66Var3.x.setText(Integer.toString(i22));
                                }
                                z2 = false;
                                j66Var.s2.x.setVisibility(0);
                                i12 = 2;
                                if (i14 != i12 || i14 == 5) {
                                    j66Var.s2.I = z2;
                                }
                                addView(j66Var.s2, dve.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i12 = 2;
                        i9 = 6;
                        z2 = false;
                        if (i14 != i12) {
                        }
                        j66Var.s2.I = z2;
                        addView(j66Var.s2, dve.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i14 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i10 = 17;
                        frameLayout.addView(imageView, dve.e(-2, -2, 17));
                        int L = hm.L(79.0f);
                        int i29 = brb.Fi;
                        ShapeDrawable K = brb.K(L, brb.u0(i29));
                        wrb M = asb.M(i29);
                        frameLayout.setBackground(K);
                        asb.j(frameLayout, K, M, null, null);
                        addView(frameLayout, dve.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i10 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(hm.o());
                    if (i14 == 31) {
                        this.a.setText(nd6.L0(2131753561));
                    } else if (i14 == 32) {
                        this.a.setText(j66Var.e1());
                    } else if (i14 == 19) {
                        boolean z6 = eVar instanceof xd5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(nd6.L0(2131753314));
                        } else {
                            textView6.setText(j66Var.e1());
                        }
                    } else if (i14 == 30) {
                        this.a.setText(j66Var.e1());
                    } else if (i14 == 35) {
                        this.a.setText(nd6.L0(2131743498));
                    } else if (i14 == 18) {
                        int i30 = j66Var.W1.level;
                        TextView textView7 = this.a;
                        if (i30 == 0) {
                            textView7.setText(nd6.L0(2131753490));
                        } else {
                            textView7.setText(nd6.L0(2131753305));
                        }
                    } else if (i14 == 21) {
                        this.a.setText(nd6.L0(2131746100));
                    } else if (i14 == 20) {
                        this.a.setText(nd6.L0(2131753496));
                    } else if (i14 == 24) {
                        this.a.setText(nd6.L0(2131753492));
                    } else if (i14 == 27) {
                        this.a.setText(nd6.L0(2131753493));
                    } else if (i14 == 28) {
                        this.a.setText(nd6.L0(2131753491));
                    } else if (i14 == 25) {
                        this.a.setText(nd6.L0(2131753495));
                    } else if (i14 == 26) {
                        this.a.setText(nd6.L0(2131753486));
                    } else {
                        if (i14 != 29) {
                            i11 = 22;
                            if (i14 == 22 || i14 == 23) {
                                this.a.setText(nd6.L0(2131753487));
                            } else if (i14 == 11) {
                                boolean z7 = j66Var.T1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(nd6.L0(2131752342));
                                } else {
                                    textView8.setText(nd6.L0(2131752340));
                                }
                            } else if (i14 == 34) {
                                this.a.setText(nd6.L0(2131752570));
                            } else if (i14 == i9) {
                                this.a.setText(nd6.L0(2131750760));
                            } else if (i14 != 14 || j66Var.S1 <= 1) {
                                this.a.setText(nd6.L0(2131748700));
                            } else {
                                this.a.setText(nd6.L0(2131751651));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i31 = brb.G6;
                            asb.X(textView9, i31, j66Var.J0);
                            this.a.setGravity(i10);
                            if (i14 != 19 || i14 == 32 || j66Var.k1()) {
                                mn0 mn0Var = new mn0(context);
                                this.c = mn0Var;
                                mn0Var.a(j66Var.X1.i, false);
                                if (i14 == 32) {
                                    mn0Var.setVisibility(8);
                                }
                                if (j66Var.Z1) {
                                    addView(this.a, dve.t(-2, -2, 1, 0, z ? 8 : i11, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int L2 = hm.L(f7);
                                    int i32 = brb.a7;
                                    asb.B(frameLayout2, brb.b0(L2, brb.v0(i32, j66Var.J0)), asb.M(i32), j66Var.J0);
                                    df0 df0Var = new df0(getContext());
                                    df0Var.setRoundRadius(hm.L(f7));
                                    TLRPC.Chat N0 = ye7.t1(j66Var.a).N0(Long.valueOf(-j66Var.V1));
                                    rc0 rc0Var = new rc0();
                                    rc0Var.p(N0);
                                    df0Var.g(N0, rc0Var);
                                    frameLayout2.addView(df0Var, dve.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (N0 != null) {
                                        textView10.setText(N0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    asb.X(textView10, i31, j66Var.J0);
                                    frameLayout2.addView(textView10, dve.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, dve.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(mn0Var, dve.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, dve.t(-2, 38, 17, 0, -4, 0, 12));
                                    s1f.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: f66
                                        public final /* synthetic */ h66 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            h66 h66Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = h66Var.e.F2;
                                                    if (eVar2 != null) {
                                                        ch0 ch0Var = new ch0();
                                                        ch0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), ch0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    j66 j66Var2 = h66Var.e;
                                                    j66Var2.r1.presentFragment(zv1.ha(j66Var2.V1));
                                                    j66Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView11 = new TextView(context);
                                    this.b = textView11;
                                    textView11.setText(hm.S2(str2));
                                    this.b.setTextSize(b, f7);
                                    this.b.setGravity(b);
                                    TextView textView12 = this.b;
                                    textView12.setLineSpacing(textView12.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                                    if (i14 != 18) {
                                        wqb wqbVar = j66Var.J0;
                                        boolean z8 = wqbVar instanceof f73;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            asb.X(textView13, brb.y6, wqbVar);
                                        } else {
                                            asb.X(textView13, i31, wqbVar);
                                        }
                                    } else {
                                        asb.X(this.b, i31, j66Var.J0);
                                    }
                                    View view = this.b;
                                    if (i14 != 19) {
                                        addView(view, dve.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, dve.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i14 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = hm.L(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = hm.L(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = hm.L(12.0f);
                                    }
                                    j66Var.x1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, dve.p(-2, -2, 1.0f, 0));
                                this.d.addView(mn0Var, dve.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, dve.t(-2, -2, 1, 12, z ? 8 : i11, 12, 9));
                            } else {
                                addView(this.a, dve.t(-2, -2, 1, 0, z ? 8 : i11, 0, 10));
                            }
                            b = 1;
                            TextView textView112 = new TextView(context);
                            this.b = textView112;
                            textView112.setText(hm.S2(str2));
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
                            j66Var.x1();
                            return;
                        }
                        this.a.setText(nd6.L0(2131753494));
                    }
                    i11 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i312 = brb.G6;
                    asb.X(textView92, i312, j66Var.J0);
                    this.a.setGravity(i10);
                    if (i14 != 19) {
                    }
                    mn0 mn0Var2 = new mn0(context);
                    this.c = mn0Var2;
                    mn0Var2.a(j66Var.X1.i, false);
                    if (i14 == 32) {
                    }
                    if (j66Var.Z1) {
                    }
                }
                i7 = 1;
                if (aec.h(j66Var.a).p()) {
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
                if (j66Var.y2.isEmpty()) {
                }
                jd0 jd0Var2 = new jd0(context, false);
                jd0Var2.a.q = hm.L(3.33f);
                jd0Var2.setSize(hm.L(72.0f));
                jd0Var2.setStepFactor(0.4f);
                min = Math.min(arrayList3.size(), 3);
                jd0Var2.setCount(min);
                while (i8 < min) {
                }
                jd0Var2.a(false);
                addView(jd0Var2, dve.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                um8.v(textView14, i7, 20.0f);
                int i282 = brb.j5;
                um8.x(textView14, i282, j66Var.J0, null, 2131748850);
                addView(textView14, dve.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                asb.X(textView22, i282, j66Var.J0);
                addView(textView22, dve.t(-1, -2, 1, 32, 0, 32, 19));
                if (i14 == 34) {
                }
                ArrayList arrayList102 = j66Var.x2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(hm.S2(str3));
                ArrayList arrayList112 = j66Var.y2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = j66Var.x2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = hm.L(8.0f);
                j66Var.e2 = true;
                j66Var.x1();
            }
            if (i14 == 34) {
                int size9 = j66Var.w2.size();
                ArrayList arrayList13 = j66Var.w2;
                str = size9 == 1 ? nd6.a0(null, null, 2131748885, rw2.p((TLRPC.User) arrayList13.get(0))) : nd6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(j66Var.w2.size()));
            } else {
                str = N3 ? j66Var.H2.d : (aec.h(j66Var.a).p() || j66Var.I2) ? j66Var.H2.c : j66Var.H2.b;
            }
        }
        z = N3;
        str2 = str;
        i66 i66Var2 = j66Var.H2;
        int i222 = i66Var2.e;
        int i232 = i66Var2.f;
        i6 = j66Var.r2;
        if (i14 != 3) {
        }
        i7 = 1;
        if (aec.h(j66Var.a).p()) {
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
        if (j66Var.y2.isEmpty()) {
        }
        jd0 jd0Var22 = new jd0(context, false);
        jd0Var22.a.q = hm.L(3.33f);
        jd0Var22.setSize(hm.L(72.0f));
        jd0Var22.setStepFactor(0.4f);
        min = Math.min(arrayList3.size(), 3);
        jd0Var22.setCount(min);
        while (i8 < min) {
        }
        jd0Var22.a(false);
        addView(jd0Var22, dve.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        um8.v(textView142, i7, 20.0f);
        int i2822 = brb.j5;
        um8.x(textView142, i2822, j66Var.J0, null, 2131748850);
        addView(textView142, dve.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        asb.X(textView222, i2822, j66Var.J0);
        addView(textView222, dve.t(-1, -2, 1, 32, 0, 32, 19));
        if (i14 == 34) {
        }
        ArrayList arrayList1022 = j66Var.x2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(hm.S2(str3));
        ArrayList arrayList1122 = j66Var.y2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = j66Var.x2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = hm.L(8.0f);
        j66Var.e2 = true;
        j66Var.x1();
    }
}
