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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gx5 extends be9 {
    public final /* synthetic */ lx5 c;

    public gx5(lx5 lx5Var) {
        this.c = lx5Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int b = ef9Var.b();
        lx5 lx5Var = this.c;
        if (b == lx5Var.n1) {
            return lx5Var.h1.admin_id != uic.h(lx5Var.a).n;
        }
        if (b < lx5Var.s1 || b >= lx5Var.t1) {
            return b >= lx5Var.E1 && b < lx5Var.F1;
        }
        return true;
    }

    @Override // ie9
    public final int b() {
        return this.c.I1;
    }

    @Override // ie9
    public final int d(int i) {
        lx5 lx5Var = this.c;
        if (i == lx5Var.m1 || i == lx5Var.D1 || i == lx5Var.r1 || i == lx5Var.k1) {
            return 0;
        }
        if (i == lx5Var.n1) {
            return 1;
        }
        if (i >= lx5Var.E1 && i < lx5Var.F1) {
            return 1;
        }
        if (i >= lx5Var.s1 && i < lx5Var.t1) {
            return 1;
        }
        if (i == lx5Var.o1 || i == lx5Var.p1) {
            return 2;
        }
        if (i == lx5Var.x1) {
            return 3;
        }
        if (i == lx5Var.y1) {
            return 4;
        }
        if (i == lx5Var.z1) {
            return 5;
        }
        if (i == 0 || i == lx5Var.A1 || i == lx5Var.B1) {
            return 6;
        }
        if (i == lx5Var.q1) {
            return 7;
        }
        if (i == lx5Var.C1) {
            return 8;
        }
        return i == lx5Var.l1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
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
        lx5 lx5Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = ef9Var.f;
        if (i4 == 0) {
            w95 w95Var = (w95) ef9Var.a;
            lx5 lx5Var2 = this.c;
            if (i == lx5Var2.m1) {
                w95Var.setText(fg6.M0(2131748662, null));
                w95Var.setRightText(null);
                return;
            }
            if (i == lx5Var2.k1) {
                w95Var.setText(fg6.M0(2131748637, null));
                w95Var.setRightText(null);
                return;
            }
            if (i != lx5Var2.r1) {
                if (i == lx5Var2.u1) {
                    w95Var.setText(fg6.G(lx5Var2.h1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    w95Var.setRightText(null);
                    return;
                } else {
                    if (i == lx5Var2.D1) {
                        w95Var.setText(fg6.G(lx5Var2.h1.requested, "JoinRequests", new Object[0]));
                        w95Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = lx5Var2.h1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                w95Var.setText(fg6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                w95Var.setText(fg6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747866 : 2131747864, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.h1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                w95Var.setRightText(null);
                return;
            } else {
                w95Var.setRightText(fg6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                w96 w96Var = (w96) ef9Var.a;
                w96Var.d(0, null, false);
                w96Var.setLink(this.c.h1.link);
                w96Var.setRevoke(this.c.h1.revoked);
                w96Var.setPermanent(this.c.h1.permanent);
                w96Var.setCanEdit(this.c.a2);
                w96Var.b(!this.c.a2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    hx5 hx5Var = (hx5) ef9Var.a;
                    int i6 = this.c.h1.usage_limit;
                    if (i6 <= 0) {
                        hx5Var.a.setVisibility(8);
                        return;
                    } else {
                        hx5Var.a.setText(fg6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        hx5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    ix5 ix5Var = (ix5) ef9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.h1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    ix5Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            ix5Var.b.setText(c7b.b1(false, fg6.a0(null, null, 2131748636, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? to9.k(i7, " x ") : ""), 0.8f, null));
                            TextView textView = ix5Var.c;
                            if (i7 == 0) {
                                a0 = fg6.M0(2131747864, null);
                            } else {
                                gj0 h = gj0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                lx5 lx5Var3 = ix5Var.f;
                                int i9 = lx5.d2;
                                a0 = fg6.a0(null, null, 2131748635, h.e((long) (d * qh7.s1(lx5Var3.a).n4.D3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = ix5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(c7b.b1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? to9.k(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = ix5Var.c;
                        if (i7 == 0) {
                            format = fg6.M0(2131747864, null);
                        } else {
                            gj0 h2 = gj0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            lx5 lx5Var4 = ix5Var.f;
                            int i10 = lx5.d2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * qh7.s1(lx5Var4.a).n4.D3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            kx5 kx5Var = (kx5) ef9Var.a;
            ul.r(kx5Var.x);
            kx5Var.y = false;
            qwb.X(kx5Var.getTextView(), svb.B6, null);
            kx5Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.h1;
            if (tL_chatInviteExported4.revoked) {
                kx5Var.setText(fg6.M0(2131748645, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    kx5Var.setText(fg6.M0(2131748646, null));
                    return;
                } else {
                    kx5Var.setText(fg6.M0(2131748647, null));
                    qwb.X(kx5Var.getTextView(), svb.p7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                kx5Var.setFixedSize(-1);
                kx5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            lx5 lx5Var5 = this.c;
            long j2 = (lx5Var5.Y1 * 1000) + currentTimeMillis;
            long j3 = lx5Var5.h1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                kx5Var.setText(fg6.a0("LinkExpiresIn", null, 2131748660, fg6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            kx5Var.y = true;
            lw3 lw3Var = kx5Var.x;
            ul.r(lw3Var);
            if (kx5Var.y) {
                ul.f3(lw3Var, 500L);
            }
            kx5Var.setText(fg6.a0("LinkExpiresInTime", null, 2131748659, str5));
            return;
        }
        jx5 jx5Var = (jx5) ef9Var.a;
        lx5 lx5Var6 = this.c;
        if (i == lx5Var6.n1) {
            j = lx5Var6.h1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = lx5Var6.s1;
            ArrayList arrayList = lx5Var6.T1;
            int i14 = lx5Var6.v1;
            if (i14 != -1 && i >= i14) {
                arrayList = lx5Var6.U1;
                i13 = i14;
            }
            int i15 = lx5Var6.E1;
            if (i15 != -1 && i >= i15) {
                arrayList = lx5Var6.V1;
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
        lx5 lx5Var7 = this.c;
        if (i == lx5Var7.n1) {
            user2 = (TLRPC.User) lx5Var7.i1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = qh7.s1(this.c.a).X1(Long.valueOf(this.c.h1.admin_id));
            }
            if (user2 != null) {
                str = fg6.s(this.c.h1.date, false);
                user = user2;
                if (i != this.c.n1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = fg6.M0(2131752390, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = fg6.M0(2131752488, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == uic.h(this.c.a).e();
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
                                str7 = fg6.M0(2131752390, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = fg6.M0(2131752488, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == uic.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    jx5Var.a(str2, z2, z3, !ijc.D(user) && se2.h(qh7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new ax5(this, user, str2, z2, z3, z, (byte) 0));
                    jx5Var.d(user, null, str, false);
                    lx5Var = this.c;
                    if (i == lx5Var.n1 || (tL_starsSubscriptionPricing = lx5Var.h1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = jx5Var.d0;
                    TextView textView5 = jx5Var.c0;
                    SpannableStringBuilder b1 = c7b.b1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? fg6.M0(2131744655, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(b1);
                    textView4.setText(M0);
                    jx5Var.h((int) Math.max(uk5.h(b1, textView5.getPaint()), uk5.h(M0, textView4.getPaint())), true);
                    jx5Var.c.l(fg6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                jx5Var.a(str2, z2, z3, !ijc.D(user) && se2.h(qh7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new ax5(this, user, str2, z2, z3, z, (byte) 0));
                jx5Var.d(user, null, str, false);
                lx5Var = this.c;
                if (i == lx5Var.n1) {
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
        jx5Var.a(str2, z2, z3, !ijc.D(user) && se2.h(qh7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new ax5(this, user, str2, z2, z3, z, (byte) 0));
        jx5Var.d(user, null, str, false);
        lx5Var = this.c;
        if (i == lx5Var.n1) {
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        lx5 lx5Var = this.c;
        switch (i) {
            case 1:
                view2 = new jx5(context);
                break;
            case 2:
                int i2 = svb.a7;
                View xjaVar = new xja(context, svb.x0(null, i2, false), 0);
                qwb.h(i2, null, xjaVar);
                view2 = xjaVar;
                break;
            case 3:
                bx5 bx5Var = new bx5(this, context, lx5Var.K1, lx5Var, lx5Var.X1);
                bx5Var.setDelegate(new fx5(this));
                bx5Var.setLayoutParams(new qe9(-1, -2));
                view2 = bx5Var;
                break;
            case 4:
                view2 = new kx5(lx5Var, context);
                break;
            case 5:
                wn4 wn4Var = new wn4(context, null);
                wn4Var.setIsSingleCell(true);
                wn4Var.setViewType(10);
                wn4Var.x = false;
                wn4Var.setPaddingLeft(ul.M(10.0f));
                view = wn4Var;
                view2 = view;
                break;
            case 6:
                view = new m82(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new xja(context, (to9) null);
                break;
            case 8:
                hx5 hx5Var = new hx5(context);
                TextView textView = new TextView(context);
                hx5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                qwb.X(textView, svb.y6, null);
                textView.setGravity(1);
                hx5Var.addView(textView, n0f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = hx5Var;
                break;
            case 9:
                view2 = new ix5(lx5Var, context);
                break;
            default:
                view2 = new w95(context, lx5Var.H0);
                break;
        }
        return ez6.h(view2, view2, -1, -2);
    }
}
