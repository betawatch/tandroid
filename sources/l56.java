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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l56 extends on9 {
    public final /* synthetic */ q56 c;

    public l56(q56 q56Var) {
        this.c = q56Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int b = qo9Var.b();
        q56 q56Var = this.c;
        if (b == q56Var.q1) {
            return q56Var.k1.admin_id != aee.h(q56Var.a).n;
        }
        if (b < q56Var.v1 || b >= q56Var.w1) {
            return b >= q56Var.H1 && b < q56Var.I1;
        }
        return true;
    }

    @Override // un9
    public final int b() {
        return this.c.L1;
    }

    @Override // un9
    public final int d(int i) {
        q56 q56Var = this.c;
        if (i == q56Var.p1 || i == q56Var.G1 || i == q56Var.u1 || i == q56Var.n1) {
            return 0;
        }
        if (i == q56Var.q1) {
            return 1;
        }
        if (i >= q56Var.H1 && i < q56Var.I1) {
            return 1;
        }
        if (i >= q56Var.v1 && i < q56Var.w1) {
            return 1;
        }
        if (i == q56Var.r1 || i == q56Var.s1) {
            return 2;
        }
        if (i == q56Var.A1) {
            return 3;
        }
        if (i == q56Var.B1) {
            return 4;
        }
        if (i == q56Var.C1) {
            return 5;
        }
        if (i == 0 || i == q56Var.D1 || i == q56Var.E1) {
            return 6;
        }
        if (i == q56Var.t1) {
            return 7;
        }
        if (i == q56Var.F1) {
            return 8;
        }
        return i == q56Var.o1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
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
        q56 q56Var;
        a8c a8cVar;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = qo9Var.f;
        if (i4 == 0) {
            kh5 kh5Var = (kh5) qo9Var.a;
            q56 q56Var2 = this.c;
            if (i == q56Var2.p1) {
                kh5Var.setText(oo6.M0(2131748557, null));
                kh5Var.setRightText(null);
                return;
            }
            if (i == q56Var2.n1) {
                kh5Var.setText(oo6.M0(2131748532, null));
                kh5Var.setRightText(null);
                return;
            }
            if (i != q56Var2.u1) {
                if (i == q56Var2.x1) {
                    kh5Var.setText(oo6.G(q56Var2.k1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    kh5Var.setRightText(null);
                    return;
                } else {
                    if (i == q56Var2.G1) {
                        kh5Var.setText(oo6.G(q56Var2.k1.requested, "JoinRequests", new Object[0]));
                        kh5Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = q56Var2.k1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                kh5Var.setText(oo6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                kh5Var.setText(oo6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747756 : 2131747754, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.k1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                kh5Var.setRightText(null);
                return;
            } else {
                kh5Var.setRightText(oo6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                hi6 hi6Var = (hi6) qo9Var.a;
                hi6Var.e(0, null, false);
                hi6Var.setLink(this.c.k1.link);
                hi6Var.setRevoke(this.c.k1.revoked);
                hi6Var.setPermanent(this.c.k1.permanent);
                hi6Var.setCanEdit(this.c.d2);
                hi6Var.b(!this.c.d2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    m56 m56Var = (m56) qo9Var.a;
                    int i6 = this.c.k1.usage_limit;
                    if (i6 <= 0) {
                        m56Var.a.setVisibility(8);
                        return;
                    } else {
                        m56Var.a.setText(oo6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        m56Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    n56 n56Var = (n56) qo9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.k1;
                    a8c a8cVar2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    n56Var.getClass();
                    if (a8cVar2 != null) {
                        int i8 = a8cVar2.period;
                        if (i8 == 2592000) {
                            n56Var.b.setText(xhb.j1(false, oo6.a0(null, null, 2131748531, Long.valueOf(a8cVar2.amount)).concat(i7 > 0 ? uwb.i(i7, " x ") : ""), 0.8f, null));
                            TextView textView = n56Var.c;
                            if (i7 == 0) {
                                a0 = oo6.M0(2131747754, null);
                            } else {
                                vk0 h = vk0.h();
                                double d = a8cVar2.amount / 1000.0d;
                                q56 q56Var3 = n56Var.f;
                                int i9 = q56.g2;
                                a0 = oo6.a0(null, null, 2131748530, h.e((long) (d * wp7.w1(q56Var3.a).r4.I3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = n56Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(xhb.j1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(a8cVar2.amount), str4).concat(i7 > 0 ? uwb.i(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = n56Var.c;
                        if (i7 == 0) {
                            format = oo6.M0(2131747754, null);
                        } else {
                            vk0 h2 = vk0.h();
                            double d2 = a8cVar2.amount / 1000.0d;
                            q56 q56Var4 = n56Var.f;
                            int i10 = q56.g2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * wp7.w1(q56Var4.a).r4.I3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            p56 p56Var = (p56) qo9Var.a;
            an.r(p56Var.x);
            p56Var.y = false;
            hrd.X(p56Var.getTextView(), fqd.v6, null);
            p56Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.k1;
            if (tL_chatInviteExported4.revoked) {
                p56Var.setText(oo6.M0(2131748540, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    p56Var.setText(oo6.M0(2131748541, null));
                    return;
                } else {
                    p56Var.setText(oo6.M0(2131748542, null));
                    hrd.X(p56Var.getTextView(), fqd.j7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                p56Var.setFixedSize(-1);
                p56Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            q56 q56Var5 = this.c;
            long j2 = (q56Var5.b2 * 1000) + currentTimeMillis;
            long j3 = q56Var5.k1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                p56Var.setText(oo6.a0("LinkExpiresIn", null, 2131748555, oo6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            p56Var.y = true;
            t04 t04Var = p56Var.x;
            an.r(t04Var);
            if (p56Var.y) {
                an.i3(t04Var, 500L);
            }
            p56Var.setText(oo6.a0("LinkExpiresInTime", null, 2131748554, str5));
            return;
        }
        o56 o56Var = (o56) qo9Var.a;
        q56 q56Var6 = this.c;
        if (i == q56Var6.q1) {
            j = q56Var6.k1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = q56Var6.v1;
            ArrayList arrayList = q56Var6.W1;
            int i14 = q56Var6.y1;
            if (i14 != -1 && i >= i14) {
                arrayList = q56Var6.X1;
                i13 = i14;
            }
            int i15 = q56Var6.H1;
            if (i15 != -1 && i >= i15) {
                arrayList = q56Var6.Y1;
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
        q56 q56Var7 = this.c;
        if (i == q56Var7.q1) {
            user2 = (TLRPC.User) q56Var7.l1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = wp7.w1(this.c.a).b2(Long.valueOf(this.c.k1.admin_id));
            }
            if (user2 != null) {
                str = oo6.s(this.c.k1.date, false);
                user = user2;
                if (i != this.c.q1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = oo6.M0(2131752356, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = oo6.M0(2131752457, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == aee.h(this.c.a).e();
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
                                str7 = oo6.M0(2131752356, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = oo6.M0(2131752457, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == aee.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    o56Var.a(str2, z2, z3, !nee.D(user) && xg2.h(wp7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new g56(this, user, str2, z2, z3, z, (byte) 0));
                    o56Var.d(user, null, str, false);
                    q56Var = this.c;
                    if (i == q56Var.q1 || (a8cVar = q56Var.k1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = o56Var.g0;
                    TextView textView5 = o56Var.f0;
                    SpannableStringBuilder j1 = xhb.j1(false, "⭐️" + a8cVar.amount, 0.7f, null);
                    int i18 = a8cVar.period;
                    String M0 = i18 == 2592000 ? oo6.M0(2131744509, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(j1);
                    textView4.setText(M0);
                    o56Var.h((int) Math.max(ls5.h(j1, textView5.getPaint()), ls5.h(M0, textView4.getPaint())), true);
                    o56Var.c.l(oo6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                o56Var.a(str2, z2, z3, !nee.D(user) && xg2.h(wp7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new g56(this, user, str2, z2, z3, z, (byte) 0));
                o56Var.d(user, null, str, false);
                q56Var = this.c;
                if (i == q56Var.q1) {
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
        o56Var.a(str2, z2, z3, !nee.D(user) && xg2.h(wp7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new g56(this, user, str2, z2, z3, z, (byte) 0));
        o56Var.d(user, null, str, false);
        q56Var = this.c;
        if (i == q56Var.q1) {
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        q56 q56Var = this.c;
        switch (i) {
            case 1:
                view2 = new o56(context);
                break;
            case 2:
                int i2 = fqd.U6;
                View iuaVar = new iua(context, fqd.v0(null, i2, false), 0);
                hrd.h(i2, null, iuaVar);
                view2 = iuaVar;
                break;
            case 3:
                h56 h56Var = new h56(this, context, q56Var.N1, q56Var, q56Var.a2);
                h56Var.setDelegate(new k56(this));
                h56Var.setLayoutParams(new co9(-1, -2));
                view2 = h56Var;
                break;
            case 4:
                view2 = new p56(q56Var, context);
                break;
            case 5:
                ht4 ht4Var = new ht4(context, null);
                ht4Var.setIsSingleCell(true);
                ht4Var.setViewType(10);
                ht4Var.x = false;
                ht4Var.setPaddingLeft(an.M(10.0f));
                view = ht4Var;
                view2 = view;
                break;
            case 6:
                view = new fa2(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new iua(context, (dd9) null);
                break;
            case 8:
                m56 m56Var = new m56(context);
                TextView textView = new TextView(context);
                m56Var.a = textView;
                textView.setTextSize(1, 14.0f);
                hrd.X(textView, fqd.s6, null);
                textView.setGravity(1);
                m56Var.addView(textView, hyg.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = m56Var;
                break;
            case 9:
                view2 = new n56(q56Var, context);
                break;
            default:
                view2 = new kh5(context, q56Var.K0);
                break;
        }
        return cz6.h(view2, view2, -1, -2);
    }
}
