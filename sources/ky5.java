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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ky5 extends gf9 {
    public final /* synthetic */ py5 c;

    public ky5(py5 py5Var) {
        this.c = py5Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int b = ig9Var.b();
        py5 py5Var = this.c;
        if (b == py5Var.n1) {
            return py5Var.h1.admin_id != njc.h(py5Var.a).n;
        }
        if (b < py5Var.s1 || b >= py5Var.t1) {
            return b >= py5Var.E1 && b < py5Var.F1;
        }
        return true;
    }

    @Override // mf9
    public final int b() {
        return this.c.I1;
    }

    @Override // mf9
    public final int d(int i) {
        py5 py5Var = this.c;
        if (i == py5Var.m1 || i == py5Var.D1 || i == py5Var.r1 || i == py5Var.k1) {
            return 0;
        }
        if (i == py5Var.n1) {
            return 1;
        }
        if (i >= py5Var.E1 && i < py5Var.F1) {
            return 1;
        }
        if (i >= py5Var.s1 && i < py5Var.t1) {
            return 1;
        }
        if (i == py5Var.o1 || i == py5Var.p1) {
            return 2;
        }
        if (i == py5Var.x1) {
            return 3;
        }
        if (i == py5Var.y1) {
            return 4;
        }
        if (i == py5Var.z1) {
            return 5;
        }
        if (i == 0 || i == py5Var.A1 || i == py5Var.B1) {
            return 6;
        }
        if (i == py5Var.q1) {
            return 7;
        }
        if (i == py5Var.C1) {
            return 8;
        }
        return i == py5Var.l1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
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
        py5 py5Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = ig9Var.f;
        if (i4 == 0) {
            bb5 bb5Var = (bb5) ig9Var.a;
            py5 py5Var2 = this.c;
            if (i == py5Var2.m1) {
                bb5Var.setText(kh6.M0(2131748653, null));
                bb5Var.setRightText(null);
                return;
            }
            if (i == py5Var2.k1) {
                bb5Var.setText(kh6.M0(2131748628, null));
                bb5Var.setRightText(null);
                return;
            }
            if (i != py5Var2.r1) {
                if (i == py5Var2.u1) {
                    bb5Var.setText(kh6.G(py5Var2.h1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    bb5Var.setRightText(null);
                    return;
                } else {
                    if (i == py5Var2.D1) {
                        bb5Var.setText(kh6.G(py5Var2.h1.requested, "JoinRequests", new Object[0]));
                        bb5Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = py5Var2.h1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                bb5Var.setText(kh6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                bb5Var.setText(kh6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747857 : 2131747855, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.h1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                bb5Var.setRightText(null);
                return;
            } else {
                bb5Var.setRightText(kh6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                cb6 cb6Var = (cb6) ig9Var.a;
                cb6Var.d(0, null, false);
                cb6Var.setLink(this.c.h1.link);
                cb6Var.setRevoke(this.c.h1.revoked);
                cb6Var.setPermanent(this.c.h1.permanent);
                cb6Var.setCanEdit(this.c.a2);
                cb6Var.b(!this.c.a2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    ly5 ly5Var = (ly5) ig9Var.a;
                    int i6 = this.c.h1.usage_limit;
                    if (i6 <= 0) {
                        ly5Var.a.setVisibility(8);
                        return;
                    } else {
                        ly5Var.a.setText(kh6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        ly5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    my5 my5Var = (my5) ig9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.h1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    my5Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            my5Var.b.setText(y7b.b1(false, kh6.a0(null, null, 2131748627, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? op9.k(i7, " x ") : ""), 0.8f, null));
                            TextView textView = my5Var.c;
                            if (i7 == 0) {
                                a0 = kh6.M0(2131747855, null);
                            } else {
                                lj0 h = lj0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                py5 py5Var3 = my5Var.f;
                                int i9 = py5.d2;
                                a0 = kh6.a0(null, null, 2131748626, h.e((long) (d * xi7.s1(py5Var3.a).n4.D3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = my5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(y7b.b1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? op9.k(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = my5Var.c;
                        if (i7 == 0) {
                            format = kh6.M0(2131747855, null);
                        } else {
                            lj0 h2 = lj0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            py5 py5Var4 = my5Var.f;
                            int i10 = py5.d2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * xi7.s1(py5Var4.a).n4.D3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            oy5 oy5Var = (oy5) ig9Var.a;
            bm.r(oy5Var.x);
            oy5Var.y = false;
            lxb.X(oy5Var.getTextView(), nwb.B6, null);
            oy5Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.h1;
            if (tL_chatInviteExported4.revoked) {
                oy5Var.setText(kh6.M0(2131748636, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    oy5Var.setText(kh6.M0(2131748637, null));
                    return;
                } else {
                    oy5Var.setText(kh6.M0(2131748638, null));
                    lxb.X(oy5Var.getTextView(), nwb.p7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                oy5Var.setFixedSize(-1);
                oy5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            py5 py5Var5 = this.c;
            long j2 = (py5Var5.Y1 * 1000) + currentTimeMillis;
            long j3 = py5Var5.h1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                oy5Var.setText(kh6.a0("LinkExpiresIn", null, 2131748651, kh6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            oy5Var.y = true;
            qw3 qw3Var = oy5Var.x;
            bm.r(qw3Var);
            if (oy5Var.y) {
                bm.g3(qw3Var, 500L);
            }
            oy5Var.setText(kh6.a0("LinkExpiresInTime", null, 2131748650, str5));
            return;
        }
        ny5 ny5Var = (ny5) ig9Var.a;
        py5 py5Var6 = this.c;
        if (i == py5Var6.n1) {
            j = py5Var6.h1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = py5Var6.s1;
            ArrayList arrayList = py5Var6.T1;
            int i14 = py5Var6.v1;
            if (i14 != -1 && i >= i14) {
                arrayList = py5Var6.U1;
                i13 = i14;
            }
            int i15 = py5Var6.E1;
            if (i15 != -1 && i >= i15) {
                arrayList = py5Var6.V1;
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
        py5 py5Var7 = this.c;
        if (i == py5Var7.n1) {
            user2 = (TLRPC.User) py5Var7.i1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = xi7.s1(this.c.a).X1(Long.valueOf(this.c.h1.admin_id));
            }
            if (user2 != null) {
                str = kh6.s(this.c.h1.date, false);
                user = user2;
                if (i != this.c.n1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = kh6.M0(2131752390, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = kh6.M0(2131752488, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == njc.h(this.c.a).e();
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
                                str7 = kh6.M0(2131752390, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = kh6.M0(2131752488, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == njc.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    ny5Var.a(str2, z2, z3, !bkc.D(user) && we2.h(xi7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new fy5(this, user, str2, z2, z3, z, (byte) 0));
                    ny5Var.d(user, null, str, false);
                    py5Var = this.c;
                    if (i == py5Var.n1 || (tL_starsSubscriptionPricing = py5Var.h1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = ny5Var.d0;
                    TextView textView5 = ny5Var.c0;
                    SpannableStringBuilder b1 = y7b.b1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? kh6.M0(2131744646, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(b1);
                    textView4.setText(M0);
                    ny5Var.h((int) Math.max(yl5.h(b1, textView5.getPaint()), yl5.h(M0, textView4.getPaint())), true);
                    ny5Var.c.l(kh6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                ny5Var.a(str2, z2, z3, !bkc.D(user) && we2.h(xi7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new fy5(this, user, str2, z2, z3, z, (byte) 0));
                ny5Var.d(user, null, str, false);
                py5Var = this.c;
                if (i == py5Var.n1) {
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
        ny5Var.a(str2, z2, z3, !bkc.D(user) && we2.h(xi7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new fy5(this, user, str2, z2, z3, z, (byte) 0));
        ny5Var.d(user, null, str, false);
        py5Var = this.c;
        if (i == py5Var.n1) {
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        py5 py5Var = this.c;
        switch (i) {
            case 1:
                view2 = new ny5(context);
                break;
            case 2:
                int i2 = nwb.a7;
                View skaVar = new ska(context, nwb.x0(null, i2, false), 0);
                lxb.h(i2, null, skaVar);
                view2 = skaVar;
                break;
            case 3:
                gy5 gy5Var = new gy5(this, context, py5Var.K1, py5Var, py5Var.X1);
                gy5Var.setDelegate(new jy5(this));
                gy5Var.setLayoutParams(new uf9(-1, -2));
                view2 = gy5Var;
                break;
            case 4:
                view2 = new oy5(py5Var, context);
                break;
            case 5:
                bo4 bo4Var = new bo4(context, null);
                bo4Var.setIsSingleCell(true);
                bo4Var.setViewType(10);
                bo4Var.x = false;
                bo4Var.setPaddingLeft(bm.M(10.0f));
                view = bo4Var;
                view2 = view;
                break;
            case 6:
                view = new q82(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new ska(context, (op9) null);
                break;
            case 8:
                ly5 ly5Var = new ly5(context);
                TextView textView = new TextView(context);
                ly5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                lxb.X(textView, nwb.y6, null);
                textView.setGravity(1);
                ly5Var.addView(textView, k1f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = ly5Var;
                break;
            case 9:
                view2 = new my5(py5Var, context);
                break;
            default:
                view2 = new bb5(context, py5Var.H0);
                break;
        }
        return j07.h(view2, view2, -1, -2);
    }
}
