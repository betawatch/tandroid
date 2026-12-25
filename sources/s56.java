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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s56 extends tn9 {
    public final /* synthetic */ x56 c;

    public s56(x56 x56Var) {
        this.c = x56Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int b = vo9Var.b();
        x56 x56Var = this.c;
        if (b == x56Var.q1) {
            return x56Var.k1.admin_id != yuc.h(x56Var.a).n;
        }
        if (b < x56Var.v1 || b >= x56Var.w1) {
            return b >= x56Var.H1 && b < x56Var.I1;
        }
        return true;
    }

    @Override // zn9
    public final int b() {
        return this.c.L1;
    }

    @Override // zn9
    public final int d(int i) {
        x56 x56Var = this.c;
        if (i == x56Var.p1 || i == x56Var.G1 || i == x56Var.u1 || i == x56Var.n1) {
            return 0;
        }
        if (i == x56Var.q1) {
            return 1;
        }
        if (i >= x56Var.H1 && i < x56Var.I1) {
            return 1;
        }
        if (i >= x56Var.v1 && i < x56Var.w1) {
            return 1;
        }
        if (i == x56Var.r1 || i == x56Var.s1) {
            return 2;
        }
        if (i == x56Var.A1) {
            return 3;
        }
        if (i == x56Var.B1) {
            return 4;
        }
        if (i == x56Var.C1) {
            return 5;
        }
        if (i == 0 || i == x56Var.D1 || i == x56Var.E1) {
            return 6;
        }
        if (i == x56Var.t1) {
            return 7;
        }
        if (i == x56Var.F1) {
            return 8;
        }
        return i == x56Var.o1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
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
        x56 x56Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = vo9Var.f;
        if (i4 == 0) {
            rh5 rh5Var = (rh5) vo9Var.a;
            x56 x56Var2 = this.c;
            if (i == x56Var2.p1) {
                rh5Var.setText(uo6.M0(2131748557, null));
                rh5Var.setRightText(null);
                return;
            }
            if (i == x56Var2.n1) {
                rh5Var.setText(uo6.M0(2131748532, null));
                rh5Var.setRightText(null);
                return;
            }
            if (i != x56Var2.u1) {
                if (i == x56Var2.x1) {
                    rh5Var.setText(uo6.G(x56Var2.k1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    rh5Var.setRightText(null);
                    return;
                } else {
                    if (i == x56Var2.G1) {
                        rh5Var.setText(uo6.G(x56Var2.k1.requested, "JoinRequests", new Object[0]));
                        rh5Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = x56Var2.k1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                rh5Var.setText(uo6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                rh5Var.setText(uo6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747756 : 2131747754, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.k1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                rh5Var.setRightText(null);
                return;
            } else {
                rh5Var.setRightText(uo6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                ni6 ni6Var = (ni6) vo9Var.a;
                ni6Var.e(0, null, false);
                ni6Var.setLink(this.c.k1.link);
                ni6Var.setRevoke(this.c.k1.revoked);
                ni6Var.setPermanent(this.c.k1.permanent);
                ni6Var.setCanEdit(this.c.d2);
                ni6Var.b(!this.c.d2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    t56 t56Var = (t56) vo9Var.a;
                    int i6 = this.c.k1.usage_limit;
                    if (i6 <= 0) {
                        t56Var.a.setVisibility(8);
                        return;
                    } else {
                        t56Var.a.setText(uo6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        t56Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    u56 u56Var = (u56) vo9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.k1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    u56Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            u56Var.b.setText(eib.j1(false, uo6.a0(null, null, 2131748531, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? bxb.i(i7, " x ") : ""), 0.8f, null));
                            TextView textView = u56Var.c;
                            if (i7 == 0) {
                                a0 = uo6.M0(2131747754, null);
                            } else {
                                yk0 h = yk0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                x56 x56Var3 = u56Var.f;
                                int i9 = x56.g2;
                                a0 = uo6.a0(null, null, 2131748530, h.e((long) (d * cq7.w1(x56Var3.a).r4.H3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = u56Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(eib.j1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? bxb.i(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = u56Var.c;
                        if (i7 == 0) {
                            format = uo6.M0(2131747754, null);
                        } else {
                            yk0 h2 = yk0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            x56 x56Var4 = u56Var.f;
                            int i10 = x56.g2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * cq7.w1(x56Var4.a).r4.H3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            w56 w56Var = (w56) vo9Var.a;
            cn.r(w56Var.x);
            w56Var.y = false;
            f8c.X(w56Var.getTextView(), d7c.v6, null);
            w56Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.k1;
            if (tL_chatInviteExported4.revoked) {
                w56Var.setText(uo6.M0(2131748540, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    w56Var.setText(uo6.M0(2131748541, null));
                    return;
                } else {
                    w56Var.setText(uo6.M0(2131748542, null));
                    f8c.X(w56Var.getTextView(), d7c.j7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                w56Var.setFixedSize(-1);
                w56Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            x56 x56Var5 = this.c;
            long j2 = (x56Var5.b2 * 1000) + currentTimeMillis;
            long j3 = x56Var5.k1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                w56Var.setText(uo6.a0("LinkExpiresIn", null, 2131748555, uo6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            w56Var.y = true;
            x04 x04Var = w56Var.x;
            cn.r(x04Var);
            if (w56Var.y) {
                cn.h3(x04Var, 500L);
            }
            w56Var.setText(uo6.a0("LinkExpiresInTime", null, 2131748554, str5));
            return;
        }
        v56 v56Var = (v56) vo9Var.a;
        x56 x56Var6 = this.c;
        if (i == x56Var6.q1) {
            j = x56Var6.k1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = x56Var6.v1;
            ArrayList arrayList = x56Var6.W1;
            int i14 = x56Var6.y1;
            if (i14 != -1 && i >= i14) {
                arrayList = x56Var6.X1;
                i13 = i14;
            }
            int i15 = x56Var6.H1;
            if (i15 != -1 && i >= i15) {
                arrayList = x56Var6.Y1;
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
        x56 x56Var7 = this.c;
        if (i == x56Var7.q1) {
            user2 = (TLRPC.User) x56Var7.l1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = cq7.w1(this.c.a).b2(Long.valueOf(this.c.k1.admin_id));
            }
            if (user2 != null) {
                str = uo6.s(this.c.k1.date, false);
                user = user2;
                if (i != this.c.q1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = uo6.M0(2131752356, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = uo6.M0(2131752457, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == yuc.h(this.c.a).e();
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
                                str7 = uo6.M0(2131752356, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = uo6.M0(2131752457, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == yuc.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    v56Var.a(str2, z2, z3, !lvc.D(user) && fh2.h(cq7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new n56(this, user, str2, z2, z3, z, (byte) 0));
                    v56Var.d(user, null, str, false);
                    x56Var = this.c;
                    if (i == x56Var.q1 || (tL_starsSubscriptionPricing = x56Var.k1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = v56Var.g0;
                    TextView textView5 = v56Var.f0;
                    SpannableStringBuilder j1 = eib.j1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? uo6.M0(2131744509, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(j1);
                    textView4.setText(M0);
                    v56Var.h((int) Math.max(ss5.h(j1, textView5.getPaint()), ss5.h(M0, textView4.getPaint())), true);
                    v56Var.c.l(uo6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                v56Var.a(str2, z2, z3, !lvc.D(user) && fh2.h(cq7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new n56(this, user, str2, z2, z3, z, (byte) 0));
                v56Var.d(user, null, str, false);
                x56Var = this.c;
                if (i == x56Var.q1) {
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
        v56Var.a(str2, z2, z3, !lvc.D(user) && fh2.h(cq7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new n56(this, user, str2, z2, z3, z, (byte) 0));
        v56Var.d(user, null, str, false);
        x56Var = this.c;
        if (i == x56Var.q1) {
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        x56 x56Var = this.c;
        switch (i) {
            case 1:
                view2 = new v56(context);
                break;
            case 2:
                int i2 = d7c.U6;
                View quaVar = new qua(context, d7c.v0(null, i2, false), 0);
                f8c.h(i2, null, quaVar);
                view2 = quaVar;
                break;
            case 3:
                o56 o56Var = new o56(this, context, x56Var.N1, x56Var, x56Var.a2);
                o56Var.setDelegate(new r56(this));
                o56Var.setLayoutParams(new ho9(-1, -2));
                view2 = o56Var;
                break;
            case 4:
                view2 = new w56(x56Var, context);
                break;
            case 5:
                nt4 nt4Var = new nt4(context, null);
                nt4Var.setIsSingleCell(true);
                nt4Var.setViewType(10);
                nt4Var.x = false;
                nt4Var.setPaddingLeft(cn.M(10.0f));
                view = nt4Var;
                view2 = view;
                break;
            case 6:
                view = new la2(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new qua(context, (hd9) null);
                break;
            case 8:
                t56 t56Var = new t56(context);
                TextView textView = new TextView(context);
                t56Var.a = textView;
                textView.setTextSize(1, 14.0f);
                f8c.X(textView, d7c.s6, null);
                textView.setGravity(1);
                t56Var.addView(textView, eff.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = t56Var;
                break;
            case 9:
                view2 = new u56(x56Var, context);
                break;
            default:
                view2 = new rh5(context, x56Var.K0);
                break;
        }
        return jz6.h(view2, view2, -1, -2);
    }
}
