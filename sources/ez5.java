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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ez5 extends zf9 {
    public final /* synthetic */ jz5 c;

    public ez5(jz5 jz5Var) {
        this.c = jz5Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int b = bh9Var.b();
        jz5 jz5Var = this.c;
        if (b == jz5Var.n1) {
            return jz5Var.h1.admin_id != wkc.h(jz5Var.a).n;
        }
        if (b < jz5Var.s1 || b >= jz5Var.t1) {
            return b >= jz5Var.E1 && b < jz5Var.F1;
        }
        return true;
    }

    @Override // fg9
    public final int b() {
        return this.c.I1;
    }

    @Override // fg9
    public final int d(int i) {
        jz5 jz5Var = this.c;
        if (i == jz5Var.m1 || i == jz5Var.D1 || i == jz5Var.r1 || i == jz5Var.k1) {
            return 0;
        }
        if (i == jz5Var.n1) {
            return 1;
        }
        if (i >= jz5Var.E1 && i < jz5Var.F1) {
            return 1;
        }
        if (i >= jz5Var.s1 && i < jz5Var.t1) {
            return 1;
        }
        if (i == jz5Var.o1 || i == jz5Var.p1) {
            return 2;
        }
        if (i == jz5Var.x1) {
            return 3;
        }
        if (i == jz5Var.y1) {
            return 4;
        }
        if (i == jz5Var.z1) {
            return 5;
        }
        if (i == 0 || i == jz5Var.A1 || i == jz5Var.B1) {
            return 6;
        }
        if (i == jz5Var.q1) {
            return 7;
        }
        if (i == jz5Var.C1) {
            return 8;
        }
        return i == jz5Var.l1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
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
        jz5 jz5Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = bh9Var.f;
        if (i4 == 0) {
            sb5 sb5Var = (sb5) bh9Var.a;
            jz5 jz5Var2 = this.c;
            if (i == jz5Var2.m1) {
                sb5Var.setText(fi6.M0(2131748636, null));
                sb5Var.setRightText(null);
                return;
            }
            if (i == jz5Var2.k1) {
                sb5Var.setText(fi6.M0(2131748611, null));
                sb5Var.setRightText(null);
                return;
            }
            if (i != jz5Var2.r1) {
                if (i == jz5Var2.u1) {
                    sb5Var.setText(fi6.G(jz5Var2.h1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    sb5Var.setRightText(null);
                    return;
                } else {
                    if (i == jz5Var2.D1) {
                        sb5Var.setText(fi6.G(jz5Var2.h1.requested, "JoinRequests", new Object[0]));
                        sb5Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = jz5Var2.h1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                sb5Var.setText(fi6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                sb5Var.setText(fi6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747833 : 2131747831, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.h1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                sb5Var.setRightText(null);
                return;
            } else {
                sb5Var.setRightText(fi6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                xb6 xb6Var = (xb6) bh9Var.a;
                xb6Var.e(0, null, false);
                xb6Var.setLink(this.c.h1.link);
                xb6Var.setRevoke(this.c.h1.revoked);
                xb6Var.setPermanent(this.c.h1.permanent);
                xb6Var.setCanEdit(this.c.a2);
                xb6Var.b(!this.c.a2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    fz5 fz5Var = (fz5) bh9Var.a;
                    int i6 = this.c.h1.usage_limit;
                    if (i6 <= 0) {
                        fz5Var.a.setVisibility(8);
                        return;
                    } else {
                        fz5Var.a.setText(fi6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        fz5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    gz5 gz5Var = (gz5) bh9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.h1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    gz5Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            gz5Var.b.setText(g9b.c1(false, fi6.a0(null, null, 2131748610, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? ms9.j(i7, " x ") : ""), 0.8f, null));
                            TextView textView = gz5Var.c;
                            if (i7 == 0) {
                                a0 = fi6.M0(2131747831, null);
                            } else {
                                mj0 h = mj0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                jz5 jz5Var3 = gz5Var.f;
                                int i9 = jz5.d2;
                                a0 = fi6.a0(null, null, 2131748609, h.e((long) (d * ij7.s1(jz5Var3.a).n4.B3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = gz5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(g9b.c1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? ms9.j(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = gz5Var.c;
                        if (i7 == 0) {
                            format = fi6.M0(2131747831, null);
                        } else {
                            mj0 h2 = mj0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            jz5 jz5Var4 = gz5Var.f;
                            int i10 = jz5.d2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * ij7.s1(jz5Var4.a).n4.B3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            iz5 iz5Var = (iz5) bh9Var.a;
            bm.r(iz5Var.x);
            iz5Var.y = false;
            xyb.X(iz5Var.getTextView(), vxb.v6, null);
            iz5Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.h1;
            if (tL_chatInviteExported4.revoked) {
                iz5Var.setText(fi6.M0(2131748619, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    iz5Var.setText(fi6.M0(2131748620, null));
                    return;
                } else {
                    iz5Var.setText(fi6.M0(2131748621, null));
                    xyb.X(iz5Var.getTextView(), vxb.j7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                iz5Var.setFixedSize(-1);
                iz5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            jz5 jz5Var5 = this.c;
            long j2 = (jz5Var5.Y1 * 1000) + currentTimeMillis;
            long j3 = jz5Var5.h1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                iz5Var.setText(fi6.a0("LinkExpiresIn", null, 2131748634, fi6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            iz5Var.y = true;
            bx3 bx3Var = iz5Var.x;
            bm.r(bx3Var);
            if (iz5Var.y) {
                bm.g3(bx3Var, 500L);
            }
            iz5Var.setText(fi6.a0("LinkExpiresInTime", null, 2131748633, str5));
            return;
        }
        hz5 hz5Var = (hz5) bh9Var.a;
        jz5 jz5Var6 = this.c;
        if (i == jz5Var6.n1) {
            j = jz5Var6.h1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = jz5Var6.s1;
            ArrayList arrayList = jz5Var6.T1;
            int i14 = jz5Var6.v1;
            if (i14 != -1 && i >= i14) {
                arrayList = jz5Var6.U1;
                i13 = i14;
            }
            int i15 = jz5Var6.E1;
            if (i15 != -1 && i >= i15) {
                arrayList = jz5Var6.V1;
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
        jz5 jz5Var7 = this.c;
        if (i == jz5Var7.n1) {
            user2 = (TLRPC.User) jz5Var7.i1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = ij7.s1(this.c.a).X1(Long.valueOf(this.c.h1.admin_id));
            }
            if (user2 != null) {
                str = fi6.s(this.c.h1.date, false);
                user = user2;
                if (i != this.c.n1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = fi6.M0(2131752391, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = fi6.M0(2131752489, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == wkc.h(this.c.a).e();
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
                                str7 = fi6.M0(2131752391, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = fi6.M0(2131752489, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == wkc.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    hz5Var.a(str2, z2, z3, !klc.D(user) && bf2.h(ij7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new zy5(this, user, str2, z2, z3, z, (byte) 0));
                    hz5Var.d(user, null, str, false);
                    jz5Var = this.c;
                    if (i == jz5Var.n1 || (tL_starsSubscriptionPricing = jz5Var.h1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = hz5Var.d0;
                    TextView textView5 = hz5Var.c0;
                    SpannableStringBuilder c1 = g9b.c1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? fi6.M0(2131744616, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(c1);
                    textView4.setText(M0);
                    hz5Var.h((int) Math.max(sm5.h(c1, textView5.getPaint()), sm5.h(M0, textView4.getPaint())), true);
                    hz5Var.c.l(fi6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                hz5Var.a(str2, z2, z3, !klc.D(user) && bf2.h(ij7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new zy5(this, user, str2, z2, z3, z, (byte) 0));
                hz5Var.d(user, null, str, false);
                jz5Var = this.c;
                if (i == jz5Var.n1) {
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
        hz5Var.a(str2, z2, z3, !klc.D(user) && bf2.h(ij7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new zy5(this, user, str2, z2, z3, z, (byte) 0));
        hz5Var.d(user, null, str, false);
        jz5Var = this.c;
        if (i == jz5Var.n1) {
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        jz5 jz5Var = this.c;
        switch (i) {
            case 1:
                view2 = new hz5(context);
                break;
            case 2:
                int i2 = vxb.U6;
                View wlaVar = new wla(context, vxb.v0(null, i2, false), 0);
                xyb.h(i2, null, wlaVar);
                view2 = wlaVar;
                break;
            case 3:
                az5 az5Var = new az5(this, context, jz5Var.K1, jz5Var, jz5Var.X1);
                az5Var.setDelegate(new dz5(this));
                az5Var.setLayoutParams(new ng9(-1, -2));
                view2 = az5Var;
                break;
            case 4:
                view2 = new iz5(jz5Var, context);
                break;
            case 5:
                oo4 oo4Var = new oo4(context, null);
                oo4Var.setIsSingleCell(true);
                oo4Var.setViewType(10);
                oo4Var.x = false;
                oo4Var.setPaddingLeft(bm.M(10.0f));
                view = oo4Var;
                view2 = view;
                break;
            case 6:
                view = new n82(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new wla(context, (ms9) null);
                break;
            case 8:
                fz5 fz5Var = new fz5(context);
                TextView textView = new TextView(context);
                fz5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                xyb.X(textView, vxb.s6, null);
                textView.setGravity(1);
                fz5Var.addView(textView, x2f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = fz5Var;
                break;
            case 9:
                view2 = new gz5(jz5Var, context);
                break;
            default:
                view2 = new sb5(context, jz5Var.H0);
                break;
        }
        return a37.h(view2, view2, -1, -2);
    }
}
