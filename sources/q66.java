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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q66 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final mm0 c;
    public LinearLayout d;
    public final /* synthetic */ s66 e;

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
    public q66(s66 s66Var, Context context) {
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
        e eVar = s66Var.r1;
        this.e = s66Var;
        setOrientation(1);
        int i13 = s66.R2;
        setPadding(hl.M(6.0f) + s66Var.u0, 0, hl.M(6.0f) + s66Var.u0, 0);
        int i14 = s66Var.c2;
        r66 g1 = s66.g1(i14, s66Var.a);
        s66Var.H2 = g1;
        int i15 = g1.a;
        ef7 s1 = ef7.s1(s66Var.a);
        gr grVar = s1.l4;
        boolean M3 = s1.M3();
        boolean j1 = s66Var.j1();
        if (i14 == 31) {
            str = xd6.M0(j1 ? 2131753587 : 2131753586, null);
        } else if (i14 == 32) {
            str = s66Var.d1(true);
        } else if (i14 == 19) {
            fc2 fc2Var = s66Var.b2;
            if (fc2Var != null) {
                int i16 = fc2Var.getMessageObject().k.from_boosts_applied;
                TLRPC.Chat f1 = s66Var.f1();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) xd6.G(i16, "GroupBoostedByUserWithTimes", jfc.k(s66Var.b2.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) xd6.a0(null, null, 2131749243, f1 == null ? "" : f1.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof fe5) {
                str = xd6.G(on0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(s66Var.d1(true));
                if (gd2.N(s66Var.f1()) && j1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) xd6.M0(2131753314, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i14 == 18) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = s66Var.W1;
            if (tL_premium_boostsStatus.level == 0) {
                int i17 = j1 ? 2131749167 : 2131752317;
                int i18 = tL_premium_boostsStatus.next_level_boosts;
                str = xd6.a0(null, null, i17, xd6.G(i18, "MoreBoosts", Integer.valueOf(i18)));
            } else {
                int i19 = j1 ? 2131749165 : 2131752315;
                int i20 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts;
                str = xd6.a0(null, null, i19, xd6.G(i20, "MoreBoosts", Integer.valueOf(i20)), xd6.G(s66Var.W1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i14 == 20) {
            str = xd6.a0(null, null, j1 ? 2131749164 : 2131752313, Integer.valueOf(s66Var.b1()));
        } else if (i14 == 24) {
            str = xd6.a0(null, null, j1 ? 2131749160 : 2131752310, Integer.valueOf(s66Var.b1()));
        } else if (i14 == 29) {
            str = xd6.a0(null, null, 2131749163, Integer.valueOf(grVar.m2.f()));
        } else if (i14 == 30) {
            str = xd6.a0(null, null, 2131752307, Integer.valueOf(grVar.c2.f()));
        } else if (i14 == 35) {
            str = xd6.a0(null, null, 2131752314, Integer.valueOf(grVar.d2.f()));
        } else if (i14 == 25) {
            if (j1) {
                f5 = grVar.l2.f();
                i5 = 2131749161;
            } else {
                f5 = grVar.g2.f();
                i5 = 2131752311;
            }
            str = xd6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i14 == 26) {
            if (j1) {
                f4 = grVar.l2.f();
                i4 = 2131749156;
            } else {
                f4 = grVar.g2.f();
                i4 = 2131752305;
            }
            str = xd6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i14 == 27) {
            str = xd6.a0(null, null, j1 ? 2131749158 : 2131752308, Integer.valueOf(grVar.e2.f()));
        } else if (i14 == 28) {
            if (j1) {
                f3 = grVar.n2.f();
                i3 = 2131749159;
            } else {
                f3 = grVar.f2.f();
                i3 = 2131752309;
            }
            str = xd6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i14 == 22) {
            if (j1) {
                f2 = grVar.k2.f();
                i2 = 2131749157;
            } else {
                f2 = grVar.o2.f();
                i2 = 2131752306;
            }
            str = xd6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i14 == 23) {
            if (j1) {
                f = grVar.h2.f();
                i = 2131749162;
            } else {
                f = grVar.p2.f();
                i = 2131752312;
            }
            str = xd6.a0(null, null, i, Integer.valueOf(f));
        } else if (i14 == 21) {
            int i21 = s66Var.M2;
            str = xd6.G(i21, "ReactionReachLvlForReaction", Integer.valueOf(i21));
        } else {
            if (i14 == 11) {
                boolean z3 = s66Var.T1;
                TLRPC.Chat chat = s66Var.J2;
                if (z3) {
                    boolean V = gd2.V(chat);
                    ArrayList arrayList4 = s66Var.w2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = s66Var.w2;
                        a0 = size3 == 1 ? xd6.a0(null, null, 2131748901, wv2.p((TLRPC.User) arrayList5.get(0))) : xd6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(s66Var.w2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = s66Var.w2;
                        a0 = size4 == 1 ? xd6.a0(null, null, 2131748866, wv2.p((TLRPC.User) arrayList6.get(0))) : xd6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(s66Var.w2.size()));
                    }
                } else {
                    boolean V2 = gd2.V(chat);
                    ArrayList arrayList7 = s66Var.w2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = s66Var.w2;
                        a0 = size5 == 1 ? xd6.a0(null, null, 2131748904, wv2.p((TLRPC.User) arrayList8.get(0))) : xd6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(s66Var.w2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = s66Var.w2;
                        a0 = size6 == 1 ? xd6.a0(null, null, 2131748869, wv2.p((TLRPC.User) arrayList9.get(0))) : xd6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(s66Var.w2.size()));
                    }
                }
                str2 = a0;
                z = true;
                r66 r66Var = s66Var.H2;
                int i22 = r66Var.e;
                int i23 = r66Var.f;
                i6 = s66Var.r2;
                if (i14 != 3) {
                    i6 = ef7.s1(s66Var.a).G0.size() - 1;
                } else if (i14 == 7) {
                    i6 = wec.c();
                } else if (i14 == 0) {
                    ArrayList W0 = ef7.s1(s66Var.a).W0(0);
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
                    if (!wec.h(s66Var.a).p() || s66Var.I2) {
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
                    if ((i14 != 11 || i14 == 34) && !ef7.s1(s66Var.a).M3() && (!((arrayList = s66Var.y2) == null || arrayList.isEmpty()) || ((arrayList2 = s66Var.x2) != null && arrayList2.size() >= s66Var.w2.size()))) {
                        arrayList3 = s66Var.y2.isEmpty() ? s66Var.x2 : s66Var.y2;
                        jc0 jc0Var = new jc0(context, false);
                        jc0Var.a.q = hl.M(3.33f);
                        jc0Var.setSize(hl.M(72.0f));
                        jc0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        jc0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            jc0Var.b(i8, s66Var.a, ef7.s1(s66Var.a).X1(l));
                        }
                        jc0Var.a(false);
                        addView(jc0Var, rwe.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        tn8.v(textView, i7, 20.0f);
                        int i28 = xrb.j5;
                        tn8.x(textView, i28, s66Var.J0, null, 2131748874);
                        addView(textView, rwe.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        vsb.X(textView2, i28, s66Var.J0);
                        addView(textView2, rwe.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i14 == 34;
                        ArrayList arrayList10 = s66Var.x2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= s66Var.y2.size();
                        if (arrayList3.size() == 1) {
                            str3 = xd6.a0(null, null, z4 ? 2131748913 : z5 ? 2131748883 : 2131748878, jfc.l(ef7.s1(s66Var.a).X1((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = xd6.a0(null, null, z4 ? 2131748911 : z5 ? 2131748881 : 2131748873, jfc.l(ef7.s1(s66Var.a).X1((Long) arrayList3.get(0))), jfc.l(ef7.s1(s66Var.a).X1((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = xd6.a0(null, null, z4 ? 2131748912 : z5 ? 2131748882 : 2131748875, jfc.l(ef7.s1(s66Var.a).X1((Long) arrayList3.get(0))), jfc.l(ef7.s1(s66Var.a).X1((Long) arrayList3.get(1))), jfc.l(ef7.s1(s66Var.a).X1((Long) arrayList3.get(2))));
                        } else {
                            String G = xd6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", jfc.l(ef7.s1(s66Var.a).X1((Long) arrayList3.get(0))), jfc.l(ef7.s1(s66Var.a).X1((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int v0 = xrb.v0(xrb.h5, s66Var.J0);
                            jc0Var.b = new lo8(xrb.Ck, xrb.Dk, -1, -1, null);
                            jc0Var.c = new mob(jl9.j(size8, "+"), 12.0f, hl.o1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            jc0Var.d = paint;
                            paint.setColor(v0);
                            str3 = G;
                        }
                        textView2.setText(hl.T2(str3));
                        ArrayList arrayList11 = s66Var.y2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = s66Var.x2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !s66Var.T1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = hl.M(8.0f);
                            s66Var.e2 = true;
                        } else {
                            final byte b2 = 0;
                            zn8 zn8Var = new zn8(s66Var.J0, context, false);
                            c3f.b(zn8Var, 0.02f, 1.2f);
                            zn8Var.b(xd6.M0(2131748876, null), new View.OnClickListener(this) { // from class: o66
                                public final /* synthetic */ q66 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    q66 q66Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = q66Var.e.F2;
                                            if (eVar2 != null) {
                                                bg0 bg0Var = new bg0();
                                                bg0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), bg0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            s66 s66Var2 = q66Var.e;
                                            s66Var2.r1.presentFragment(cv1.fa(s66Var2.V1));
                                            s66Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (s66Var.u0 / hl.p) + 4.0f;
                            addView(zn8Var, rwe.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            t8 t8Var = new t8(this, context);
                            t8Var.setGravity(17);
                            vsb.X(t8Var, xrb.z6, s66Var.J0);
                            t8Var.setText(" " + xd6.M0(2131748877, null) + " ");
                            t8Var.setTextSize(14.0f);
                            addView(t8Var, rwe.t(lq7.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            tn8.v(textView3, 1, 20.0f);
                            tn8.x(textView3, i28, s66Var.J0, null, 2131748917);
                            addView(textView3, rwe.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            vsb.X(textView4, i28, s66Var.J0);
                            if (s66Var.y2.size() <= 1) {
                                textView4.setText(xd6.M0(2131748918, null));
                            } else {
                                textView4.setText(xd6.L0(2131748919));
                            }
                            addView(textView4, rwe.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        s66Var.x1();
                    }
                    if (i14 == 31 || i14 == 34) {
                        i9 = 6;
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        p66 p66Var = new p66(this, context, i15, i27, i23, f11, s66Var.J0);
                        s66Var.s2 = p66Var;
                        if (i26 != 0) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = s66Var.W1;
                            if (tL_premium_boostsStatus2 != null) {
                                yg1 yg1Var = s66Var.X1;
                                p66Var.h(tL_premium_boostsStatus2, yg1Var != null && yg1Var.l);
                            }
                        } else {
                            p66Var.setBagePosition(f6);
                            s66Var.s2.setType(i14);
                            s66Var.s2.x.setVisibility(8);
                            if (z) {
                                p66 p66Var2 = s66Var.s2;
                                p66Var2.J.setVisibility(8);
                                x56 x56Var = p66Var2.e;
                                if (x56Var != null) {
                                    x56Var.setPadding(hl.M(24.0f), hl.M(3.0f), hl.M(24.0f), hl.M(3.0f));
                                }
                                p66Var2.K = true;
                            } else if (wec.h(s66Var.a).p() || s66Var.I2) {
                                s66Var.s2.w.setVisibility(8);
                                p66 p66Var3 = s66Var.s2;
                                i9 = 6;
                                if (i14 == 6) {
                                    p66Var3.x.setText("2 GB");
                                } else {
                                    p66Var3.x.setText(Integer.toString(i22));
                                }
                                z2 = false;
                                s66Var.s2.x.setVisibility(0);
                                i12 = 2;
                                if (i14 != i12 || i14 == 5) {
                                    s66Var.s2.I = z2;
                                }
                                addView(s66Var.s2, rwe.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i12 = 2;
                        i9 = 6;
                        z2 = false;
                        if (i14 != i12) {
                        }
                        s66Var.s2.I = z2;
                        addView(s66Var.s2, rwe.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i14 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i10 = 17;
                        frameLayout.addView(imageView, rwe.e(-2, -2, 17));
                        int M = hl.M(79.0f);
                        int i29 = xrb.Fi;
                        ShapeDrawable K = xrb.K(M, xrb.u0(i29));
                        rsb M2 = vsb.M(i29);
                        frameLayout.setBackground(K);
                        vsb.j(frameLayout, K, M2, null, null);
                        addView(frameLayout, rwe.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i10 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(hl.o());
                    if (i14 == 31) {
                        this.a.setText(xd6.L0(2131753585));
                    } else if (i14 == 32) {
                        this.a.setText(s66Var.e1());
                    } else if (i14 == 19) {
                        boolean z6 = eVar instanceof fe5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(xd6.L0(2131753338));
                        } else {
                            textView6.setText(s66Var.e1());
                        }
                    } else if (i14 == 30) {
                        this.a.setText(s66Var.e1());
                    } else if (i14 == 35) {
                        this.a.setText(xd6.L0(2131743522));
                    } else if (i14 == 18) {
                        int i30 = s66Var.W1.level;
                        TextView textView7 = this.a;
                        if (i30 == 0) {
                            textView7.setText(xd6.L0(2131753514));
                        } else {
                            textView7.setText(xd6.L0(2131753329));
                        }
                    } else if (i14 == 21) {
                        this.a.setText(xd6.L0(2131746124));
                    } else if (i14 == 20) {
                        this.a.setText(xd6.L0(2131753520));
                    } else if (i14 == 24) {
                        this.a.setText(xd6.L0(2131753516));
                    } else if (i14 == 27) {
                        this.a.setText(xd6.L0(2131753517));
                    } else if (i14 == 28) {
                        this.a.setText(xd6.L0(2131753515));
                    } else if (i14 == 25) {
                        this.a.setText(xd6.L0(2131753519));
                    } else if (i14 == 26) {
                        this.a.setText(xd6.L0(2131753510));
                    } else {
                        if (i14 != 29) {
                            i11 = 22;
                            if (i14 == 22 || i14 == 23) {
                                this.a.setText(xd6.L0(2131753511));
                            } else if (i14 == 11) {
                                boolean z7 = s66Var.T1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(xd6.L0(2131752366));
                                } else {
                                    textView8.setText(xd6.L0(2131752364));
                                }
                            } else if (i14 == 34) {
                                this.a.setText(xd6.L0(2131752594));
                            } else if (i14 == i9) {
                                this.a.setText(xd6.L0(2131750784));
                            } else if (i14 != 14 || s66Var.S1 <= 1) {
                                this.a.setText(xd6.L0(2131748724));
                            } else {
                                this.a.setText(xd6.L0(2131751675));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i31 = xrb.G6;
                            vsb.X(textView9, i31, s66Var.J0);
                            this.a.setGravity(i10);
                            if (i14 != 19 || i14 == 32 || s66Var.k1()) {
                                mm0 mm0Var = new mm0(context);
                                this.c = mm0Var;
                                mm0Var.a(s66Var.X1.i, false);
                                if (i14 == 32) {
                                    mm0Var.setVisibility(8);
                                }
                                if (s66Var.Z1) {
                                    addView(this.a, rwe.t(-2, -2, 1, 0, z ? 8 : i11, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M4 = hl.M(f7);
                                    int i32 = xrb.a7;
                                    vsb.B(frameLayout2, xrb.b0(M4, xrb.v0(i32, s66Var.J0)), vsb.M(i32), s66Var.J0);
                                    de0 de0Var = new de0(getContext());
                                    de0Var.setRoundRadius(hl.M(f7));
                                    TLRPC.Chat M0 = ef7.s1(s66Var.a).M0(Long.valueOf(-s66Var.V1));
                                    rb0 rb0Var = new rb0();
                                    rb0Var.p(M0);
                                    de0Var.g(M0, rb0Var);
                                    frameLayout2.addView(de0Var, rwe.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (M0 != null) {
                                        textView10.setText(M0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    vsb.X(textView10, i31, s66Var.J0);
                                    frameLayout2.addView(textView10, rwe.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, rwe.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(mm0Var, rwe.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, rwe.t(-2, 38, 17, 0, -4, 0, 12));
                                    c3f.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: o66
                                        public final /* synthetic */ q66 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            q66 q66Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = q66Var.e.F2;
                                                    if (eVar2 != null) {
                                                        bg0 bg0Var = new bg0();
                                                        bg0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), bg0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    s66 s66Var2 = q66Var.e;
                                                    s66Var2.r1.presentFragment(cv1.fa(s66Var2.V1));
                                                    s66Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView11 = new TextView(context);
                                    this.b = textView11;
                                    textView11.setText(hl.T2(str2));
                                    this.b.setTextSize(b, f7);
                                    this.b.setGravity(b);
                                    TextView textView12 = this.b;
                                    textView12.setLineSpacing(textView12.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                                    if (i14 != 18) {
                                        trb trbVar = s66Var.J0;
                                        boolean z8 = trbVar instanceof j63;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            vsb.X(textView13, xrb.y6, trbVar);
                                        } else {
                                            vsb.X(textView13, i31, trbVar);
                                        }
                                    } else {
                                        vsb.X(this.b, i31, s66Var.J0);
                                    }
                                    View view = this.b;
                                    if (i14 != 19) {
                                        addView(view, rwe.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, rwe.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i14 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = hl.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = hl.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = hl.M(12.0f);
                                    }
                                    s66Var.x1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, rwe.p(-2, -2, 1.0f, 0));
                                this.d.addView(mm0Var, rwe.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, rwe.t(-2, -2, 1, 12, z ? 8 : i11, 12, 9));
                            } else {
                                addView(this.a, rwe.t(-2, -2, 1, 0, z ? 8 : i11, 0, 10));
                            }
                            b = 1;
                            TextView textView112 = new TextView(context);
                            this.b = textView112;
                            textView112.setText(hl.T2(str2));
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
                            s66Var.x1();
                            return;
                        }
                        this.a.setText(xd6.L0(2131753518));
                    }
                    i11 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i312 = xrb.G6;
                    vsb.X(textView92, i312, s66Var.J0);
                    this.a.setGravity(i10);
                    if (i14 != 19) {
                    }
                    mm0 mm0Var2 = new mm0(context);
                    this.c = mm0Var2;
                    mm0Var2.a(s66Var.X1.i, false);
                    if (i14 == 32) {
                    }
                    if (s66Var.Z1) {
                    }
                }
                i7 = 1;
                if (wec.h(s66Var.a).p()) {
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
                if (s66Var.y2.isEmpty()) {
                }
                jc0 jc0Var2 = new jc0(context, false);
                jc0Var2.a.q = hl.M(3.33f);
                jc0Var2.setSize(hl.M(72.0f));
                jc0Var2.setStepFactor(0.4f);
                min = Math.min(arrayList3.size(), 3);
                jc0Var2.setCount(min);
                while (i8 < min) {
                }
                jc0Var2.a(false);
                addView(jc0Var2, rwe.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                tn8.v(textView14, i7, 20.0f);
                int i282 = xrb.j5;
                tn8.x(textView14, i282, s66Var.J0, null, 2131748874);
                addView(textView14, rwe.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                vsb.X(textView22, i282, s66Var.J0);
                addView(textView22, rwe.t(-1, -2, 1, 32, 0, 32, 19));
                if (i14 == 34) {
                }
                ArrayList arrayList102 = s66Var.x2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(hl.T2(str3));
                ArrayList arrayList112 = s66Var.y2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = s66Var.x2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = hl.M(8.0f);
                s66Var.e2 = true;
                s66Var.x1();
            }
            if (i14 == 34) {
                int size9 = s66Var.w2.size();
                ArrayList arrayList13 = s66Var.w2;
                str = size9 == 1 ? xd6.a0(null, null, 2131748909, wv2.p((TLRPC.User) arrayList13.get(0))) : xd6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(s66Var.w2.size()));
            } else {
                str = M3 ? s66Var.H2.d : (wec.h(s66Var.a).p() || s66Var.I2) ? s66Var.H2.c : s66Var.H2.b;
            }
        }
        z = M3;
        str2 = str;
        r66 r66Var2 = s66Var.H2;
        int i222 = r66Var2.e;
        int i232 = r66Var2.f;
        i6 = s66Var.r2;
        if (i14 != 3) {
        }
        i7 = 1;
        if (wec.h(s66Var.a).p()) {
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
        if (s66Var.y2.isEmpty()) {
        }
        jc0 jc0Var22 = new jc0(context, false);
        jc0Var22.a.q = hl.M(3.33f);
        jc0Var22.setSize(hl.M(72.0f));
        jc0Var22.setStepFactor(0.4f);
        min = Math.min(arrayList3.size(), 3);
        jc0Var22.setCount(min);
        while (i8 < min) {
        }
        jc0Var22.a(false);
        addView(jc0Var22, rwe.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        tn8.v(textView142, i7, 20.0f);
        int i2822 = xrb.j5;
        tn8.x(textView142, i2822, s66Var.J0, null, 2131748874);
        addView(textView142, rwe.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        vsb.X(textView222, i2822, s66Var.J0);
        addView(textView222, rwe.t(-1, -2, 1, 32, 0, 32, 19));
        if (i14 == 34) {
        }
        ArrayList arrayList1022 = s66Var.x2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(hl.T2(str3));
        ArrayList arrayList1122 = s66Var.y2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = s66Var.x2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = hl.M(8.0f);
        s66Var.e2 = true;
        s66Var.x1();
    }
}
