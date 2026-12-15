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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gz5 extends cg9 {
    public final /* synthetic */ lz5 c;

    public gz5(lz5 lz5Var) {
        this.c = lz5Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int b = eh9Var.b();
        lz5 lz5Var = this.c;
        if (b == lz5Var.n1) {
            return lz5Var.h1.admin_id != dlc.h(lz5Var.a).n;
        }
        if (b < lz5Var.s1 || b >= lz5Var.t1) {
            return b >= lz5Var.E1 && b < lz5Var.F1;
        }
        return true;
    }

    @Override // ig9
    public final int b() {
        return this.c.I1;
    }

    @Override // ig9
    public final int d(int i) {
        lz5 lz5Var = this.c;
        if (i == lz5Var.m1 || i == lz5Var.D1 || i == lz5Var.r1 || i == lz5Var.k1) {
            return 0;
        }
        if (i == lz5Var.n1) {
            return 1;
        }
        if (i >= lz5Var.E1 && i < lz5Var.F1) {
            return 1;
        }
        if (i >= lz5Var.s1 && i < lz5Var.t1) {
            return 1;
        }
        if (i == lz5Var.o1 || i == lz5Var.p1) {
            return 2;
        }
        if (i == lz5Var.x1) {
            return 3;
        }
        if (i == lz5Var.y1) {
            return 4;
        }
        if (i == lz5Var.z1) {
            return 5;
        }
        if (i == 0 || i == lz5Var.A1 || i == lz5Var.B1) {
            return 6;
        }
        if (i == lz5Var.q1) {
            return 7;
        }
        if (i == lz5Var.C1) {
            return 8;
        }
        return i == lz5Var.l1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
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
        lz5 lz5Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = eh9Var.f;
        if (i4 == 0) {
            ub5 ub5Var = (ub5) eh9Var.a;
            lz5 lz5Var2 = this.c;
            if (i == lz5Var2.m1) {
                ub5Var.setText(hi6.M0(2131748636, null));
                ub5Var.setRightText(null);
                return;
            }
            if (i == lz5Var2.k1) {
                ub5Var.setText(hi6.M0(2131748611, null));
                ub5Var.setRightText(null);
                return;
            }
            if (i != lz5Var2.r1) {
                if (i == lz5Var2.u1) {
                    ub5Var.setText(hi6.G(lz5Var2.h1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    ub5Var.setRightText(null);
                    return;
                } else {
                    if (i == lz5Var2.D1) {
                        ub5Var.setText(hi6.G(lz5Var2.h1.requested, "JoinRequests", new Object[0]));
                        ub5Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = lz5Var2.h1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                ub5Var.setText(hi6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                ub5Var.setText(hi6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747833 : 2131747831, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.h1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                ub5Var.setRightText(null);
                return;
            } else {
                ub5Var.setRightText(hi6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                zb6 zb6Var = (zb6) eh9Var.a;
                zb6Var.e(0, null, false);
                zb6Var.setLink(this.c.h1.link);
                zb6Var.setRevoke(this.c.h1.revoked);
                zb6Var.setPermanent(this.c.h1.permanent);
                zb6Var.setCanEdit(this.c.a2);
                zb6Var.b(!this.c.a2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    hz5 hz5Var = (hz5) eh9Var.a;
                    int i6 = this.c.h1.usage_limit;
                    if (i6 <= 0) {
                        hz5Var.a.setVisibility(8);
                        return;
                    } else {
                        hz5Var.a.setText(hi6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        hz5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    iz5 iz5Var = (iz5) eh9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.h1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    iz5Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            iz5Var.b.setText(j9b.c1(false, hi6.a0(null, null, 2131748610, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? ps9.j(i7, " x ") : ""), 0.8f, null));
                            TextView textView = iz5Var.c;
                            if (i7 == 0) {
                                a0 = hi6.M0(2131747831, null);
                            } else {
                                mj0 h = mj0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                lz5 lz5Var3 = iz5Var.f;
                                int i9 = lz5.d2;
                                a0 = hi6.a0(null, null, 2131748609, h.e((long) (d * lj7.s1(lz5Var3.a).n4.B3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = iz5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(j9b.c1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? ps9.j(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = iz5Var.c;
                        if (i7 == 0) {
                            format = hi6.M0(2131747831, null);
                        } else {
                            mj0 h2 = mj0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            lz5 lz5Var4 = iz5Var.f;
                            int i10 = lz5.d2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * lj7.s1(lz5Var4.a).n4.B3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            kz5 kz5Var = (kz5) eh9Var.a;
            bm.r(kz5Var.x);
            kz5Var.y = false;
            ezb.X(kz5Var.getTextView(), cyb.v6, null);
            kz5Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.h1;
            if (tL_chatInviteExported4.revoked) {
                kz5Var.setText(hi6.M0(2131748619, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    kz5Var.setText(hi6.M0(2131748620, null));
                    return;
                } else {
                    kz5Var.setText(hi6.M0(2131748621, null));
                    ezb.X(kz5Var.getTextView(), cyb.j7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                kz5Var.setFixedSize(-1);
                kz5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            lz5 lz5Var5 = this.c;
            long j2 = (lz5Var5.Y1 * 1000) + currentTimeMillis;
            long j3 = lz5Var5.h1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                kz5Var.setText(hi6.a0("LinkExpiresIn", null, 2131748634, hi6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            kz5Var.y = true;
            dx3 dx3Var = kz5Var.x;
            bm.r(dx3Var);
            if (kz5Var.y) {
                bm.g3(dx3Var, 500L);
            }
            kz5Var.setText(hi6.a0("LinkExpiresInTime", null, 2131748633, str5));
            return;
        }
        jz5 jz5Var = (jz5) eh9Var.a;
        lz5 lz5Var6 = this.c;
        if (i == lz5Var6.n1) {
            j = lz5Var6.h1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = lz5Var6.s1;
            ArrayList arrayList = lz5Var6.T1;
            int i14 = lz5Var6.v1;
            if (i14 != -1 && i >= i14) {
                arrayList = lz5Var6.U1;
                i13 = i14;
            }
            int i15 = lz5Var6.E1;
            if (i15 != -1 && i >= i15) {
                arrayList = lz5Var6.V1;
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
        lz5 lz5Var7 = this.c;
        if (i == lz5Var7.n1) {
            user2 = (TLRPC.User) lz5Var7.i1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = lj7.s1(this.c.a).X1(Long.valueOf(this.c.h1.admin_id));
            }
            if (user2 != null) {
                str = hi6.s(this.c.h1.date, false);
                user = user2;
                if (i != this.c.n1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = hi6.M0(2131752391, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = hi6.M0(2131752489, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == dlc.h(this.c.a).e();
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
                                str7 = hi6.M0(2131752391, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = hi6.M0(2131752489, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == dlc.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    jz5Var.a(str2, z2, z3, !rlc.D(user) && bf2.h(lj7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new bz5(this, user, str2, z2, z3, z, (byte) 0));
                    jz5Var.d(user, null, str, false);
                    lz5Var = this.c;
                    if (i == lz5Var.n1 || (tL_starsSubscriptionPricing = lz5Var.h1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = jz5Var.d0;
                    TextView textView5 = jz5Var.c0;
                    SpannableStringBuilder c1 = j9b.c1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? hi6.M0(2131744616, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(c1);
                    textView4.setText(M0);
                    jz5Var.h((int) Math.max(um5.h(c1, textView5.getPaint()), um5.h(M0, textView4.getPaint())), true);
                    jz5Var.c.l(hi6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                jz5Var.a(str2, z2, z3, !rlc.D(user) && bf2.h(lj7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new bz5(this, user, str2, z2, z3, z, (byte) 0));
                jz5Var.d(user, null, str, false);
                lz5Var = this.c;
                if (i == lz5Var.n1) {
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
        jz5Var.a(str2, z2, z3, !rlc.D(user) && bf2.h(lj7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new bz5(this, user, str2, z2, z3, z, (byte) 0));
        jz5Var.d(user, null, str, false);
        lz5Var = this.c;
        if (i == lz5Var.n1) {
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        lz5 lz5Var = this.c;
        switch (i) {
            case 1:
                view2 = new jz5(context);
                break;
            case 2:
                int i2 = cyb.U6;
                View zlaVar = new zla(context, cyb.v0(null, i2, false), 0);
                ezb.h(i2, null, zlaVar);
                view2 = zlaVar;
                break;
            case 3:
                cz5 cz5Var = new cz5(this, context, lz5Var.K1, lz5Var, lz5Var.X1);
                cz5Var.setDelegate(new fz5(this));
                cz5Var.setLayoutParams(new qg9(-1, -2));
                view2 = cz5Var;
                break;
            case 4:
                view2 = new kz5(lz5Var, context);
                break;
            case 5:
                qo4 qo4Var = new qo4(context, null);
                qo4Var.setIsSingleCell(true);
                qo4Var.setViewType(10);
                qo4Var.x = false;
                qo4Var.setPaddingLeft(bm.M(10.0f));
                view = qo4Var;
                view2 = view;
                break;
            case 6:
                view = new n82(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new zla(context, (ps9) null);
                break;
            case 8:
                hz5 hz5Var = new hz5(context);
                TextView textView = new TextView(context);
                hz5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                ezb.X(textView, cyb.s6, null);
                textView.setGravity(1);
                hz5Var.addView(textView, h3f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = hz5Var;
                break;
            case 9:
                view2 = new iz5(lz5Var, context);
                break;
            default:
                view2 = new ub5(context, lz5Var.H0);
                break;
        }
        return d37.h(view2, view2, -1, -2);
    }
}
