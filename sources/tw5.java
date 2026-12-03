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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class tw5 extends lc9 {
    public final /* synthetic */ yw5 c;

    public tw5(yw5 yw5Var) {
        this.c = yw5Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int b = pd9Var.b();
        yw5 yw5Var = this.c;
        if (b == yw5Var.n1) {
            return yw5Var.h1.admin_id != ygc.h(yw5Var.a).n;
        }
        if (b < yw5Var.s1 || b >= yw5Var.t1) {
            return b >= yw5Var.E1 && b < yw5Var.F1;
        }
        return true;
    }

    @Override // sc9
    public final int b() {
        return this.c.I1;
    }

    @Override // sc9
    public final int d(int i) {
        yw5 yw5Var = this.c;
        if (i == yw5Var.m1 || i == yw5Var.D1 || i == yw5Var.r1 || i == yw5Var.k1) {
            return 0;
        }
        if (i == yw5Var.n1) {
            return 1;
        }
        if (i >= yw5Var.E1 && i < yw5Var.F1) {
            return 1;
        }
        if (i >= yw5Var.s1 && i < yw5Var.t1) {
            return 1;
        }
        if (i == yw5Var.o1 || i == yw5Var.p1) {
            return 2;
        }
        if (i == yw5Var.x1) {
            return 3;
        }
        if (i == yw5Var.y1) {
            return 4;
        }
        if (i == yw5Var.z1) {
            return 5;
        }
        if (i == 0 || i == yw5Var.A1 || i == yw5Var.B1) {
            return 6;
        }
        if (i == yw5Var.q1) {
            return 7;
        }
        if (i == yw5Var.C1) {
            return 8;
        }
        return i == yw5Var.l1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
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
        yw5 yw5Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = pd9Var.f;
        if (i4 == 0) {
            i95 i95Var = (i95) pd9Var.a;
            yw5 yw5Var2 = this.c;
            if (i == yw5Var2.m1) {
                i95Var.setText(qf6.M0(2131748661, null));
                i95Var.setRightText(null);
                return;
            }
            if (i == yw5Var2.k1) {
                i95Var.setText(qf6.M0(2131748636, null));
                i95Var.setRightText(null);
                return;
            }
            if (i != yw5Var2.r1) {
                if (i == yw5Var2.u1) {
                    i95Var.setText(qf6.G(yw5Var2.h1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    i95Var.setRightText(null);
                    return;
                } else {
                    if (i == yw5Var2.D1) {
                        i95Var.setText(qf6.G(yw5Var2.h1.requested, "JoinRequests", new Object[0]));
                        i95Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = yw5Var2.h1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                i95Var.setText(qf6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                i95Var.setText(qf6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747905 : 2131747903, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.h1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                i95Var.setRightText(null);
                return;
            } else {
                i95Var.setRightText(qf6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                h96 h96Var = (h96) pd9Var.a;
                h96Var.d(0, null, false);
                h96Var.setLink(this.c.h1.link);
                h96Var.setRevoke(this.c.h1.revoked);
                h96Var.setPermanent(this.c.h1.permanent);
                h96Var.setCanEdit(this.c.a2);
                h96Var.b(!this.c.a2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    uw5 uw5Var = (uw5) pd9Var.a;
                    int i6 = this.c.h1.usage_limit;
                    if (i6 <= 0) {
                        uw5Var.a.setVisibility(8);
                        return;
                    } else {
                        uw5Var.a.setText(qf6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        uw5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    vw5 vw5Var = (vw5) pd9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.h1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    vw5Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            vw5Var.b.setText(f5b.b1(false, qf6.a0(null, null, 2131748635, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? ep9.j(i7, " x ") : ""), 0.8f, null));
                            TextView textView = vw5Var.c;
                            if (i7 == 0) {
                                a0 = qf6.M0(2131747903, null);
                            } else {
                                bj0 h = bj0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                yw5 yw5Var3 = vw5Var.f;
                                int i9 = yw5.d2;
                                a0 = qf6.a0(null, null, 2131748634, h.e((long) (d * ah7.s1(yw5Var3.a).n4.C3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = vw5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(f5b.b1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? ep9.j(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = vw5Var.c;
                        if (i7 == 0) {
                            format = qf6.M0(2131747903, null);
                        } else {
                            bj0 h2 = bj0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            yw5 yw5Var4 = vw5Var.f;
                            int i10 = yw5.d2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * ah7.s1(yw5Var4.a).n4.C3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            xw5 xw5Var = (xw5) pd9Var.a;
            pl.r(xw5Var.x);
            xw5Var.y = false;
            uub.X(xw5Var.getTextView(), wtb.B6, null);
            xw5Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.h1;
            if (tL_chatInviteExported4.revoked) {
                xw5Var.setText(qf6.M0(2131748644, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    xw5Var.setText(qf6.M0(2131748645, null));
                    return;
                } else {
                    xw5Var.setText(qf6.M0(2131748646, null));
                    uub.X(xw5Var.getTextView(), wtb.p7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                xw5Var.setFixedSize(-1);
                xw5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            yw5 yw5Var5 = this.c;
            long j2 = (yw5Var5.Y1 * 1000) + currentTimeMillis;
            long j3 = yw5Var5.h1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                xw5Var.setText(qf6.a0("LinkExpiresIn", null, 2131748659, qf6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            xw5Var.y = true;
            gw3 gw3Var = xw5Var.x;
            pl.r(gw3Var);
            if (xw5Var.y) {
                pl.f3(gw3Var, 500L);
            }
            xw5Var.setText(qf6.a0("LinkExpiresInTime", null, 2131748658, str5));
            return;
        }
        ww5 ww5Var = (ww5) pd9Var.a;
        yw5 yw5Var6 = this.c;
        if (i == yw5Var6.n1) {
            j = yw5Var6.h1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = yw5Var6.s1;
            ArrayList arrayList = yw5Var6.T1;
            int i14 = yw5Var6.v1;
            if (i14 != -1 && i >= i14) {
                arrayList = yw5Var6.U1;
                i13 = i14;
            }
            int i15 = yw5Var6.E1;
            if (i15 != -1 && i >= i15) {
                arrayList = yw5Var6.V1;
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
        yw5 yw5Var7 = this.c;
        if (i == yw5Var7.n1) {
            user2 = (TLRPC.User) yw5Var7.i1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = ah7.s1(this.c.a).X1(Long.valueOf(this.c.h1.admin_id));
            }
            if (user2 != null) {
                str = qf6.s(this.c.h1.date, false);
                user = user2;
                if (i != this.c.n1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = qf6.M0(2131752389, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = qf6.M0(2131752487, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == ygc.h(this.c.a).e();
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
                                str7 = qf6.M0(2131752389, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = qf6.M0(2131752487, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == ygc.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    ww5Var.a(str2, z2, z3, !mhc.D(user) && oe2.h(ah7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new nw5(this, user, str2, z2, z3, z, (byte) 0));
                    ww5Var.d(user, null, str, false);
                    yw5Var = this.c;
                    if (i == yw5Var.n1 || (tL_starsSubscriptionPricing = yw5Var.h1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = ww5Var.d0;
                    TextView textView5 = ww5Var.c0;
                    SpannableStringBuilder b1 = f5b.b1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? qf6.M0(2131744696, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(b1);
                    textView4.setText(M0);
                    ww5Var.h((int) Math.max(gk5.h(b1, textView5.getPaint()), gk5.h(M0, textView4.getPaint())), true);
                    ww5Var.c.l(qf6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                ww5Var.a(str2, z2, z3, !mhc.D(user) && oe2.h(ah7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new nw5(this, user, str2, z2, z3, z, (byte) 0));
                ww5Var.d(user, null, str, false);
                yw5Var = this.c;
                if (i == yw5Var.n1) {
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
        ww5Var.a(str2, z2, z3, !mhc.D(user) && oe2.h(ah7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new nw5(this, user, str2, z2, z3, z, (byte) 0));
        ww5Var.d(user, null, str, false);
        yw5Var = this.c;
        if (i == yw5Var.n1) {
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        yw5 yw5Var = this.c;
        switch (i) {
            case 1:
                view2 = new ww5(context);
                break;
            case 2:
                int i2 = wtb.a7;
                View fiaVar = new fia(context, wtb.w0(null, i2, false), 0);
                uub.h(i2, null, fiaVar);
                view2 = fiaVar;
                break;
            case 3:
                ow5 ow5Var = new ow5(this, context, yw5Var.K1, yw5Var, yw5Var.X1);
                ow5Var.setDelegate(new sw5(this));
                ow5Var.setLayoutParams(new bd9(-1, -2));
                view2 = ow5Var;
                break;
            case 4:
                view2 = new xw5(yw5Var, context);
                break;
            case 5:
                mn4 mn4Var = new mn4(context, null);
                mn4Var.setIsSingleCell(true);
                mn4Var.setViewType(10);
                mn4Var.x = false;
                mn4Var.setPaddingLeft(pl.M(10.0f));
                view = mn4Var;
                view2 = view;
                break;
            case 6:
                view = new i82(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new fia(context, (ep9) null);
                break;
            case 8:
                uw5 uw5Var = new uw5(context);
                TextView textView = new TextView(context);
                uw5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                uub.X(textView, wtb.y6, null);
                textView.setGravity(1);
                uw5Var.addView(textView, sye.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = uw5Var;
                break;
            case 9:
                view2 = new vw5(yw5Var, context);
                break;
            default:
                view2 = new i95(context, yw5Var.H0);
                break;
        }
        return x07.h(view2, view2, -1, -2);
    }
}
