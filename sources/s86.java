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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class s86 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final kn0 c;
    public LinearLayout d;
    public final /* synthetic */ u86 e;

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
    public s86(u86 u86Var, Context context) {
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
        e eVar = u86Var.n1;
        this.e = u86Var;
        setOrientation(1);
        int i13 = u86.N2;
        setPadding(pl.M(6.0f) + u86Var.s0, 0, pl.M(6.0f) + u86Var.s0, 0);
        int i14 = u86Var.Y1;
        t86 a1 = u86.a1(i14, u86Var.a);
        u86Var.D2 = a1;
        int i15 = a1.a;
        kh7 s1 = kh7.s1(u86Var.a);
        tr trVar = s1.n4;
        boolean N3 = s1.N3();
        boolean d1 = u86Var.d1();
        if (i14 == 31) {
            str = ag6.M0(d1 ? 2131753587 : 2131753586, null);
        } else if (i14 == 32) {
            str = u86Var.X0(true);
        } else if (i14 == 19) {
            ld2 ld2Var = u86Var.X1;
            if (ld2Var != null) {
                int i16 = ld2Var.getMessageObject().k.from_boosts_applied;
                TLRPC.Chat Z0 = u86Var.Z0();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) ag6.G(i16, "GroupBoostedByUserWithTimes", bjc.k(u86Var.X1.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) ag6.a0(null, null, 2131749243, Z0 == null ? "" : Z0.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof gg5) {
                str = ag6.G(mo0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(u86Var.X0(true));
                if (ne2.N(u86Var.Z0()) && d1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) ag6.M0(2131753314, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i14 == 18) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = u86Var.S1;
            if (tL_premium_boostsStatus.level == 0) {
                int i17 = d1 ? 2131749167 : 2131752317;
                int i18 = tL_premium_boostsStatus.next_level_boosts;
                str = ag6.a0(null, null, i17, ag6.G(i18, "MoreBoosts", Integer.valueOf(i18)));
            } else {
                int i19 = d1 ? 2131749165 : 2131752315;
                int i20 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts;
                str = ag6.a0(null, null, i19, ag6.G(i20, "MoreBoosts", Integer.valueOf(i20)), ag6.G(u86Var.S1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i14 == 20) {
            str = ag6.a0(null, null, d1 ? 2131749164 : 2131752313, Integer.valueOf(u86Var.V0()));
        } else if (i14 == 24) {
            str = ag6.a0(null, null, d1 ? 2131749160 : 2131752310, Integer.valueOf(u86Var.V0()));
        } else if (i14 == 29) {
            str = ag6.a0(null, null, 2131749163, Integer.valueOf(trVar.o2.f()));
        } else if (i14 == 30) {
            str = ag6.a0(null, null, 2131752307, Integer.valueOf(trVar.e2.f()));
        } else if (i14 == 35) {
            str = ag6.a0(null, null, 2131752314, Integer.valueOf(trVar.f2.f()));
        } else if (i14 == 25) {
            if (d1) {
                f5 = trVar.n2.f();
                i5 = 2131749161;
            } else {
                f5 = trVar.i2.f();
                i5 = 2131752311;
            }
            str = ag6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i14 == 26) {
            if (d1) {
                f4 = trVar.n2.f();
                i4 = 2131749156;
            } else {
                f4 = trVar.i2.f();
                i4 = 2131752305;
            }
            str = ag6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i14 == 27) {
            str = ag6.a0(null, null, d1 ? 2131749158 : 2131752308, Integer.valueOf(trVar.g2.f()));
        } else if (i14 == 28) {
            if (d1) {
                f3 = trVar.p2.f();
                i3 = 2131749159;
            } else {
                f3 = trVar.h2.f();
                i3 = 2131752309;
            }
            str = ag6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i14 == 22) {
            if (d1) {
                f2 = trVar.m2.f();
                i2 = 2131749157;
            } else {
                f2 = trVar.q2.f();
                i2 = 2131752306;
            }
            str = ag6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i14 == 23) {
            if (d1) {
                f = trVar.j2.f();
                i = 2131749162;
            } else {
                f = trVar.r2.f();
                i = 2131752312;
            }
            str = ag6.a0(null, null, i, Integer.valueOf(f));
        } else if (i14 == 21) {
            int i21 = u86Var.I2;
            str = ag6.G(i21, "ReactionReachLvlForReaction", Integer.valueOf(i21));
        } else {
            if (i14 == 11) {
                boolean z3 = u86Var.P1;
                TLRPC.Chat chat = u86Var.F2;
                if (z3) {
                    boolean V = ne2.V(chat);
                    ArrayList arrayList4 = u86Var.s2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = u86Var.s2;
                        a0 = size3 == 1 ? ag6.a0(null, null, 2131748901, ix2.p((TLRPC.User) arrayList5.get(0))) : ag6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(u86Var.s2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = u86Var.s2;
                        a0 = size4 == 1 ? ag6.a0(null, null, 2131748866, ix2.p((TLRPC.User) arrayList6.get(0))) : ag6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(u86Var.s2.size()));
                    }
                } else {
                    boolean V2 = ne2.V(chat);
                    ArrayList arrayList7 = u86Var.s2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = u86Var.s2;
                        a0 = size5 == 1 ? ag6.a0(null, null, 2131748904, ix2.p((TLRPC.User) arrayList8.get(0))) : ag6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(u86Var.s2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = u86Var.s2;
                        a0 = size6 == 1 ? ag6.a0(null, null, 2131748869, ix2.p((TLRPC.User) arrayList9.get(0))) : ag6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(u86Var.s2.size()));
                    }
                }
                str2 = a0;
                z = true;
                t86 t86Var = u86Var.D2;
                int i22 = t86Var.e;
                int i23 = t86Var.f;
                i6 = u86Var.n2;
                if (i14 != 3) {
                    i6 = kh7.s1(u86Var.a).I0.size() - 1;
                } else if (i14 == 7) {
                    i6 = nic.c();
                } else if (i14 == 0) {
                    ArrayList W0 = kh7.s1(u86Var.a).W0(0);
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
                    if (!nic.h(u86Var.a).p() || u86Var.E2) {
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
                    if ((i14 != 11 || i14 == 34) && !kh7.s1(u86Var.a).N3() && (!((arrayList = u86Var.u2) == null || arrayList.isEmpty()) || ((arrayList2 = u86Var.t2) != null && arrayList2.size() >= u86Var.s2.size()))) {
                        arrayList3 = u86Var.u2.isEmpty() ? u86Var.t2 : u86Var.u2;
                        hd0 hd0Var = new hd0(context, false);
                        hd0Var.a.q = pl.M(3.33f);
                        hd0Var.setSize(pl.M(72.0f));
                        hd0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        hd0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            hd0Var.b(i8, u86Var.a, kh7.s1(u86Var.a).X1(l));
                        }
                        hd0Var.a(false);
                        addView(hd0Var, j0f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        xq8.v(textView, i7, 20.0f);
                        int i28 = lvb.j5;
                        xq8.x(textView, i28, u86Var.H0, null, 2131748874);
                        addView(textView, j0f.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        jwb.X(textView2, i28, u86Var.H0);
                        addView(textView2, j0f.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i14 == 34;
                        ArrayList arrayList10 = u86Var.t2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= u86Var.u2.size();
                        if (arrayList3.size() == 1) {
                            str3 = ag6.a0(null, null, z4 ? 2131748913 : z5 ? 2131748883 : 2131748878, bjc.l(kh7.s1(u86Var.a).X1((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = ag6.a0(null, null, z4 ? 2131748911 : z5 ? 2131748881 : 2131748873, bjc.l(kh7.s1(u86Var.a).X1((Long) arrayList3.get(0))), bjc.l(kh7.s1(u86Var.a).X1((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = ag6.a0(null, null, z4 ? 2131748912 : z5 ? 2131748882 : 2131748875, bjc.l(kh7.s1(u86Var.a).X1((Long) arrayList3.get(0))), bjc.l(kh7.s1(u86Var.a).X1((Long) arrayList3.get(1))), bjc.l(kh7.s1(u86Var.a).X1((Long) arrayList3.get(2))));
                        } else {
                            String G = ag6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", bjc.l(kh7.s1(u86Var.a).X1((Long) arrayList3.get(0))), bjc.l(kh7.s1(u86Var.a).X1((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int v0 = lvb.v0(lvb.h5, u86Var.H0);
                            hd0Var.b = new pr8(lvb.Ck, lvb.Dk, -1, -1, null);
                            hd0Var.c = new asb(io9.j(size8, "+"), 12.0f, pl.p1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            hd0Var.d = paint;
                            paint.setColor(v0);
                            str3 = G;
                        }
                        textView2.setText(pl.U2(str3));
                        ArrayList arrayList11 = u86Var.u2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = u86Var.t2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !u86Var.P1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = pl.M(8.0f);
                            u86Var.a2 = true;
                        } else {
                            final byte b2 = 0;
                            dr8 dr8Var = new dr8(u86Var.H0, context, false);
                            x6f.b(dr8Var, 0.02f, 1.2f);
                            dr8Var.b(ag6.M0(2131748876, null), new View.OnClickListener(this) { // from class: q86
                                public final /* synthetic */ s86 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    s86 s86Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = s86Var.e.B2;
                                            if (eVar2 != null) {
                                                zg0 zg0Var = new zg0();
                                                zg0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), zg0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            u86 u86Var2 = s86Var.e;
                                            u86Var2.n1.presentFragment(bw1.ga(u86Var2.R1));
                                            u86Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (u86Var.s0 / pl.p) + 4.0f;
                            addView(dr8Var, j0f.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            u8 u8Var = new u8(this, context);
                            u8Var.setGravity(17);
                            jwb.X(u8Var, lvb.z6, u86Var.H0);
                            u8Var.setText(" " + ag6.M0(2131748877, null) + " ");
                            u8Var.setTextSize(14.0f);
                            addView(u8Var, j0f.t(rt7.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            xq8.v(textView3, 1, 20.0f);
                            xq8.x(textView3, i28, u86Var.H0, null, 2131748917);
                            addView(textView3, j0f.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            jwb.X(textView4, i28, u86Var.H0);
                            if (u86Var.u2.size() <= 1) {
                                textView4.setText(ag6.M0(2131748918, null));
                            } else {
                                textView4.setText(ag6.L0(2131748919));
                            }
                            addView(textView4, j0f.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        u86Var.r1();
                    }
                    if (i14 == 31 || i14 == 34) {
                        i9 = 6;
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        r86 r86Var = new r86(this, context, i15, i27, i23, f11, u86Var.H0);
                        u86Var.o2 = r86Var;
                        if (i26 != 0) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = u86Var.S1;
                            if (tL_premium_boostsStatus2 != null) {
                                xh1 xh1Var = u86Var.T1;
                                r86Var.h(tL_premium_boostsStatus2, xh1Var != null && xh1Var.l);
                            }
                        } else {
                            r86Var.setBagePosition(f6);
                            u86Var.o2.setType(i14);
                            u86Var.o2.x.setVisibility(8);
                            if (z) {
                                r86 r86Var2 = u86Var.o2;
                                r86Var2.J.setVisibility(8);
                                z76 z76Var = r86Var2.e;
                                if (z76Var != null) {
                                    z76Var.setPadding(pl.M(24.0f), pl.M(3.0f), pl.M(24.0f), pl.M(3.0f));
                                }
                                r86Var2.K = true;
                            } else if (nic.h(u86Var.a).p() || u86Var.E2) {
                                u86Var.o2.w.setVisibility(8);
                                r86 r86Var3 = u86Var.o2;
                                i9 = 6;
                                if (i14 == 6) {
                                    r86Var3.x.setText("2 GB");
                                } else {
                                    r86Var3.x.setText(Integer.toString(i22));
                                }
                                z2 = false;
                                u86Var.o2.x.setVisibility(0);
                                i12 = 2;
                                if (i14 != i12 || i14 == 5) {
                                    u86Var.o2.I = z2;
                                }
                                addView(u86Var.o2, j0f.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i12 = 2;
                        i9 = 6;
                        z2 = false;
                        if (i14 != i12) {
                        }
                        u86Var.o2.I = z2;
                        addView(u86Var.o2, j0f.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i14 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i10 = 17;
                        frameLayout.addView(imageView, j0f.e(-2, -2, 17));
                        int M = pl.M(79.0f);
                        int i29 = lvb.Fi;
                        ShapeDrawable K = lvb.K(M, lvb.u0(i29));
                        fwb M2 = jwb.M(i29);
                        frameLayout.setBackground(K);
                        jwb.j(frameLayout, K, M2, null, null);
                        addView(frameLayout, j0f.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i10 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(pl.o());
                    if (i14 == 31) {
                        this.a.setText(ag6.L0(2131753585));
                    } else if (i14 == 32) {
                        this.a.setText(u86Var.Y0());
                    } else if (i14 == 19) {
                        boolean z6 = eVar instanceof gg5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(ag6.L0(2131753338));
                        } else {
                            textView6.setText(u86Var.Y0());
                        }
                    } else if (i14 == 30) {
                        this.a.setText(u86Var.Y0());
                    } else if (i14 == 35) {
                        this.a.setText(ag6.L0(2131743471));
                    } else if (i14 == 18) {
                        int i30 = u86Var.S1.level;
                        TextView textView7 = this.a;
                        if (i30 == 0) {
                            textView7.setText(ag6.L0(2131753514));
                        } else {
                            textView7.setText(ag6.L0(2131753329));
                        }
                    } else if (i14 == 21) {
                        this.a.setText(ag6.L0(2131746079));
                    } else if (i14 == 20) {
                        this.a.setText(ag6.L0(2131753520));
                    } else if (i14 == 24) {
                        this.a.setText(ag6.L0(2131753516));
                    } else if (i14 == 27) {
                        this.a.setText(ag6.L0(2131753517));
                    } else if (i14 == 28) {
                        this.a.setText(ag6.L0(2131753515));
                    } else if (i14 == 25) {
                        this.a.setText(ag6.L0(2131753519));
                    } else if (i14 == 26) {
                        this.a.setText(ag6.L0(2131753510));
                    } else {
                        if (i14 != 29) {
                            i11 = 22;
                            if (i14 == 22 || i14 == 23) {
                                this.a.setText(ag6.L0(2131753511));
                            } else if (i14 == 11) {
                                boolean z7 = u86Var.P1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(ag6.L0(2131752366));
                                } else {
                                    textView8.setText(ag6.L0(2131752364));
                                }
                            } else if (i14 == 34) {
                                this.a.setText(ag6.L0(2131752594));
                            } else if (i14 == i9) {
                                this.a.setText(ag6.L0(2131750784));
                            } else if (i14 != 14 || u86Var.O1 <= 1) {
                                this.a.setText(ag6.L0(2131748721));
                            } else {
                                this.a.setText(ag6.L0(2131751675));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i31 = lvb.G6;
                            jwb.X(textView9, i31, u86Var.H0);
                            this.a.setGravity(i10);
                            if (i14 != 19 || i14 == 32 || u86Var.e1()) {
                                kn0 kn0Var = new kn0(context);
                                this.c = kn0Var;
                                kn0Var.a(u86Var.T1.i, false);
                                if (i14 == 32) {
                                    kn0Var.setVisibility(8);
                                }
                                if (u86Var.V1) {
                                    addView(this.a, j0f.t(-2, -2, 1, 0, z ? 8 : i11, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M3 = pl.M(f7);
                                    int i32 = lvb.a7;
                                    jwb.B(frameLayout2, lvb.b0(M3, lvb.v0(i32, u86Var.H0)), jwb.M(i32), u86Var.H0);
                                    bf0 bf0Var = new bf0(getContext());
                                    bf0Var.setRoundRadius(pl.M(f7));
                                    TLRPC.Chat M0 = kh7.s1(u86Var.a).M0(Long.valueOf(-u86Var.R1));
                                    pc0 pc0Var = new pc0();
                                    pc0Var.p(M0);
                                    bf0Var.g(M0, pc0Var);
                                    frameLayout2.addView(bf0Var, j0f.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (M0 != null) {
                                        textView10.setText(M0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    jwb.X(textView10, i31, u86Var.H0);
                                    frameLayout2.addView(textView10, j0f.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, j0f.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(kn0Var, j0f.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, j0f.t(-2, 38, 17, 0, -4, 0, 12));
                                    x6f.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: q86
                                        public final /* synthetic */ s86 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            s86 s86Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = s86Var.e.B2;
                                                    if (eVar2 != null) {
                                                        zg0 zg0Var = new zg0();
                                                        zg0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), zg0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    u86 u86Var2 = s86Var.e;
                                                    u86Var2.n1.presentFragment(bw1.ga(u86Var2.R1));
                                                    u86Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView11 = new TextView(context);
                                    this.b = textView11;
                                    textView11.setText(pl.U2(str2));
                                    this.b.setTextSize(b, f7);
                                    this.b.setGravity(b);
                                    TextView textView12 = this.b;
                                    textView12.setLineSpacing(textView12.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                                    if (i14 != 18) {
                                        hvb hvbVar = u86Var.H0;
                                        boolean z8 = hvbVar instanceof w73;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            jwb.X(textView13, lvb.y6, hvbVar);
                                        } else {
                                            jwb.X(textView13, i31, hvbVar);
                                        }
                                    } else {
                                        jwb.X(this.b, i31, u86Var.H0);
                                    }
                                    View view = this.b;
                                    if (i14 != 19) {
                                        addView(view, j0f.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, j0f.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i14 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = pl.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = pl.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = pl.M(12.0f);
                                    }
                                    u86Var.r1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, j0f.p(-2, -2, 1.0f, 0));
                                this.d.addView(kn0Var, j0f.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, j0f.t(-2, -2, 1, 12, z ? 8 : i11, 12, 9));
                            } else {
                                addView(this.a, j0f.t(-2, -2, 1, 0, z ? 8 : i11, 0, 10));
                            }
                            b = 1;
                            TextView textView112 = new TextView(context);
                            this.b = textView112;
                            textView112.setText(pl.U2(str2));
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
                            u86Var.r1();
                            return;
                        }
                        this.a.setText(ag6.L0(2131753518));
                    }
                    i11 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i312 = lvb.G6;
                    jwb.X(textView92, i312, u86Var.H0);
                    this.a.setGravity(i10);
                    if (i14 != 19) {
                    }
                    kn0 kn0Var2 = new kn0(context);
                    this.c = kn0Var2;
                    kn0Var2.a(u86Var.T1.i, false);
                    if (i14 == 32) {
                    }
                    if (u86Var.V1) {
                    }
                }
                i7 = 1;
                if (nic.h(u86Var.a).p()) {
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
                if (u86Var.u2.isEmpty()) {
                }
                hd0 hd0Var2 = new hd0(context, false);
                hd0Var2.a.q = pl.M(3.33f);
                hd0Var2.setSize(pl.M(72.0f));
                hd0Var2.setStepFactor(0.4f);
                min = Math.min(arrayList3.size(), 3);
                hd0Var2.setCount(min);
                while (i8 < min) {
                }
                hd0Var2.a(false);
                addView(hd0Var2, j0f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                xq8.v(textView14, i7, 20.0f);
                int i282 = lvb.j5;
                xq8.x(textView14, i282, u86Var.H0, null, 2131748874);
                addView(textView14, j0f.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                jwb.X(textView22, i282, u86Var.H0);
                addView(textView22, j0f.t(-1, -2, 1, 32, 0, 32, 19));
                if (i14 == 34) {
                }
                ArrayList arrayList102 = u86Var.t2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(pl.U2(str3));
                ArrayList arrayList112 = u86Var.u2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = u86Var.t2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = pl.M(8.0f);
                u86Var.a2 = true;
                u86Var.r1();
            }
            if (i14 == 34) {
                int size9 = u86Var.s2.size();
                ArrayList arrayList13 = u86Var.s2;
                str = size9 == 1 ? ag6.a0(null, null, 2131748909, ix2.p((TLRPC.User) arrayList13.get(0))) : ag6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(u86Var.s2.size()));
            } else {
                str = N3 ? u86Var.D2.d : (nic.h(u86Var.a).p() || u86Var.E2) ? u86Var.D2.c : u86Var.D2.b;
            }
        }
        z = N3;
        str2 = str;
        t86 t86Var2 = u86Var.D2;
        int i222 = t86Var2.e;
        int i232 = t86Var2.f;
        i6 = u86Var.n2;
        if (i14 != 3) {
        }
        i7 = 1;
        if (nic.h(u86Var.a).p()) {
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
        if (u86Var.u2.isEmpty()) {
        }
        hd0 hd0Var22 = new hd0(context, false);
        hd0Var22.a.q = pl.M(3.33f);
        hd0Var22.setSize(pl.M(72.0f));
        hd0Var22.setStepFactor(0.4f);
        min = Math.min(arrayList3.size(), 3);
        hd0Var22.setCount(min);
        while (i8 < min) {
        }
        hd0Var22.a(false);
        addView(hd0Var22, j0f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        xq8.v(textView142, i7, 20.0f);
        int i2822 = lvb.j5;
        xq8.x(textView142, i2822, u86Var.H0, null, 2131748874);
        addView(textView142, j0f.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        jwb.X(textView222, i2822, u86Var.H0);
        addView(textView222, j0f.t(-1, -2, 1, 32, 0, 32, 19));
        if (i14 == 34) {
        }
        ArrayList arrayList1022 = u86Var.t2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(pl.U2(str3));
        ArrayList arrayList1122 = u86Var.u2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = u86Var.t2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = pl.M(8.0f);
        u86Var.a2 = true;
        u86Var.r1();
    }
}
