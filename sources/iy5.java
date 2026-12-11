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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class iy5 extends xe9 {
    public final /* synthetic */ ny5 c;

    public iy5(ny5 ny5Var) {
        this.c = ny5Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int b = zf9Var.b();
        ny5 ny5Var = this.c;
        if (b == ny5Var.n1) {
            return ny5Var.h1.admin_id != djc.h(ny5Var.a).n;
        }
        if (b < ny5Var.s1 || b >= ny5Var.t1) {
            return b >= ny5Var.E1 && b < ny5Var.F1;
        }
        return true;
    }

    @Override // df9
    public final int b() {
        return this.c.I1;
    }

    @Override // df9
    public final int d(int i) {
        ny5 ny5Var = this.c;
        if (i == ny5Var.m1 || i == ny5Var.D1 || i == ny5Var.r1 || i == ny5Var.k1) {
            return 0;
        }
        if (i == ny5Var.n1) {
            return 1;
        }
        if (i >= ny5Var.E1 && i < ny5Var.F1) {
            return 1;
        }
        if (i >= ny5Var.s1 && i < ny5Var.t1) {
            return 1;
        }
        if (i == ny5Var.o1 || i == ny5Var.p1) {
            return 2;
        }
        if (i == ny5Var.x1) {
            return 3;
        }
        if (i == ny5Var.y1) {
            return 4;
        }
        if (i == ny5Var.z1) {
            return 5;
        }
        if (i == 0 || i == ny5Var.A1 || i == ny5Var.B1) {
            return 6;
        }
        if (i == ny5Var.q1) {
            return 7;
        }
        if (i == ny5Var.C1) {
            return 8;
        }
        return i == ny5Var.l1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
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
        ny5 ny5Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = zf9Var.f;
        if (i4 == 0) {
            ab5 ab5Var = (ab5) zf9Var.a;
            ny5 ny5Var2 = this.c;
            if (i == ny5Var2.m1) {
                ab5Var.setText(jh6.M0(2131748645, null));
                ab5Var.setRightText(null);
                return;
            }
            if (i == ny5Var2.k1) {
                ab5Var.setText(jh6.M0(2131748620, null));
                ab5Var.setRightText(null);
                return;
            }
            if (i != ny5Var2.r1) {
                if (i == ny5Var2.u1) {
                    ab5Var.setText(jh6.G(ny5Var2.h1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    ab5Var.setRightText(null);
                    return;
                } else {
                    if (i == ny5Var2.D1) {
                        ab5Var.setText(jh6.G(ny5Var2.h1.requested, "JoinRequests", new Object[0]));
                        ab5Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = ny5Var2.h1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                ab5Var.setText(jh6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                ab5Var.setText(jh6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747849 : 2131747847, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.h1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                ab5Var.setRightText(null);
                return;
            } else {
                ab5Var.setRightText(jh6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                bb6 bb6Var = (bb6) zf9Var.a;
                bb6Var.e(0, null, false);
                bb6Var.setLink(this.c.h1.link);
                bb6Var.setRevoke(this.c.h1.revoked);
                bb6Var.setPermanent(this.c.h1.permanent);
                bb6Var.setCanEdit(this.c.a2);
                bb6Var.b(!this.c.a2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    jy5 jy5Var = (jy5) zf9Var.a;
                    int i6 = this.c.h1.usage_limit;
                    if (i6 <= 0) {
                        jy5Var.a.setVisibility(8);
                        return;
                    } else {
                        jy5Var.a.setText(jh6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        jy5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    ky5 ky5Var = (ky5) zf9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.h1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    ky5Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            ky5Var.b.setText(t7b.c1(false, jh6.a0(null, null, 2131748619, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? gp9.k(i7, " x ") : ""), 0.8f, null));
                            TextView textView = ky5Var.c;
                            if (i7 == 0) {
                                a0 = jh6.M0(2131747847, null);
                            } else {
                                mj0 h = mj0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                ny5 ny5Var3 = ky5Var.f;
                                int i9 = ny5.d2;
                                a0 = jh6.a0(null, null, 2131748618, h.e((long) (d * li7.s1(ny5Var3.a).n4.C3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = ky5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(t7b.c1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? gp9.k(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = ky5Var.c;
                        if (i7 == 0) {
                            format = jh6.M0(2131747847, null);
                        } else {
                            mj0 h2 = mj0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            ny5 ny5Var4 = ky5Var.f;
                            int i10 = ny5.d2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * li7.s1(ny5Var4.a).n4.C3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            my5 my5Var = (my5) zf9Var.a;
            am.r(my5Var.x);
            my5Var.y = false;
            hxb.X(my5Var.getTextView(), jwb.B6, null);
            my5Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.h1;
            if (tL_chatInviteExported4.revoked) {
                my5Var.setText(jh6.M0(2131748628, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    my5Var.setText(jh6.M0(2131748629, null));
                    return;
                } else {
                    my5Var.setText(jh6.M0(2131748630, null));
                    hxb.X(my5Var.getTextView(), jwb.p7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                my5Var.setFixedSize(-1);
                my5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            ny5 ny5Var5 = this.c;
            long j2 = (ny5Var5.Y1 * 1000) + currentTimeMillis;
            long j3 = ny5Var5.h1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                my5Var.setText(jh6.a0("LinkExpiresIn", null, 2131748643, jh6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            my5Var.y = true;
            ow3 ow3Var = my5Var.x;
            am.r(ow3Var);
            if (my5Var.y) {
                am.g3(ow3Var, 500L);
            }
            my5Var.setText(jh6.a0("LinkExpiresInTime", null, 2131748642, str5));
            return;
        }
        ly5 ly5Var = (ly5) zf9Var.a;
        ny5 ny5Var6 = this.c;
        if (i == ny5Var6.n1) {
            j = ny5Var6.h1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = ny5Var6.s1;
            ArrayList arrayList = ny5Var6.T1;
            int i14 = ny5Var6.v1;
            if (i14 != -1 && i >= i14) {
                arrayList = ny5Var6.U1;
                i13 = i14;
            }
            int i15 = ny5Var6.E1;
            if (i15 != -1 && i >= i15) {
                arrayList = ny5Var6.V1;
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
        ny5 ny5Var7 = this.c;
        if (i == ny5Var7.n1) {
            user2 = (TLRPC.User) ny5Var7.i1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = li7.s1(this.c.a).X1(Long.valueOf(this.c.h1.admin_id));
            }
            if (user2 != null) {
                str = jh6.s(this.c.h1.date, false);
                user = user2;
                if (i != this.c.n1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = jh6.M0(2131752391, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = jh6.M0(2131752489, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == djc.h(this.c.a).e();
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
                                str7 = jh6.M0(2131752391, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = jh6.M0(2131752489, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == djc.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    ly5Var.a(str2, z2, z3, !rjc.D(user) && ve2.h(li7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new dy5(this, user, str2, z2, z3, z, (byte) 0));
                    ly5Var.d(user, null, str, false);
                    ny5Var = this.c;
                    if (i == ny5Var.n1 || (tL_starsSubscriptionPricing = ny5Var.h1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = ly5Var.d0;
                    TextView textView5 = ly5Var.c0;
                    SpannableStringBuilder c1 = t7b.c1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? jh6.M0(2131744632, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(c1);
                    textView4.setText(M0);
                    ly5Var.h((int) Math.max(xl5.h(c1, textView5.getPaint()), xl5.h(M0, textView4.getPaint())), true);
                    ly5Var.c.l(jh6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                ly5Var.a(str2, z2, z3, !rjc.D(user) && ve2.h(li7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new dy5(this, user, str2, z2, z3, z, (byte) 0));
                ly5Var.d(user, null, str, false);
                ny5Var = this.c;
                if (i == ny5Var.n1) {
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
        ly5Var.a(str2, z2, z3, !rjc.D(user) && ve2.h(li7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new dy5(this, user, str2, z2, z3, z, (byte) 0));
        ly5Var.d(user, null, str, false);
        ny5Var = this.c;
        if (i == ny5Var.n1) {
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        ny5 ny5Var = this.c;
        switch (i) {
            case 1:
                view2 = new ly5(context);
                break;
            case 2:
                int i2 = jwb.a7;
                View mkaVar = new mka(context, jwb.x0(null, i2, false), 0);
                hxb.h(i2, null, mkaVar);
                view2 = mkaVar;
                break;
            case 3:
                ey5 ey5Var = new ey5(this, context, ny5Var.K1, ny5Var, ny5Var.X1);
                ey5Var.setDelegate(new hy5(this));
                ey5Var.setLayoutParams(new lf9(-1, -2));
                view2 = ey5Var;
                break;
            case 4:
                view2 = new my5(ny5Var, context);
                break;
            case 5:
                ao4 ao4Var = new ao4(context, null);
                ao4Var.setIsSingleCell(true);
                ao4Var.setViewType(10);
                ao4Var.x = false;
                ao4Var.setPaddingLeft(am.M(10.0f));
                view = ao4Var;
                view2 = view;
                break;
            case 6:
                view = new n82(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new mka(context, (gp9) null);
                break;
            case 8:
                jy5 jy5Var = new jy5(context);
                TextView textView = new TextView(context);
                jy5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                hxb.X(textView, jwb.y6, null);
                textView.setGravity(1);
                jy5Var.addView(textView, b1f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = jy5Var;
                break;
            case 9:
                view2 = new ky5(ny5Var, context);
                break;
            default:
                view2 = new ab5(context, ny5Var.H0);
                break;
        }
        return xz6.h(view2, view2, -1, -2);
    }
}
