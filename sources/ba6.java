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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ba6 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final vn0 c;
    public LinearLayout d;
    public final /* synthetic */ da6 e;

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
    public ba6(da6 da6Var, Context context) {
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
        e eVar = da6Var.n1;
        this.e = da6Var;
        setOrientation(1);
        int i13 = da6.N2;
        setPadding(am.M(6.0f) + da6Var.s0, 0, am.M(6.0f) + da6Var.s0, 0);
        int i14 = da6Var.Y1;
        ca6 a1 = da6.a1(i14, da6Var.a);
        da6Var.D2 = a1;
        int i15 = a1.a;
        li7 s1 = li7.s1(da6Var.a);
        fs fsVar = s1.n4;
        boolean N3 = s1.N3();
        boolean d1 = da6Var.d1();
        if (i14 == 31) {
            str = jh6.M0(d1 ? 2131753589 : 2131753588, null);
        } else if (i14 == 32) {
            str = da6Var.X0(true);
        } else if (i14 == 19) {
            td2 td2Var = da6Var.X1;
            if (td2Var != null) {
                int i16 = td2Var.getMessageObject().k.from_boosts_applied;
                TLRPC.Chat Z0 = da6Var.Z0();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) jh6.G(i16, "GroupBoostedByUserWithTimes", rjc.k(da6Var.X1.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) jh6.a0(null, null, 2131749227, Z0 == null ? "" : Z0.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof qh5) {
                str = jh6.G(xo0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(da6Var.X0(true));
                if (ve2.N(da6Var.Z0()) && d1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) jh6.M0(2131753316, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i14 == 18) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = da6Var.S1;
            if (tL_premium_boostsStatus.level == 0) {
                int i17 = d1 ? 2131749151 : 2131752319;
                int i18 = tL_premium_boostsStatus.next_level_boosts;
                str = jh6.a0(null, null, i17, jh6.G(i18, "MoreBoosts", Integer.valueOf(i18)));
            } else {
                int i19 = d1 ? 2131749149 : 2131752317;
                int i20 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts;
                str = jh6.a0(null, null, i19, jh6.G(i20, "MoreBoosts", Integer.valueOf(i20)), jh6.G(da6Var.S1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i14 == 20) {
            str = jh6.a0(null, null, d1 ? 2131749148 : 2131752315, Integer.valueOf(da6Var.V0()));
        } else if (i14 == 24) {
            str = jh6.a0(null, null, d1 ? 2131749144 : 2131752312, Integer.valueOf(da6Var.V0()));
        } else if (i14 == 29) {
            str = jh6.a0(null, null, 2131749147, Integer.valueOf(fsVar.n2.f()));
        } else if (i14 == 30) {
            str = jh6.a0(null, null, 2131752309, Integer.valueOf(fsVar.d2.f()));
        } else if (i14 == 35) {
            str = jh6.a0(null, null, 2131752316, Integer.valueOf(fsVar.e2.f()));
        } else if (i14 == 25) {
            if (d1) {
                f5 = fsVar.m2.f();
                i5 = 2131749145;
            } else {
                f5 = fsVar.h2.f();
                i5 = 2131752313;
            }
            str = jh6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i14 == 26) {
            if (d1) {
                f4 = fsVar.m2.f();
                i4 = 2131749140;
            } else {
                f4 = fsVar.h2.f();
                i4 = 2131752307;
            }
            str = jh6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i14 == 27) {
            str = jh6.a0(null, null, d1 ? 2131749142 : 2131752310, Integer.valueOf(fsVar.f2.f()));
        } else if (i14 == 28) {
            if (d1) {
                f3 = fsVar.o2.f();
                i3 = 2131749143;
            } else {
                f3 = fsVar.g2.f();
                i3 = 2131752311;
            }
            str = jh6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i14 == 22) {
            if (d1) {
                f2 = fsVar.l2.f();
                i2 = 2131749141;
            } else {
                f2 = fsVar.p2.f();
                i2 = 2131752308;
            }
            str = jh6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i14 == 23) {
            if (d1) {
                f = fsVar.i2.f();
                i = 2131749146;
            } else {
                f = fsVar.q2.f();
                i = 2131752314;
            }
            str = jh6.a0(null, null, i, Integer.valueOf(f));
        } else if (i14 == 21) {
            int i21 = da6Var.I2;
            str = jh6.G(i21, "ReactionReachLvlForReaction", Integer.valueOf(i21));
        } else {
            if (i14 == 11) {
                boolean z3 = da6Var.P1;
                TLRPC.Chat chat = da6Var.F2;
                if (z3) {
                    boolean V = ve2.V(chat);
                    ArrayList arrayList4 = da6Var.s2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = da6Var.s2;
                        a0 = size3 == 1 ? jh6.a0(null, null, 2131748885, px2.p((TLRPC.User) arrayList5.get(0))) : jh6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(da6Var.s2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = da6Var.s2;
                        a0 = size4 == 1 ? jh6.a0(null, null, 2131748850, px2.p((TLRPC.User) arrayList6.get(0))) : jh6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(da6Var.s2.size()));
                    }
                } else {
                    boolean V2 = ve2.V(chat);
                    ArrayList arrayList7 = da6Var.s2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = da6Var.s2;
                        a0 = size5 == 1 ? jh6.a0(null, null, 2131748888, px2.p((TLRPC.User) arrayList8.get(0))) : jh6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(da6Var.s2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = da6Var.s2;
                        a0 = size6 == 1 ? jh6.a0(null, null, 2131748853, px2.p((TLRPC.User) arrayList9.get(0))) : jh6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(da6Var.s2.size()));
                    }
                }
                str2 = a0;
                z = true;
                ca6 ca6Var = da6Var.D2;
                int i22 = ca6Var.e;
                int i23 = ca6Var.f;
                i6 = da6Var.n2;
                if (i14 != 3) {
                    i6 = li7.s1(da6Var.a).I0.size() - 1;
                } else if (i14 == 7) {
                    i6 = djc.c();
                } else if (i14 == 0) {
                    ArrayList W0 = li7.s1(da6Var.a).W0(0);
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
                    if (!djc.h(da6Var.a).p() || da6Var.E2) {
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
                    if ((i14 != 11 || i14 == 34) && !li7.s1(da6Var.a).N3() && (!((arrayList = da6Var.u2) == null || arrayList.isEmpty()) || ((arrayList2 = da6Var.t2) != null && arrayList2.size() >= da6Var.s2.size()))) {
                        arrayList3 = da6Var.u2.isEmpty() ? da6Var.t2 : da6Var.u2;
                        rd0 rd0Var = new rd0(context, false);
                        rd0Var.a.q = am.M(3.33f);
                        rd0Var.setSize(am.M(72.0f));
                        rd0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        rd0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            rd0Var.b(i8, da6Var.a, li7.s1(da6Var.a).X1(l));
                        }
                        rd0Var.a(false);
                        addView(rd0Var, b1f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        zr8.v(textView, i7, 20.0f);
                        int i28 = jwb.j5;
                        zr8.x(textView, i28, da6Var.H0, null, 2131748858);
                        addView(textView, b1f.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        hxb.X(textView2, i28, da6Var.H0);
                        addView(textView2, b1f.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i14 == 34;
                        ArrayList arrayList10 = da6Var.t2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= da6Var.u2.size();
                        if (arrayList3.size() == 1) {
                            str3 = jh6.a0(null, null, z4 ? 2131748897 : z5 ? 2131748867 : 2131748862, rjc.l(li7.s1(da6Var.a).X1((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = jh6.a0(null, null, z4 ? 2131748895 : z5 ? 2131748865 : 2131748857, rjc.l(li7.s1(da6Var.a).X1((Long) arrayList3.get(0))), rjc.l(li7.s1(da6Var.a).X1((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = jh6.a0(null, null, z4 ? 2131748896 : z5 ? 2131748866 : 2131748859, rjc.l(li7.s1(da6Var.a).X1((Long) arrayList3.get(0))), rjc.l(li7.s1(da6Var.a).X1((Long) arrayList3.get(1))), rjc.l(li7.s1(da6Var.a).X1((Long) arrayList3.get(2))));
                        } else {
                            String G = jh6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", rjc.l(li7.s1(da6Var.a).X1((Long) arrayList3.get(0))), rjc.l(li7.s1(da6Var.a).X1((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int w0 = jwb.w0(jwb.h5, da6Var.H0);
                            rd0Var.b = new rs8(jwb.Ak, jwb.Bk, -1, -1, null);
                            rd0Var.c = new ysb(gp9.k(size8, "+"), 12.0f, am.q1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            rd0Var.d = paint;
                            paint.setColor(w0);
                            str3 = G;
                        }
                        textView2.setText(am.V2(str3));
                        ArrayList arrayList11 = da6Var.u2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = da6Var.t2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !da6Var.P1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = am.M(8.0f);
                            da6Var.a2 = true;
                        } else {
                            final byte b2 = 0;
                            fs8 fs8Var = new fs8(da6Var.H0, context, false);
                            n7f.b(fs8Var, 0.02f, 1.2f);
                            fs8Var.b(jh6.M0(2131748860, null), new View.OnClickListener(this) { // from class: z96
                                public final /* synthetic */ ba6 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    ba6 ba6Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = ba6Var.e.B2;
                                            if (eVar2 != null) {
                                                kh0 kh0Var = new kh0();
                                                kh0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), kh0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            da6 da6Var2 = ba6Var.e;
                                            da6Var2.n1.presentFragment(hw1.ha(da6Var2.R1));
                                            da6Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (da6Var.s0 / am.p) + 4.0f;
                            addView(fs8Var, b1f.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            v8 v8Var = new v8(this, context);
                            v8Var.setGravity(17);
                            hxb.X(v8Var, jwb.z6, da6Var.H0);
                            v8Var.setText(" " + jh6.M0(2131748861, null) + " ");
                            v8Var.setTextSize(14.0f);
                            addView(v8Var, b1f.t(ru7.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            zr8.v(textView3, 1, 20.0f);
                            zr8.x(textView3, i28, da6Var.H0, null, 2131748901);
                            addView(textView3, b1f.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            hxb.X(textView4, i28, da6Var.H0);
                            if (da6Var.u2.size() <= 1) {
                                textView4.setText(jh6.M0(2131748902, null));
                            } else {
                                textView4.setText(jh6.L0(2131748903));
                            }
                            addView(textView4, b1f.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        da6Var.r1();
                    }
                    if (i14 == 31 || i14 == 34) {
                        i9 = 6;
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        aa6 aa6Var = new aa6(this, context, i15, i27, i23, f11, da6Var.H0);
                        da6Var.o2 = aa6Var;
                        if (i26 != 0) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = da6Var.S1;
                            if (tL_premium_boostsStatus2 != null) {
                                fi1 fi1Var = da6Var.T1;
                                aa6Var.h(tL_premium_boostsStatus2, fi1Var != null && fi1Var.l);
                            }
                        } else {
                            aa6Var.setBagePosition(f6);
                            da6Var.o2.setType(i14);
                            da6Var.o2.x.setVisibility(8);
                            if (z) {
                                aa6 aa6Var2 = da6Var.o2;
                                aa6Var2.J.setVisibility(8);
                                j96 j96Var = aa6Var2.e;
                                if (j96Var != null) {
                                    j96Var.setPadding(am.M(24.0f), am.M(3.0f), am.M(24.0f), am.M(3.0f));
                                }
                                aa6Var2.K = true;
                            } else if (djc.h(da6Var.a).p() || da6Var.E2) {
                                da6Var.o2.w.setVisibility(8);
                                aa6 aa6Var3 = da6Var.o2;
                                i9 = 6;
                                if (i14 == 6) {
                                    aa6Var3.x.setText("2 GB");
                                } else {
                                    aa6Var3.x.setText(Integer.toString(i22));
                                }
                                z2 = false;
                                da6Var.o2.x.setVisibility(0);
                                i12 = 2;
                                if (i14 != i12 || i14 == 5) {
                                    da6Var.o2.I = z2;
                                }
                                addView(da6Var.o2, b1f.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i12 = 2;
                        i9 = 6;
                        z2 = false;
                        if (i14 != i12) {
                        }
                        da6Var.o2.I = z2;
                        addView(da6Var.o2, b1f.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i14 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i10 = 17;
                        frameLayout.addView(imageView, b1f.e(-2, -2, 17));
                        int M = am.M(79.0f);
                        int i29 = jwb.Di;
                        ShapeDrawable K = jwb.K(M, jwb.v0(i29));
                        dxb M2 = hxb.M(i29);
                        frameLayout.setBackground(K);
                        hxb.j(frameLayout, K, M2, null, null);
                        addView(frameLayout, b1f.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i10 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(am.o());
                    if (i14 == 31) {
                        this.a.setText(jh6.L0(2131753587));
                    } else if (i14 == 32) {
                        this.a.setText(da6Var.Y0());
                    } else if (i14 == 19) {
                        boolean z6 = eVar instanceof qh5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(jh6.L0(2131753340));
                        } else {
                            textView6.setText(da6Var.Y0());
                        }
                    } else if (i14 == 30) {
                        this.a.setText(da6Var.Y0());
                    } else if (i14 == 35) {
                        this.a.setText(jh6.L0(2131743449));
                    } else if (i14 == 18) {
                        int i30 = da6Var.S1.level;
                        TextView textView7 = this.a;
                        if (i30 == 0) {
                            textView7.setText(jh6.L0(2131753516));
                        } else {
                            textView7.setText(jh6.L0(2131753331));
                        }
                    } else if (i14 == 21) {
                        this.a.setText(jh6.L0(2131746063));
                    } else if (i14 == 20) {
                        this.a.setText(jh6.L0(2131753522));
                    } else if (i14 == 24) {
                        this.a.setText(jh6.L0(2131753518));
                    } else if (i14 == 27) {
                        this.a.setText(jh6.L0(2131753519));
                    } else if (i14 == 28) {
                        this.a.setText(jh6.L0(2131753517));
                    } else if (i14 == 25) {
                        this.a.setText(jh6.L0(2131753521));
                    } else if (i14 == 26) {
                        this.a.setText(jh6.L0(2131753512));
                    } else {
                        if (i14 != 29) {
                            i11 = 22;
                            if (i14 == 22 || i14 == 23) {
                                this.a.setText(jh6.L0(2131753513));
                            } else if (i14 == 11) {
                                boolean z7 = da6Var.P1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(jh6.L0(2131752368));
                                } else {
                                    textView8.setText(jh6.L0(2131752366));
                                }
                            } else if (i14 == 34) {
                                this.a.setText(jh6.L0(2131752596));
                            } else if (i14 == i9) {
                                this.a.setText(jh6.L0(2131750786));
                            } else if (i14 != 14 || da6Var.O1 <= 1) {
                                this.a.setText(jh6.L0(2131748705));
                            } else {
                                this.a.setText(jh6.L0(2131751677));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i31 = jwb.G6;
                            hxb.X(textView9, i31, da6Var.H0);
                            this.a.setGravity(i10);
                            if (i14 != 19 || i14 == 32 || da6Var.e1()) {
                                vn0 vn0Var = new vn0(context);
                                this.c = vn0Var;
                                vn0Var.a(da6Var.T1.i, false);
                                if (i14 == 32) {
                                    vn0Var.setVisibility(8);
                                }
                                if (da6Var.V1) {
                                    addView(this.a, b1f.t(-2, -2, 1, 0, z ? 8 : i11, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M3 = am.M(f7);
                                    int i32 = jwb.a7;
                                    hxb.B(frameLayout2, jwb.b0(M3, jwb.w0(i32, da6Var.H0)), hxb.M(i32), da6Var.H0);
                                    lf0 lf0Var = new lf0(getContext());
                                    lf0Var.setRoundRadius(am.M(f7));
                                    TLRPC.Chat M0 = li7.s1(da6Var.a).M0(Long.valueOf(-da6Var.R1));
                                    zc0 zc0Var = new zc0();
                                    zc0Var.p(M0);
                                    lf0Var.g(M0, zc0Var);
                                    frameLayout2.addView(lf0Var, b1f.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (M0 != null) {
                                        textView10.setText(M0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    hxb.X(textView10, i31, da6Var.H0);
                                    frameLayout2.addView(textView10, b1f.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, b1f.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(vn0Var, b1f.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, b1f.t(-2, 38, 17, 0, -4, 0, 12));
                                    n7f.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: z96
                                        public final /* synthetic */ ba6 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            ba6 ba6Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = ba6Var.e.B2;
                                                    if (eVar2 != null) {
                                                        kh0 kh0Var = new kh0();
                                                        kh0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), kh0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    da6 da6Var2 = ba6Var.e;
                                                    da6Var2.n1.presentFragment(hw1.ha(da6Var2.R1));
                                                    da6Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView11 = new TextView(context);
                                    this.b = textView11;
                                    textView11.setText(am.V2(str2));
                                    this.b.setTextSize(b, f7);
                                    this.b.setGravity(b);
                                    TextView textView12 = this.b;
                                    textView12.setLineSpacing(textView12.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                                    if (i14 != 18) {
                                        ewb ewbVar = da6Var.H0;
                                        boolean z8 = ewbVar instanceof e83;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            hxb.X(textView13, jwb.y6, ewbVar);
                                        } else {
                                            hxb.X(textView13, i31, ewbVar);
                                        }
                                    } else {
                                        hxb.X(this.b, i31, da6Var.H0);
                                    }
                                    View view = this.b;
                                    if (i14 != 19) {
                                        addView(view, b1f.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, b1f.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i14 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = am.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = am.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = am.M(12.0f);
                                    }
                                    da6Var.r1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, b1f.p(-2, -2, 1.0f, 0));
                                this.d.addView(vn0Var, b1f.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, b1f.t(-2, -2, 1, 12, z ? 8 : i11, 12, 9));
                            } else {
                                addView(this.a, b1f.t(-2, -2, 1, 0, z ? 8 : i11, 0, 10));
                            }
                            b = 1;
                            TextView textView112 = new TextView(context);
                            this.b = textView112;
                            textView112.setText(am.V2(str2));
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
                            da6Var.r1();
                            return;
                        }
                        this.a.setText(jh6.L0(2131753520));
                    }
                    i11 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i312 = jwb.G6;
                    hxb.X(textView92, i312, da6Var.H0);
                    this.a.setGravity(i10);
                    if (i14 != 19) {
                    }
                    vn0 vn0Var2 = new vn0(context);
                    this.c = vn0Var2;
                    vn0Var2.a(da6Var.T1.i, false);
                    if (i14 == 32) {
                    }
                    if (da6Var.V1) {
                    }
                }
                i7 = 1;
                if (djc.h(da6Var.a).p()) {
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
                if (da6Var.u2.isEmpty()) {
                }
                rd0 rd0Var2 = new rd0(context, false);
                rd0Var2.a.q = am.M(3.33f);
                rd0Var2.setSize(am.M(72.0f));
                rd0Var2.setStepFactor(0.4f);
                min = Math.min(arrayList3.size(), 3);
                rd0Var2.setCount(min);
                while (i8 < min) {
                }
                rd0Var2.a(false);
                addView(rd0Var2, b1f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                zr8.v(textView14, i7, 20.0f);
                int i282 = jwb.j5;
                zr8.x(textView14, i282, da6Var.H0, null, 2131748858);
                addView(textView14, b1f.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                hxb.X(textView22, i282, da6Var.H0);
                addView(textView22, b1f.t(-1, -2, 1, 32, 0, 32, 19));
                if (i14 == 34) {
                }
                ArrayList arrayList102 = da6Var.t2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(am.V2(str3));
                ArrayList arrayList112 = da6Var.u2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = da6Var.t2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = am.M(8.0f);
                da6Var.a2 = true;
                da6Var.r1();
            }
            if (i14 == 34) {
                int size9 = da6Var.s2.size();
                ArrayList arrayList13 = da6Var.s2;
                str = size9 == 1 ? jh6.a0(null, null, 2131748893, px2.p((TLRPC.User) arrayList13.get(0))) : jh6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(da6Var.s2.size()));
            } else {
                str = N3 ? da6Var.D2.d : (djc.h(da6Var.a).p() || da6Var.E2) ? da6Var.D2.c : da6Var.D2.b;
            }
        }
        z = N3;
        str2 = str;
        ca6 ca6Var2 = da6Var.D2;
        int i222 = ca6Var2.e;
        int i232 = ca6Var2.f;
        i6 = da6Var.n2;
        if (i14 != 3) {
        }
        i7 = 1;
        if (djc.h(da6Var.a).p()) {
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
        if (da6Var.u2.isEmpty()) {
        }
        rd0 rd0Var22 = new rd0(context, false);
        rd0Var22.a.q = am.M(3.33f);
        rd0Var22.setSize(am.M(72.0f));
        rd0Var22.setStepFactor(0.4f);
        min = Math.min(arrayList3.size(), 3);
        rd0Var22.setCount(min);
        while (i8 < min) {
        }
        rd0Var22.a(false);
        addView(rd0Var22, b1f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        zr8.v(textView142, i7, 20.0f);
        int i2822 = jwb.j5;
        zr8.x(textView142, i2822, da6Var.H0, null, 2131748858);
        addView(textView142, b1f.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        hxb.X(textView222, i2822, da6Var.H0);
        addView(textView222, b1f.t(-1, -2, 1, 32, 0, 32, 19));
        if (i14 == 34) {
        }
        ArrayList arrayList1022 = da6Var.t2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(am.V2(str3));
        ArrayList arrayList1122 = da6Var.u2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = da6Var.t2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = am.M(8.0f);
        da6Var.a2 = true;
        da6Var.r1();
    }
}
