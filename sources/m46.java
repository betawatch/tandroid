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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m46 extends an9 {
    public final /* synthetic */ r46 c;

    public m46(r46 r46Var) {
        this.c = r46Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int b = co9Var.b();
        r46 r46Var = this.c;
        if (b == r46Var.q1) {
            return r46Var.k1.admin_id != ztc.h(r46Var.a).n;
        }
        if (b < r46Var.v1 || b >= r46Var.w1) {
            return b >= r46Var.H1 && b < r46Var.I1;
        }
        return true;
    }

    @Override // gn9
    public final int b() {
        return this.c.L1;
    }

    @Override // gn9
    public final int d(int i) {
        r46 r46Var = this.c;
        if (i == r46Var.p1 || i == r46Var.G1 || i == r46Var.u1 || i == r46Var.n1) {
            return 0;
        }
        if (i == r46Var.q1) {
            return 1;
        }
        if (i >= r46Var.H1 && i < r46Var.I1) {
            return 1;
        }
        if (i >= r46Var.v1 && i < r46Var.w1) {
            return 1;
        }
        if (i == r46Var.r1 || i == r46Var.s1) {
            return 2;
        }
        if (i == r46Var.A1) {
            return 3;
        }
        if (i == r46Var.B1) {
            return 4;
        }
        if (i == r46Var.C1) {
            return 5;
        }
        if (i == 0 || i == r46Var.D1 || i == r46Var.E1) {
            return 6;
        }
        if (i == r46Var.t1) {
            return 7;
        }
        if (i == r46Var.F1) {
            return 8;
        }
        return i == r46Var.o1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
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
        r46 r46Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = co9Var.f;
        if (i4 == 0) {
            og5 og5Var = (og5) co9Var.a;
            r46 r46Var2 = this.c;
            if (i == r46Var2.p1) {
                og5Var.setText(on6.M0(2131748600, null));
                og5Var.setRightText(null);
                return;
            }
            if (i == r46Var2.n1) {
                og5Var.setText(on6.M0(2131748575, null));
                og5Var.setRightText(null);
                return;
            }
            if (i != r46Var2.u1) {
                if (i == r46Var2.x1) {
                    og5Var.setText(on6.G(r46Var2.k1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    og5Var.setRightText(null);
                    return;
                } else {
                    if (i == r46Var2.G1) {
                        og5Var.setText(on6.G(r46Var2.k1.requested, "JoinRequests", new Object[0]));
                        og5Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = r46Var2.k1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                og5Var.setText(on6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                og5Var.setText(on6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747797 : 2131747795, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.k1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                og5Var.setRightText(null);
                return;
            } else {
                og5Var.setRightText(on6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                gh6 gh6Var = (gh6) co9Var.a;
                gh6Var.e(0, null, false);
                gh6Var.setLink(this.c.k1.link);
                gh6Var.setRevoke(this.c.k1.revoked);
                gh6Var.setPermanent(this.c.k1.permanent);
                gh6Var.setCanEdit(this.c.d2);
                gh6Var.b(!this.c.d2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    n46 n46Var = (n46) co9Var.a;
                    int i6 = this.c.k1.usage_limit;
                    if (i6 <= 0) {
                        n46Var.a.setVisibility(8);
                        return;
                    } else {
                        n46Var.a.setText(on6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        n46Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    o46 o46Var = (o46) co9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.k1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    o46Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            o46Var.b.setText(fhb.j1(false, on6.a0(null, null, 2131748574, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? le9.l(i7, " x ") : ""), 0.8f, null));
                            TextView textView = o46Var.c;
                            if (i7 == 0) {
                                a0 = on6.M0(2131747795, null);
                            } else {
                                yj0 h = yj0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                r46 r46Var3 = o46Var.f;
                                int i9 = r46.g2;
                                a0 = on6.a0(null, null, 2131748573, h.e((long) (d * ep7.s1(r46Var3.a).q4.C3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = o46Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(fhb.j1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? le9.l(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = o46Var.c;
                        if (i7 == 0) {
                            format = on6.M0(2131747795, null);
                        } else {
                            yj0 h2 = yj0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            r46 r46Var4 = o46Var.f;
                            int i10 = r46.g2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * ep7.s1(r46Var4.a).q4.C3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            q46 q46Var = (q46) co9Var.a;
            cm.r(q46Var.x);
            q46Var.y = false;
            m7c.X(q46Var.getTextView(), j6c.v6, null);
            q46Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.k1;
            if (tL_chatInviteExported4.revoked) {
                q46Var.setText(on6.M0(2131748583, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    q46Var.setText(on6.M0(2131748584, null));
                    return;
                } else {
                    q46Var.setText(on6.M0(2131748585, null));
                    m7c.X(q46Var.getTextView(), j6c.j7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                q46Var.setFixedSize(-1);
                q46Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            r46 r46Var5 = this.c;
            long j2 = (r46Var5.b2 * 1000) + currentTimeMillis;
            long j3 = r46Var5.k1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                q46Var.setText(on6.a0("LinkExpiresIn", null, 2131748598, on6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            q46Var.y = true;
            rz3 rz3Var = q46Var.x;
            cm.r(rz3Var);
            if (q46Var.y) {
                cm.g3(rz3Var, 500L);
            }
            q46Var.setText(on6.a0("LinkExpiresInTime", null, 2131748597, str5));
            return;
        }
        p46 p46Var = (p46) co9Var.a;
        r46 r46Var6 = this.c;
        if (i == r46Var6.q1) {
            j = r46Var6.k1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = r46Var6.v1;
            ArrayList arrayList = r46Var6.W1;
            int i14 = r46Var6.y1;
            if (i14 != -1 && i >= i14) {
                arrayList = r46Var6.X1;
                i13 = i14;
            }
            int i15 = r46Var6.H1;
            if (i15 != -1 && i >= i15) {
                arrayList = r46Var6.Y1;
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
        r46 r46Var7 = this.c;
        if (i == r46Var7.q1) {
            user2 = (TLRPC.User) r46Var7.l1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = ep7.s1(this.c.a).X1(Long.valueOf(this.c.k1.admin_id));
            }
            if (user2 != null) {
                str = on6.s(this.c.k1.date, false);
                user = user2;
                if (i != this.c.q1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = on6.M0(2131752391, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = on6.M0(2131752489, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == ztc.h(this.c.a).e();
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
                                str7 = on6.M0(2131752391, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = on6.M0(2131752489, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == ztc.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    p46Var.a(str2, z2, z3, !muc.D(user) && dg2.h(ep7.s1(this.c.a).M0(Long.valueOf(this.c.Z1))), new h46(this, user, str2, z2, z3, z, (byte) 0));
                    p46Var.d(user, null, str, false);
                    r46Var = this.c;
                    if (i == r46Var.q1 || (tL_starsSubscriptionPricing = r46Var.k1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = p46Var.g0;
                    TextView textView5 = p46Var.f0;
                    SpannableStringBuilder j1 = fhb.j1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? on6.M0(2131744580, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(j1);
                    textView4.setText(M0);
                    p46Var.h((int) Math.max(pr5.h(j1, textView5.getPaint()), pr5.h(M0, textView4.getPaint())), true);
                    p46Var.c.l(on6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                p46Var.a(str2, z2, z3, !muc.D(user) && dg2.h(ep7.s1(this.c.a).M0(Long.valueOf(this.c.Z1))), new h46(this, user, str2, z2, z3, z, (byte) 0));
                p46Var.d(user, null, str, false);
                r46Var = this.c;
                if (i == r46Var.q1) {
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
        p46Var.a(str2, z2, z3, !muc.D(user) && dg2.h(ep7.s1(this.c.a).M0(Long.valueOf(this.c.Z1))), new h46(this, user, str2, z2, z3, z, (byte) 0));
        p46Var.d(user, null, str, false);
        r46Var = this.c;
        if (i == r46Var.q1) {
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        r46 r46Var = this.c;
        switch (i) {
            case 1:
                view2 = new p46(context);
                break;
            case 2:
                int i2 = j6c.U6;
                View auaVar = new aua(context, j6c.v0(null, i2, false), 0);
                m7c.h(i2, null, auaVar);
                view2 = auaVar;
                break;
            case 3:
                i46 i46Var = new i46(this, context, r46Var.N1, r46Var, r46Var.a2);
                i46Var.setDelegate(new l46(this));
                i46Var.setLayoutParams(new on9(-1, -2));
                view2 = i46Var;
                break;
            case 4:
                view2 = new q46(r46Var, context);
                break;
            case 5:
                js4 js4Var = new js4(context, null);
                js4Var.setIsSingleCell(true);
                js4Var.setViewType(10);
                js4Var.x = false;
                js4Var.setPaddingLeft(cm.M(10.0f));
                view = js4Var;
                view2 = view;
                break;
            case 6:
                view = new q92(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new aua(context, (le9) null);
                break;
            case 8:
                n46 n46Var = new n46(context);
                TextView textView = new TextView(context);
                n46Var.a = textView;
                textView.setTextSize(1, 14.0f);
                m7c.X(textView, j6c.s6, null);
                textView.setGravity(1);
                n46Var.addView(textView, zdf.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = n46Var;
                break;
            case 9:
                view2 = new o46(r46Var, context);
                break;
            default:
                view2 = new og5(context, r46Var.K0);
                break;
        }
        return ny6.g(view2, view2, -1, -2);
    }
}
