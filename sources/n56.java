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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n56 extends no9 {
    public final /* synthetic */ s56 c;

    public n56(s56 s56Var) {
        this.c = s56Var;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int b = pp9Var.b();
        s56 s56Var = this.c;
        if (b == s56Var.q1) {
            return s56Var.k1.admin_id != mfe.h(s56Var.a).n;
        }
        if (b < s56Var.v1 || b >= s56Var.w1) {
            return b >= s56Var.H1 && b < s56Var.I1;
        }
        return true;
    }

    @Override // to9
    public final int b() {
        return this.c.L1;
    }

    @Override // to9
    public final int d(int i) {
        s56 s56Var = this.c;
        if (i == s56Var.p1 || i == s56Var.G1 || i == s56Var.u1 || i == s56Var.n1) {
            return 0;
        }
        if (i == s56Var.q1) {
            return 1;
        }
        if (i >= s56Var.H1 && i < s56Var.I1) {
            return 1;
        }
        if (i >= s56Var.v1 && i < s56Var.w1) {
            return 1;
        }
        if (i == s56Var.r1 || i == s56Var.s1) {
            return 2;
        }
        if (i == s56Var.A1) {
            return 3;
        }
        if (i == s56Var.B1) {
            return 4;
        }
        if (i == s56Var.C1) {
            return 5;
        }
        if (i == 0 || i == s56Var.D1 || i == s56Var.E1) {
            return 6;
        }
        if (i == s56Var.t1) {
            return 7;
        }
        if (i == s56Var.F1) {
            return 8;
        }
        return i == s56Var.o1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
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
        s56 s56Var;
        i9c i9cVar;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = pp9Var.f;
        if (i4 == 0) {
            mh5 mh5Var = (mh5) pp9Var.a;
            s56 s56Var2 = this.c;
            if (i == s56Var2.p1) {
                mh5Var.setText(qo6.M0(2131748557, null));
                mh5Var.setRightText(null);
                return;
            }
            if (i == s56Var2.n1) {
                mh5Var.setText(qo6.M0(2131748532, null));
                mh5Var.setRightText(null);
                return;
            }
            if (i != s56Var2.u1) {
                if (i == s56Var2.x1) {
                    mh5Var.setText(qo6.G(s56Var2.k1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    mh5Var.setRightText(null);
                    return;
                } else {
                    if (i == s56Var2.G1) {
                        mh5Var.setText(qo6.G(s56Var2.k1.requested, "JoinRequests", new Object[0]));
                        mh5Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = s56Var2.k1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                mh5Var.setText(qo6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                mh5Var.setText(qo6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747756 : 2131747754, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.k1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                mh5Var.setRightText(null);
                return;
            } else {
                mh5Var.setRightText(qo6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                ji6 ji6Var = (ji6) pp9Var.a;
                ji6Var.e(0, null, false);
                ji6Var.setLink(this.c.k1.link);
                ji6Var.setRevoke(this.c.k1.revoked);
                ji6Var.setPermanent(this.c.k1.permanent);
                ji6Var.setCanEdit(this.c.d2);
                ji6Var.b(!this.c.d2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    o56 o56Var = (o56) pp9Var.a;
                    int i6 = this.c.k1.usage_limit;
                    if (i6 <= 0) {
                        o56Var.a.setVisibility(8);
                        return;
                    } else {
                        o56Var.a.setText(qo6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        o56Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    p56 p56Var = (p56) pp9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.k1;
                    i9c i9cVar2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    p56Var.getClass();
                    if (i9cVar2 != null) {
                        int i8 = i9cVar2.period;
                        if (i8 == 2592000) {
                            p56Var.b.setText(wib.j1(false, qo6.a0(null, null, 2131748531, Long.valueOf(i9cVar2.amount)).concat(i7 > 0 ? ayb.i(i7, " x ") : ""), 0.8f, null));
                            TextView textView = p56Var.c;
                            if (i7 == 0) {
                                a0 = qo6.M0(2131747754, null);
                            } else {
                                vk0 h = vk0.h();
                                double d = i9cVar2.amount / 1000.0d;
                                s56 s56Var3 = p56Var.f;
                                int i9 = s56.g2;
                                a0 = qo6.a0(null, null, 2131748530, h.e((long) (d * kq7.w1(s56Var3.a).r4.J3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = p56Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(wib.j1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(i9cVar2.amount), str4).concat(i7 > 0 ? ayb.i(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = p56Var.c;
                        if (i7 == 0) {
                            format = qo6.M0(2131747754, null);
                        } else {
                            vk0 h2 = vk0.h();
                            double d2 = i9cVar2.amount / 1000.0d;
                            s56 s56Var4 = p56Var.f;
                            int i10 = s56.g2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * kq7.w1(s56Var4.a).r4.J3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            r56 r56Var = (r56) pp9Var.a;
            an.r(r56Var.x);
            r56Var.y = false;
            qsd.X(r56Var.getTextView(), ord.v6, null);
            r56Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.k1;
            if (tL_chatInviteExported4.revoked) {
                r56Var.setText(qo6.M0(2131748540, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    r56Var.setText(qo6.M0(2131748541, null));
                    return;
                } else {
                    r56Var.setText(qo6.M0(2131748542, null));
                    qsd.X(r56Var.getTextView(), ord.j7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                r56Var.setFixedSize(-1);
                r56Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            s56 s56Var5 = this.c;
            long j2 = (s56Var5.b2 * 1000) + currentTimeMillis;
            long j3 = s56Var5.k1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                r56Var.setText(qo6.a0("LinkExpiresIn", null, 2131748555, qo6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            r56Var.y = true;
            u04 u04Var = r56Var.x;
            an.r(u04Var);
            if (r56Var.y) {
                an.i3(u04Var, 500L);
            }
            r56Var.setText(qo6.a0("LinkExpiresInTime", null, 2131748554, str5));
            return;
        }
        q56 q56Var = (q56) pp9Var.a;
        s56 s56Var6 = this.c;
        if (i == s56Var6.q1) {
            j = s56Var6.k1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = s56Var6.v1;
            ArrayList arrayList = s56Var6.W1;
            int i14 = s56Var6.y1;
            if (i14 != -1 && i >= i14) {
                arrayList = s56Var6.X1;
                i13 = i14;
            }
            int i15 = s56Var6.H1;
            if (i15 != -1 && i >= i15) {
                arrayList = s56Var6.Y1;
                i13 = i15;
            }
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) arrayList.get(i - i13);
            j = tL_chatInviteImporter2.user_id;
            tL_chatInviteImporter = tL_chatInviteImporter2;
        }
        TLRPC.User user2 = (TLRPC.User) this.c.l1.get(Long.valueOf(j));
        TLRPC.ChatFull chatFull = this.c.m1;
        if (chatFull != null && chatFull.participants != null) {
            for (int i16 = 0; i16 < this.c.m1.participants.participants.size(); i16++) {
                if (this.c.m1.participants.participants.get(i16).user_id == j) {
                    chatParticipant = this.c.m1.participants.participants.get(i16);
                    break;
                }
            }
        }
        chatParticipant = null;
        s56 s56Var7 = this.c;
        if (i == s56Var7.q1) {
            user2 = (TLRPC.User) s56Var7.l1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = kq7.w1(this.c.a).b2(Long.valueOf(this.c.k1.admin_id));
            }
            if (user2 != null) {
                str = qo6.s(this.c.k1.date, false);
                user = user2;
                if (i != this.c.q1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = qo6.M0(2131752356, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = qo6.M0(2131752457, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == mfe.h(this.c.a).e();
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
                                str7 = qo6.M0(2131752356, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = qo6.M0(2131752457, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == mfe.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    q56Var.a(str2, z2, z3, !zfe.D(user) && yg2.h(kq7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new i56(this, user, str2, z2, z3, z, (byte) 0));
                    q56Var.d(user, null, str, false);
                    s56Var = this.c;
                    if (i == s56Var.q1 || (i9cVar = s56Var.k1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = q56Var.g0;
                    TextView textView5 = q56Var.f0;
                    SpannableStringBuilder j1 = wib.j1(false, "⭐️" + i9cVar.amount, 0.7f, null);
                    int i18 = i9cVar.period;
                    String M0 = i18 == 2592000 ? qo6.M0(2131744509, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(j1);
                    textView4.setText(M0);
                    q56Var.h((int) Math.max(ns5.h(j1, textView5.getPaint()), ns5.h(M0, textView4.getPaint())), true);
                    q56Var.c.l(qo6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                q56Var.a(str2, z2, z3, !zfe.D(user) && yg2.h(kq7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new i56(this, user, str2, z2, z3, z, (byte) 0));
                q56Var.d(user, null, str, false);
                s56Var = this.c;
                if (i == s56Var.q1) {
                    return;
                } else {
                    return;
                }
            }
        }
        user = user2;
        str = null;
        if (i != this.c.q1) {
        }
        str2 = null;
        z = false;
        z2 = false;
        z3 = false;
        q56Var.a(str2, z2, z3, !zfe.D(user) && yg2.h(kq7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new i56(this, user, str2, z2, z3, z, (byte) 0));
        q56Var.d(user, null, str, false);
        s56Var = this.c;
        if (i == s56Var.q1) {
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        s56 s56Var = this.c;
        switch (i) {
            case 1:
                view2 = new q56(context);
                break;
            case 2:
                int i2 = ord.U6;
                View ivaVar = new iva(context, ord.v0(null, i2, false), 0);
                qsd.h(i2, null, ivaVar);
                view2 = ivaVar;
                break;
            case 3:
                j56 j56Var = new j56(this, context, s56Var.N1, s56Var, s56Var.a2);
                j56Var.setDelegate(new m56(this));
                j56Var.setLayoutParams(new bp9(-1, -2));
                view2 = j56Var;
                break;
            case 4:
                view2 = new r56(s56Var, context);
                break;
            case 5:
                it4 it4Var = new it4(context, null);
                it4Var.setIsSingleCell(true);
                it4Var.setViewType(10);
                it4Var.x = false;
                it4Var.setPaddingLeft(an.M(10.0f));
                view = it4Var;
                view2 = view;
                break;
            case 6:
                view = new ga2(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new iva(context, (de9) null);
                break;
            case 8:
                o56 o56Var = new o56(context);
                TextView textView = new TextView(context);
                o56Var.a = textView;
                textView.setTextSize(1, 14.0f);
                qsd.X(textView, ord.s6, null);
                textView.setGravity(1);
                o56Var.addView(textView, tzg.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = o56Var;
                break;
            case 9:
                view2 = new p56(s56Var, context);
                break;
            default:
                view2 = new mh5(context, s56Var.K0);
                break;
        }
        return qz6.h(view2, view2, -1, -2);
    }
}
