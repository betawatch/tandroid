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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ru5 extends t99 {
    public final /* synthetic */ wu5 c;

    public ru5(wu5 wu5Var) {
        this.c = wu5Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int b = xa9Var.b();
        wu5 wu5Var = this.c;
        if (b == wu5Var.r1) {
            return wu5Var.l1.admin_id != aec.h(wu5Var.a).n;
        }
        if (b < wu5Var.w1 || b >= wu5Var.x1) {
            return b >= wu5Var.I1 && b < wu5Var.J1;
        }
        return true;
    }

    @Override // aa9
    public final int b() {
        return this.c.M1;
    }

    @Override // aa9
    public final int d(int i) {
        wu5 wu5Var = this.c;
        if (i == wu5Var.q1 || i == wu5Var.H1 || i == wu5Var.v1 || i == wu5Var.o1) {
            return 0;
        }
        if (i == wu5Var.r1) {
            return 1;
        }
        if (i >= wu5Var.I1 && i < wu5Var.J1) {
            return 1;
        }
        if (i >= wu5Var.w1 && i < wu5Var.x1) {
            return 1;
        }
        if (i == wu5Var.s1 || i == wu5Var.t1) {
            return 2;
        }
        if (i == wu5Var.B1) {
            return 3;
        }
        if (i == wu5Var.C1) {
            return 4;
        }
        if (i == wu5Var.D1) {
            return 5;
        }
        if (i == 0 || i == wu5Var.E1 || i == wu5Var.F1) {
            return 6;
        }
        if (i == wu5Var.u1) {
            return 7;
        }
        if (i == wu5Var.G1) {
            return 8;
        }
        return i == wu5Var.p1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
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
        wu5 wu5Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = xa9Var.f;
        if (i4 == 0) {
            h75 h75Var = (h75) xa9Var.a;
            wu5 wu5Var2 = this.c;
            if (i == wu5Var2.q1) {
                h75Var.setText(nd6.M0(2131748640, null));
                h75Var.setRightText(null);
                return;
            }
            if (i == wu5Var2.o1) {
                h75Var.setText(nd6.M0(2131748615, null));
                h75Var.setRightText(null);
                return;
            }
            if (i != wu5Var2.v1) {
                if (i == wu5Var2.y1) {
                    h75Var.setText(nd6.G(wu5Var2.l1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    h75Var.setRightText(null);
                    return;
                } else {
                    if (i == wu5Var2.H1) {
                        h75Var.setText(nd6.G(wu5Var2.l1.requested, "JoinRequests", new Object[0]));
                        h75Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = wu5Var2.l1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                h75Var.setText(nd6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                h75Var.setText(nd6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747886 : 2131747884, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.l1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                h75Var.setRightText(null);
                return;
            } else {
                h75Var.setRightText(nd6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                g76 g76Var = (g76) xa9Var.a;
                g76Var.d(0, null, false);
                g76Var.setLink(this.c.l1.link);
                g76Var.setRevoke(this.c.l1.revoked);
                g76Var.setPermanent(this.c.l1.permanent);
                g76Var.setCanEdit(this.c.e2);
                g76Var.b(!this.c.e2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    su5 su5Var = (su5) xa9Var.a;
                    int i6 = this.c.l1.usage_limit;
                    if (i6 <= 0) {
                        su5Var.a.setVisibility(8);
                        return;
                    } else {
                        su5Var.a.setText(nd6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        su5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    tu5 tu5Var = (tu5) xa9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.l1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    tu5Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            tu5Var.b.setText(h2b.b1(false, nd6.a0(null, null, 2131748614, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? mk9.k(i7, " x ") : ""), 0.8f, null));
                            TextView textView = tu5Var.c;
                            if (i7 == 0) {
                                a0 = nd6.M0(2131747884, null);
                            } else {
                                dj0 h = dj0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                wu5 wu5Var3 = tu5Var.f;
                                int i9 = wu5.h2;
                                a0 = nd6.a0(null, null, 2131748613, h.e((long) (d * ye7.t1(wu5Var3.a).m4.A3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = tu5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(h2b.b1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? mk9.k(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = tu5Var.c;
                        if (i7 == 0) {
                            format = nd6.M0(2131747884, null);
                        } else {
                            dj0 h2 = dj0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            wu5 wu5Var4 = tu5Var.f;
                            int i10 = wu5.h2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * ye7.t1(wu5Var4.a).m4.A3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            vu5 vu5Var = (vu5) xa9Var.a;
            hm.r(vu5Var.x);
            vu5Var.y = false;
            asb.X(vu5Var.getTextView(), brb.B6, null);
            vu5Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.l1;
            if (tL_chatInviteExported4.revoked) {
                vu5Var.setText(nd6.M0(2131748623, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    vu5Var.setText(nd6.M0(2131748624, null));
                    return;
                } else {
                    vu5Var.setText(nd6.M0(2131748625, null));
                    asb.X(vu5Var.getTextView(), brb.p7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                vu5Var.setFixedSize(-1);
                vu5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            wu5 wu5Var5 = this.c;
            long j2 = (wu5Var5.c2 * 1000) + currentTimeMillis;
            long j3 = wu5Var5.l1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                vu5Var.setText(nd6.a0("LinkExpiresIn", null, 2131748638, nd6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            vu5Var.y = true;
            e14 e14Var = vu5Var.x;
            hm.r(e14Var);
            if (vu5Var.y) {
                hm.d3(e14Var, 500L);
            }
            vu5Var.setText(nd6.a0("LinkExpiresInTime", null, 2131748637, str5));
            return;
        }
        uu5 uu5Var = (uu5) xa9Var.a;
        wu5 wu5Var6 = this.c;
        if (i == wu5Var6.r1) {
            j = wu5Var6.l1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = wu5Var6.w1;
            ArrayList arrayList = wu5Var6.X1;
            int i14 = wu5Var6.z1;
            if (i14 != -1 && i >= i14) {
                arrayList = wu5Var6.Y1;
                i13 = i14;
            }
            int i15 = wu5Var6.I1;
            if (i15 != -1 && i >= i15) {
                arrayList = wu5Var6.Z1;
                i13 = i15;
            }
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) arrayList.get(i - i13);
            j = tL_chatInviteImporter2.user_id;
            tL_chatInviteImporter = tL_chatInviteImporter2;
        }
        TLRPC.User user2 = (TLRPC.User) this.c.m1.get(Long.valueOf(j));
        TLRPC.ChatFull chatFull = this.c.n1;
        if (chatFull != null && chatFull.participants != null) {
            for (int i16 = 0; i16 < this.c.n1.participants.participants.size(); i16++) {
                if (this.c.n1.participants.participants.get(i16).user_id == j) {
                    chatParticipant = this.c.n1.participants.participants.get(i16);
                    break;
                }
            }
        }
        chatParticipant = null;
        wu5 wu5Var7 = this.c;
        if (i == wu5Var7.r1) {
            user2 = (TLRPC.User) wu5Var7.m1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = ye7.t1(this.c.a).Y1(Long.valueOf(this.c.l1.admin_id));
            }
            if (user2 != null) {
                str = nd6.s(this.c.l1.date, false);
                user = user2;
                if (i != this.c.r1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = nd6.M0(2131752365, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = nd6.M0(2131752463, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == aec.h(this.c.a).e();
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
                                str7 = nd6.M0(2131752365, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = nd6.M0(2131752463, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == aec.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    uu5Var.a(str2, z2, z3, !nec.D(user) && de2.h(ye7.t1(this.c.a).N0(Long.valueOf(this.c.a2))), new mu5(this, user, str2, z2, z3, z, (byte) 0));
                    uu5Var.d(user, null, str, false);
                    wu5Var = this.c;
                    if (i == wu5Var.r1 || (tL_starsSubscriptionPricing = wu5Var.l1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = uu5Var.d0;
                    TextView textView5 = uu5Var.c0;
                    SpannableStringBuilder b1 = h2b.b1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? nd6.M0(2131744681, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(b1);
                    textView4.setText(M0);
                    uu5Var.h((int) Math.max(ei5.h(b1, textView5.getPaint()), ei5.h(M0, textView4.getPaint())), true);
                    uu5Var.c.l(nd6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                uu5Var.a(str2, z2, z3, !nec.D(user) && de2.h(ye7.t1(this.c.a).N0(Long.valueOf(this.c.a2))), new mu5(this, user, str2, z2, z3, z, (byte) 0));
                uu5Var.d(user, null, str, false);
                wu5Var = this.c;
                if (i == wu5Var.r1) {
                    return;
                } else {
                    return;
                }
            }
        }
        user = user2;
        str = null;
        if (i != this.c.r1) {
        }
        str2 = null;
        z = false;
        z2 = false;
        z3 = false;
        uu5Var.a(str2, z2, z3, !nec.D(user) && de2.h(ye7.t1(this.c.a).N0(Long.valueOf(this.c.a2))), new mu5(this, user, str2, z2, z3, z, (byte) 0));
        uu5Var.d(user, null, str, false);
        wu5Var = this.c;
        if (i == wu5Var.r1) {
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        wu5 wu5Var = this.c;
        switch (i) {
            case 1:
                view2 = new uu5(context);
                break;
            case 2:
                int i2 = brb.a7;
                View kfaVar = new kfa(context, brb.w0(null, i2, false), 0);
                asb.h(i2, null, kfaVar);
                view2 = kfaVar;
                break;
            case 3:
                nu5 nu5Var = new nu5(this, context, wu5Var.O1, wu5Var, wu5Var.b2);
                nu5Var.setDelegate(new qu5(this));
                nu5Var.setLayoutParams(new ja9(-1, -2));
                view2 = nu5Var;
                break;
            case 4:
                view2 = new vu5(wu5Var, context);
                break;
            case 5:
                xl4 xl4Var = new xl4(context, null);
                xl4Var.setIsSingleCell(true);
                xl4Var.setViewType(10);
                xl4Var.x = false;
                xl4Var.setPaddingLeft(hm.L(10.0f));
                view = xl4Var;
                view2 = view;
                break;
            case 6:
                view = new w72(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new kfa(context, (mk9) null);
                break;
            case 8:
                su5 su5Var = new su5(context);
                TextView textView = new TextView(context);
                su5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                asb.X(textView, brb.y6, null);
                textView.setGravity(1);
                su5Var.addView(textView, dve.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = su5Var;
                break;
            case 9:
                view2 = new tu5(wu5Var, context);
                break;
            default:
                view2 = new h75(context, wu5Var.J0);
                break;
        }
        return ow6.h(view2, view2, -1, -2);
    }
}
