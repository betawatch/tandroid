// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bx5 extends sd9 {
    public final /* synthetic */ gx5 c;

    public bx5(gx5 gx5Var) {
        this.c = gx5Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int b = ue9Var.b();
        gx5 gx5Var = this.c;
        if (b == gx5Var.n1) {
            return gx5Var.h1.admin_id != nic.h(gx5Var.a).n;
        }
        if (b < gx5Var.s1 || b >= gx5Var.t1) {
            return b >= gx5Var.E1 && b < gx5Var.F1;
        }
        return true;
    }

    @Override // yd9
    public final int b() {
        return this.c.I1;
    }

    @Override // yd9
    public final int d(int i) {
        gx5 gx5Var = this.c;
        if (i == gx5Var.m1 || i == gx5Var.D1 || i == gx5Var.r1 || i == gx5Var.k1) {
            return 0;
        }
        if (i == gx5Var.n1) {
            return 1;
        }
        if (i >= gx5Var.E1 && i < gx5Var.F1) {
            return 1;
        }
        if (i >= gx5Var.s1 && i < gx5Var.t1) {
            return 1;
        }
        if (i == gx5Var.o1 || i == gx5Var.p1) {
            return 2;
        }
        if (i == gx5Var.x1) {
            return 3;
        }
        if (i == gx5Var.y1) {
            return 4;
        }
        if (i == gx5Var.z1) {
            return 5;
        }
        if (i == 0 || i == gx5Var.A1 || i == gx5Var.B1) {
            return 6;
        }
        if (i == gx5Var.q1) {
            return 7;
        }
        if (i == gx5Var.C1) {
            return 8;
        }
        return i == gx5Var.l1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        int i2;
        int i3;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.User user;
        String str;
        String str2;
        boolean z;
        boolean z2;
        boolean z3;
        gx5 gx5Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = ue9Var.f;
        if (i4 == 0) {
            q95 q95Var = (q95) ue9Var.a;
            gx5 gx5Var2 = this.c;
            if (i == gx5Var2.m1) {
                q95Var.setText(ag6.M0(2131748661, null));
                q95Var.setRightText(null);
                return;
            }
            if (i == gx5Var2.k1) {
                q95Var.setText(ag6.M0(2131748636, null));
                q95Var.setRightText(null);
                return;
            }
            if (i != gx5Var2.r1) {
                if (i == gx5Var2.u1) {
                    q95Var.setText(ag6.G(gx5Var2.h1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    q95Var.setRightText(null);
                    return;
                } else {
                    if (i == gx5Var2.D1) {
                        q95Var.setText(ag6.G(gx5Var2.h1.requested, "JoinRequests", new Object[0]));
                        q95Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = gx5Var2.h1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                q95Var.setText(ag6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                q95Var.setText(ag6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747865 : 2131747863, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.h1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                q95Var.setRightText(null);
                return;
            } else {
                q95Var.setRightText(ag6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                r96 r96Var = (r96) ue9Var.a;
                r96Var.d(0, null, false);
                r96Var.setLink(this.c.h1.link);
                r96Var.setRevoke(this.c.h1.revoked);
                r96Var.setPermanent(this.c.h1.permanent);
                r96Var.setCanEdit(this.c.a2);
                r96Var.b(!this.c.a2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    cx5 cx5Var = (cx5) ue9Var.a;
                    int i6 = this.c.h1.usage_limit;
                    if (i6 <= 0) {
                        cx5Var.a.setVisibility(8);
                        return;
                    } else {
                        cx5Var.a.setText(ag6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        cx5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    dx5 dx5Var = (dx5) ue9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.h1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    dx5Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            dx5Var.b.setText(t6b.b1(false, ag6.a0(null, null, 2131748635, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? io9.j(i7, " x ") : ""), 0.8f, null));
                            TextView textView = dx5Var.c;
                            if (i7 == 0) {
                                a0 = ag6.M0(2131747863, null);
                            } else {
                                bj0 h = bj0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                gx5 gx5Var3 = dx5Var.f;
                                int i9 = gx5.d2;
                                a0 = ag6.a0(null, null, 2131748634, h.e((long) (d * kh7.s1(gx5Var3.a).n4.D3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = dx5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(t6b.b1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? io9.j(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = dx5Var.c;
                        if (i7 == 0) {
                            format = ag6.M0(2131747863, null);
                        } else {
                            bj0 h2 = bj0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            gx5 gx5Var4 = dx5Var.f;
                            int i10 = gx5.d2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * kh7.s1(gx5Var4.a).n4.D3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            fx5 fx5Var = (fx5) ue9Var.a;
            pl.r(fx5Var.x);
            fx5Var.y = false;
            jwb.X(fx5Var.getTextView(), lvb.B6, null);
            fx5Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.h1;
            if (tL_chatInviteExported4.revoked) {
                fx5Var.setText(ag6.M0(2131748644, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    fx5Var.setText(ag6.M0(2131748645, null));
                    return;
                } else {
                    fx5Var.setText(ag6.M0(2131748646, null));
                    jwb.X(fx5Var.getTextView(), lvb.p7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                fx5Var.setFixedSize(-1);
                fx5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            gx5 gx5Var5 = this.c;
            long j2 = (gx5Var5.Y1 * 1000) + currentTimeMillis;
            long j3 = gx5Var5.h1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                fx5Var.setText(ag6.a0("LinkExpiresIn", null, 2131748659, ag6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            fx5Var.y = true;
            hw3 hw3Var = fx5Var.x;
            pl.r(hw3Var);
            if (fx5Var.y) {
                pl.f3(hw3Var, 500L);
            }
            fx5Var.setText(ag6.a0("LinkExpiresInTime", null, 2131748658, str5));
            return;
        }
        ex5 ex5Var = (ex5) ue9Var.a;
        gx5 gx5Var6 = this.c;
        if (i == gx5Var6.n1) {
            j = gx5Var6.h1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = gx5Var6.s1;
            ArrayList arrayList = gx5Var6.T1;
            int i14 = gx5Var6.v1;
            if (i14 != -1 && i >= i14) {
                arrayList = gx5Var6.U1;
                i13 = i14;
            }
            int i15 = gx5Var6.E1;
            if (i15 != -1 && i >= i15) {
                arrayList = gx5Var6.V1;
                i13 = i15;
            }
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) arrayList.get(i - i13);
            j = tL_chatInviteImporter2.user_id;
            tL_chatInviteImporter = tL_chatInviteImporter2;
        }
        TLRPC.User user2 = (TLRPC.User) this.c.i1.get(Long.valueOf(j));
        TLRPC.ChatFull chatFull = this.c.j1;
        if (chatFull != null && chatFull.participants != null) {
            for (int i16 = 0; i16 < this.c.j1.participants.participants.size(); i16++) {
                if (this.c.j1.participants.participants.get(i16).user_id == j) {
                    chatParticipant = this.c.j1.participants.participants.get(i16);
                    break;
                }
            }
        }
        chatParticipant = null;
        gx5 gx5Var7 = this.c;
        if (i == gx5Var7.n1) {
            user2 = (TLRPC.User) gx5Var7.i1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = kh7.s1(this.c.a).X1(Long.valueOf(this.c.h1.admin_id));
            }
            if (user2 != null) {
                str = ag6.s(this.c.h1.date, false);
                user = user2;
                if (i != this.c.n1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = ag6.M0(2131752389, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = ag6.M0(2131752487, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == nic.h(this.c.a).e();
                            str3 = str6;
                            z6 = false;
                            z5 = true;
                        } else {
                            str3 = str6;
                            z4 = false;
                            z5 = false;
                            z6 = false;
                        }
                        z = z4;
                        z2 = z5;
                        z3 = z6;
                        str2 = str3;
                    } else {
                        String str7 = chatParticipant.rank;
                        if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = ag6.M0(2131752389, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = ag6.M0(2131752487, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == nic.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    ex5Var.a(str2, z2, z3, !bjc.D(user) && ne2.h(kh7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new vw5(this, user, str2, z2, z3, z, (byte) 0));
                    ex5Var.d(user, null, str, false);
                    gx5Var = this.c;
                    if (i == gx5Var.n1 || (tL_starsSubscriptionPricing = gx5Var.h1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = ex5Var.d0;
                    TextView textView5 = ex5Var.c0;
                    SpannableStringBuilder b1 = t6b.b1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? ag6.M0(2131744654, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(b1);
                    textView4.setText(M0);
                    ex5Var.h((int) Math.max(ok5.h(b1, textView5.getPaint()), ok5.h(M0, textView4.getPaint())), true);
                    ex5Var.c.l(ag6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                ex5Var.a(str2, z2, z3, !bjc.D(user) && ne2.h(kh7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new vw5(this, user, str2, z2, z3, z, (byte) 0));
                ex5Var.d(user, null, str, false);
                gx5Var = this.c;
                if (i == gx5Var.n1) {
                    return;
                } else {
                    return;
                }
            }
        }
        user = user2;
        str = null;
        if (i != this.c.n1) {
        }
        str2 = null;
        z = false;
        z2 = false;
        z3 = false;
        ex5Var.a(str2, z2, z3, !bjc.D(user) && ne2.h(kh7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new vw5(this, user, str2, z2, z3, z, (byte) 0));
        ex5Var.d(user, null, str, false);
        gx5Var = this.c;
        if (i == gx5Var.n1) {
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        gx5 gx5Var = this.c;
        switch (i) {
            case 1:
                view2 = new ex5(context);
                break;
            case 2:
                int i2 = lvb.a7;
                View mjaVar = new mja(context, lvb.w0(null, i2, false), 0);
                jwb.h(i2, null, mjaVar);
                view2 = mjaVar;
                break;
            case 3:
                ww5 ww5Var = new ww5(this, context, gx5Var.K1, gx5Var, gx5Var.X1);
                ww5Var.setDelegate(new ax5(this));
                ww5Var.setLayoutParams(new ge9(-1, -2));
                view2 = ww5Var;
                break;
            case 4:
                view2 = new fx5(gx5Var, context);
                break;
            case 5:
                vn4 vn4Var = new vn4(context, null);
                vn4Var.setIsSingleCell(true);
                vn4Var.setViewType(10);
                vn4Var.x = false;
                vn4Var.setPaddingLeft(pl.M(10.0f));
                view = vn4Var;
                view2 = view;
                break;
            case 6:
                view = new h82(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new mja(context, (io9) null);
                break;
            case 8:
                cx5 cx5Var = new cx5(context);
                TextView textView = new TextView(context);
                cx5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                jwb.X(textView, lvb.y6, null);
                textView.setGravity(1);
                cx5Var.addView(textView, j0f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = cx5Var;
                break;
            case 9:
                view2 = new dx5(gx5Var, context);
                break;
            default:
                view2 = new q95(context, gx5Var.H0);
                break;
        }
        return wx6.h(view2, view2, -1, -2);
    }
}
