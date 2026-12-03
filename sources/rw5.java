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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rw5 extends kc9 {
    public final /* synthetic */ ww5 c;

    public rw5(ww5 ww5Var) {
        this.c = ww5Var;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int b = od9Var.b();
        ww5 ww5Var = this.c;
        if (b == ww5Var.n1) {
            return ww5Var.h1.admin_id != xgc.h(ww5Var.a).n;
        }
        if (b < ww5Var.s1 || b >= ww5Var.t1) {
            return b >= ww5Var.E1 && b < ww5Var.F1;
        }
        return true;
    }

    @Override // rc9
    public final int b() {
        return this.c.I1;
    }

    @Override // rc9
    public final int d(int i) {
        ww5 ww5Var = this.c;
        if (i == ww5Var.m1 || i == ww5Var.D1 || i == ww5Var.r1 || i == ww5Var.k1) {
            return 0;
        }
        if (i == ww5Var.n1) {
            return 1;
        }
        if (i >= ww5Var.E1 && i < ww5Var.F1) {
            return 1;
        }
        if (i >= ww5Var.s1 && i < ww5Var.t1) {
            return 1;
        }
        if (i == ww5Var.o1 || i == ww5Var.p1) {
            return 2;
        }
        if (i == ww5Var.x1) {
            return 3;
        }
        if (i == ww5Var.y1) {
            return 4;
        }
        if (i == ww5Var.z1) {
            return 5;
        }
        if (i == 0 || i == ww5Var.A1 || i == ww5Var.B1) {
            return 6;
        }
        if (i == ww5Var.q1) {
            return 7;
        }
        if (i == ww5Var.C1) {
            return 8;
        }
        return i == ww5Var.l1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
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
        ww5 ww5Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = od9Var.f;
        if (i4 == 0) {
            g95 g95Var = (g95) od9Var.a;
            ww5 ww5Var2 = this.c;
            if (i == ww5Var2.m1) {
                g95Var.setText(of6.M0(2131748661, null));
                g95Var.setRightText(null);
                return;
            }
            if (i == ww5Var2.k1) {
                g95Var.setText(of6.M0(2131748636, null));
                g95Var.setRightText(null);
                return;
            }
            if (i != ww5Var2.r1) {
                if (i == ww5Var2.u1) {
                    g95Var.setText(of6.G(ww5Var2.h1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    g95Var.setRightText(null);
                    return;
                } else {
                    if (i == ww5Var2.D1) {
                        g95Var.setText(of6.G(ww5Var2.h1.requested, "JoinRequests", new Object[0]));
                        g95Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = ww5Var2.h1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                g95Var.setText(of6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                g95Var.setText(of6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747905 : 2131747903, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.h1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                g95Var.setRightText(null);
                return;
            } else {
                g95Var.setRightText(of6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                f96 f96Var = (f96) od9Var.a;
                f96Var.d(0, null, false);
                f96Var.setLink(this.c.h1.link);
                f96Var.setRevoke(this.c.h1.revoked);
                f96Var.setPermanent(this.c.h1.permanent);
                f96Var.setCanEdit(this.c.a2);
                f96Var.b(!this.c.a2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    sw5 sw5Var = (sw5) od9Var.a;
                    int i6 = this.c.h1.usage_limit;
                    if (i6 <= 0) {
                        sw5Var.a.setVisibility(8);
                        return;
                    } else {
                        sw5Var.a.setText(of6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        sw5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    tw5 tw5Var = (tw5) od9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.h1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    tw5Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            tw5Var.b.setText(e5b.b1(false, of6.a0(null, null, 2131748635, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? cn9.k(i7, " x ") : ""), 0.8f, null));
                            TextView textView = tw5Var.c;
                            if (i7 == 0) {
                                a0 = of6.M0(2131747903, null);
                            } else {
                                aj0 h = aj0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                ww5 ww5Var3 = tw5Var.f;
                                int i9 = ww5.d2;
                                a0 = of6.a0(null, null, 2131748634, h.e((long) (d * yg7.s1(ww5Var3.a).l4.C3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = tw5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(e5b.b1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? cn9.k(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = tw5Var.c;
                        if (i7 == 0) {
                            format = of6.M0(2131747903, null);
                        } else {
                            aj0 h2 = aj0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            ww5 ww5Var4 = tw5Var.f;
                            int i10 = ww5.d2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * yg7.s1(ww5Var4.a).l4.C3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            vw5 vw5Var = (vw5) od9Var.a;
            ol.r(vw5Var.x);
            vw5Var.y = false;
            uub.X(vw5Var.getTextView(), wtb.B6, null);
            vw5Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.h1;
            if (tL_chatInviteExported4.revoked) {
                vw5Var.setText(of6.M0(2131748644, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    vw5Var.setText(of6.M0(2131748645, null));
                    return;
                } else {
                    vw5Var.setText(of6.M0(2131748646, null));
                    uub.X(vw5Var.getTextView(), wtb.p7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                vw5Var.setFixedSize(-1);
                vw5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            ww5 ww5Var5 = this.c;
            long j2 = (ww5Var5.Y1 * 1000) + currentTimeMillis;
            long j3 = ww5Var5.h1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                vw5Var.setText(of6.a0("LinkExpiresIn", null, 2131748659, of6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            vw5Var.y = true;
            fw3 fw3Var = vw5Var.x;
            ol.r(fw3Var);
            if (vw5Var.y) {
                ol.e3(fw3Var, 500L);
            }
            vw5Var.setText(of6.a0("LinkExpiresInTime", null, 2131748658, str5));
            return;
        }
        uw5 uw5Var = (uw5) od9Var.a;
        ww5 ww5Var6 = this.c;
        if (i == ww5Var6.n1) {
            j = ww5Var6.h1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = ww5Var6.s1;
            ArrayList arrayList = ww5Var6.T1;
            int i14 = ww5Var6.v1;
            if (i14 != -1 && i >= i14) {
                arrayList = ww5Var6.U1;
                i13 = i14;
            }
            int i15 = ww5Var6.E1;
            if (i15 != -1 && i >= i15) {
                arrayList = ww5Var6.V1;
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
        ww5 ww5Var7 = this.c;
        if (i == ww5Var7.n1) {
            user2 = (TLRPC.User) ww5Var7.i1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = yg7.s1(this.c.a).X1(Long.valueOf(this.c.h1.admin_id));
            }
            if (user2 != null) {
                str = of6.s(this.c.h1.date, false);
                user = user2;
                if (i != this.c.n1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = of6.M0(2131752389, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = of6.M0(2131752487, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == xgc.h(this.c.a).e();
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
                                str7 = of6.M0(2131752389, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = of6.M0(2131752487, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == xgc.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    uw5Var.a(str2, z2, z3, !lhc.D(user) && ne2.h(yg7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new lw5(this, user, str2, z2, z3, z, (byte) 0));
                    uw5Var.d(user, null, str, false);
                    ww5Var = this.c;
                    if (i == ww5Var.n1 || (tL_starsSubscriptionPricing = ww5Var.h1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = uw5Var.d0;
                    TextView textView5 = uw5Var.c0;
                    SpannableStringBuilder b1 = e5b.b1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? of6.M0(2131744699, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(b1);
                    textView4.setText(M0);
                    uw5Var.h((int) Math.max(ek5.h(b1, textView5.getPaint()), ek5.h(M0, textView4.getPaint())), true);
                    uw5Var.c.l(of6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                uw5Var.a(str2, z2, z3, !lhc.D(user) && ne2.h(yg7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new lw5(this, user, str2, z2, z3, z, (byte) 0));
                uw5Var.d(user, null, str, false);
                ww5Var = this.c;
                if (i == ww5Var.n1) {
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
        uw5Var.a(str2, z2, z3, !lhc.D(user) && ne2.h(yg7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new lw5(this, user, str2, z2, z3, z, (byte) 0));
        uw5Var.d(user, null, str, false);
        ww5Var = this.c;
        if (i == ww5Var.n1) {
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        ww5 ww5Var = this.c;
        switch (i) {
            case 1:
                view2 = new uw5(context);
                break;
            case 2:
                int i2 = wtb.a7;
                View eiaVar = new eia(context, wtb.w0(null, i2, false), 0);
                uub.h(i2, null, eiaVar);
                view2 = eiaVar;
                break;
            case 3:
                mw5 mw5Var = new mw5(this, context, ww5Var.K1, ww5Var, ww5Var.X1);
                mw5Var.setDelegate(new qw5(this));
                mw5Var.setLayoutParams(new ad9(-1, -2));
                view2 = mw5Var;
                break;
            case 4:
                view2 = new vw5(ww5Var, context);
                break;
            case 5:
                kn4 kn4Var = new kn4(context, null);
                kn4Var.setIsSingleCell(true);
                kn4Var.setViewType(10);
                kn4Var.x = false;
                kn4Var.setPaddingLeft(ol.M(10.0f));
                view = kn4Var;
                view2 = view;
                break;
            case 6:
                view = new h82(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new eia(context, (cn9) null);
                break;
            case 8:
                sw5 sw5Var = new sw5(context);
                TextView textView = new TextView(context);
                sw5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                uub.X(textView, wtb.y6, null);
                textView.setGravity(1);
                sw5Var.addView(textView, sye.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = sw5Var;
                break;
            case 9:
                view2 = new tw5(ww5Var, context);
                break;
            default:
                view2 = new g95(context, ww5Var.H0);
                break;
        }
        return my6.h(view2, view2, -1, -2);
    }
}
