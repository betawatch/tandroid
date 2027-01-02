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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ju5 extends z79 {
    public final /* synthetic */ ou5 c;

    public ju5(ou5 ou5Var) {
        this.c = ou5Var;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int b = z89Var.b();
        ou5 ou5Var = this.c;
        if (b == ou5Var.q1) {
            return ou5Var.k1.admin_id != yhf.h(ou5Var.a).n;
        }
        if (b < ou5Var.v1 || b >= ou5Var.w1) {
            return b >= ou5Var.H1 && b < ou5Var.I1;
        }
        return true;
    }

    @Override // d89
    public final int b() {
        return this.c.L1;
    }

    @Override // d89
    public final int d(int i) {
        ou5 ou5Var = this.c;
        if (i == ou5Var.p1 || i == ou5Var.G1 || i == ou5Var.u1 || i == ou5Var.n1) {
            return 0;
        }
        if (i == ou5Var.q1) {
            return 1;
        }
        if (i >= ou5Var.H1 && i < ou5Var.I1) {
            return 1;
        }
        if (i >= ou5Var.v1 && i < ou5Var.w1) {
            return 1;
        }
        if (i == ou5Var.r1 || i == ou5Var.s1) {
            return 2;
        }
        if (i == ou5Var.A1) {
            return 3;
        }
        if (i == ou5Var.B1) {
            return 4;
        }
        if (i == ou5Var.C1) {
            return 5;
        }
        if (i == 0 || i == ou5Var.D1 || i == ou5Var.E1) {
            return 6;
        }
        if (i == ou5Var.t1) {
            return 7;
        }
        if (i == ou5Var.F1) {
            return 8;
        }
        return i == ou5Var.o1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        int i2;
        int i3;
        long j;
        inb inbVar;
        qnb qnbVar;
        w8d w8dVar;
        String str;
        String str2;
        boolean z;
        boolean z2;
        boolean z3;
        ou5 ou5Var;
        jyc jycVar;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = z89Var.f;
        if (i4 == 0) {
            u85 u85Var = (u85) z89Var.a;
            ou5 ou5Var2 = this.c;
            if (i == ou5Var2.p1) {
                u85Var.setText(md6.M0(2131748554, null));
                u85Var.setRightText(null);
                return;
            }
            if (i == ou5Var2.n1) {
                u85Var.setText(md6.M0(2131748529, null));
                u85Var.setRightText(null);
                return;
            }
            if (i != ou5Var2.u1) {
                if (i == ou5Var2.x1) {
                    u85Var.setText(md6.G(ou5Var2.k1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    u85Var.setRightText(null);
                    return;
                } else {
                    if (i == ou5Var2.G1) {
                        u85Var.setText(md6.G(ou5Var2.k1.requested, "JoinRequests", new Object[0]));
                        u85Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            cvb cvbVar = ou5Var2.k1;
            int i5 = cvbVar.usage;
            if (i5 > 0) {
                u85Var.setText(md6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                u85Var.setText(md6.M0(cvbVar.subscription_pricing == null ? 2131747723 : 2131747721, null));
            }
            cvb cvbVar2 = this.c.k1;
            if (cvbVar2.expired || cvbVar2.revoked || (i2 = cvbVar2.usage_limit) <= 0 || (i3 = cvbVar2.usage) <= 0) {
                u85Var.setRightText(null);
                return;
            } else {
                u85Var.setRightText(md6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                s66 s66Var = (s66) z89Var.a;
                s66Var.e(0, null, false);
                s66Var.setLink(this.c.k1.link);
                s66Var.setRevoke(this.c.k1.revoked);
                s66Var.setPermanent(this.c.k1.permanent);
                s66Var.setCanEdit(this.c.d2);
                s66Var.b(!this.c.d2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    ku5 ku5Var = (ku5) z89Var.a;
                    int i6 = this.c.k1.usage_limit;
                    if (i6 <= 0) {
                        ku5Var.a.setVisibility(8);
                        return;
                    } else {
                        ku5Var.a.setText(md6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        ku5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    lu5 lu5Var = (lu5) z89Var.a;
                    cvb cvbVar3 = this.c.k1;
                    jyc jycVar2 = cvbVar3.subscription_pricing;
                    int i7 = cvbVar3.usage;
                    lu5Var.getClass();
                    if (jycVar2 != null) {
                        int i8 = jycVar2.period;
                        if (i8 == 2592000) {
                            lu5Var.b.setText(oxa.j1(false, md6.a0(null, null, 2131748528, Long.valueOf(jycVar2.amount)).concat(i7 > 0 ? dja.j(i7, " x ") : ""), 0.8f, null));
                            TextView textView = lu5Var.c;
                            if (i7 == 0) {
                                a0 = md6.M0(2131747721, null);
                            } else {
                                vj0 h = vj0.h();
                                double d = jycVar2.amount / 1000.0d;
                                ou5 ou5Var3 = lu5Var.f;
                                int i9 = ou5.g2;
                                a0 = md6.a0(null, null, 2131748527, h.e((long) (d * rd7.w1(ou5Var3.a).r4.K3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = lu5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(oxa.j1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(jycVar2.amount), str4).concat(i7 > 0 ? dja.j(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = lu5Var.c;
                        if (i7 == 0) {
                            format = md6.M0(2131747721, null);
                        } else {
                            vj0 h2 = vj0.h();
                            double d2 = jycVar2.amount / 1000.0d;
                            ou5 ou5Var4 = lu5Var.f;
                            int i10 = ou5.g2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * rd7.w1(ou5Var4.a).r4.K3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            nu5 nu5Var = (nu5) z89Var.a;
            pm.r(nu5Var.x);
            nu5Var.y = false;
            fwe.X(nu5Var.getTextView(), eve.v6, null);
            nu5Var.setFixedSize(0);
            cvb cvbVar4 = this.c.k1;
            if (cvbVar4.revoked) {
                nu5Var.setText(md6.M0(2131748537, null));
                return;
            }
            if (cvbVar4.expired) {
                int i11 = cvbVar4.usage_limit;
                if (i11 > 0 && i11 == cvbVar4.usage) {
                    nu5Var.setText(md6.M0(2131748538, null));
                    return;
                } else {
                    nu5Var.setText(md6.M0(2131748539, null));
                    fwe.X(nu5Var.getTextView(), eve.j7, null);
                    return;
                }
            }
            if (cvbVar4.expire_date <= 0) {
                nu5Var.setFixedSize(-1);
                nu5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            ou5 ou5Var5 = this.c;
            long j2 = (ou5Var5.b2 * 1000) + currentTimeMillis;
            long j3 = ou5Var5.k1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                nu5Var.setText(md6.a0("LinkExpiresIn", null, 2131748552, md6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            nu5Var.y = true;
            zq3 zq3Var = nu5Var.x;
            pm.r(zq3Var);
            if (nu5Var.y) {
                pm.i3(zq3Var, 500L);
            }
            nu5Var.setText(md6.a0("LinkExpiresInTime", null, 2131748551, str5));
            return;
        }
        mu5 mu5Var = (mu5) z89Var.a;
        ou5 ou5Var6 = this.c;
        if (i == ou5Var6.q1) {
            j = ou5Var6.k1.admin_id;
            inbVar = null;
        } else {
            int i13 = ou5Var6.v1;
            ArrayList arrayList = ou5Var6.W1;
            int i14 = ou5Var6.y1;
            if (i14 != -1 && i >= i14) {
                arrayList = ou5Var6.X1;
                i13 = i14;
            }
            int i15 = ou5Var6.H1;
            if (i15 != -1 && i >= i15) {
                arrayList = ou5Var6.Y1;
                i13 = i15;
            }
            inb inbVar2 = (inb) arrayList.get(i - i13);
            j = inbVar2.user_id;
            inbVar = inbVar2;
        }
        w8d w8dVar2 = (w8d) this.c.l1.get(Long.valueOf(j));
        nlb nlbVar = this.c.m1;
        if (nlbVar != null && nlbVar.participants != null) {
            for (int i16 = 0; i16 < this.c.m1.participants.participants.size(); i16++) {
                if (this.c.m1.participants.participants.get(i16).user_id == j) {
                    qnbVar = this.c.m1.participants.participants.get(i16);
                    break;
                }
            }
        }
        qnbVar = null;
        ou5 ou5Var7 = this.c;
        if (i == ou5Var7.q1) {
            w8dVar2 = (w8d) ou5Var7.l1.get(Long.valueOf(j));
            if (w8dVar2 == null) {
                w8dVar2 = rd7.w1(this.c.a).b2(Long.valueOf(this.c.k1.admin_id));
            }
            if (w8dVar2 != null) {
                str = md6.s(this.c.k1.date, false);
                w8dVar = w8dVar2;
                if (i != this.c.q1 && qnbVar != null) {
                    if (qnbVar instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) qnbVar).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = md6.M0(2131752356, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = md6.M0(2131752457, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == yhf.h(this.c.a).e();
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
                        String str7 = qnbVar.rank;
                        if (qnbVar instanceof unb) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = md6.M0(2131752356, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (qnbVar instanceof snb) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = md6.M0(2131752457, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = qnbVar.inviter_id == yhf.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    mu5Var.a(str2, z2, z3, !hif.D(w8dVar) && lc2.h(rd7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new gu5(this, w8dVar, str2, z2, z3, z, (byte) 0));
                    mu5Var.e(w8dVar, null, str, false);
                    ou5Var = this.c;
                    if (i == ou5Var.q1 || (jycVar = ou5Var.k1.subscription_pricing) == null || inbVar == null) {
                        return;
                    }
                    int i17 = inbVar.date;
                    TextView textView4 = mu5Var.g0;
                    TextView textView5 = mu5Var.f0;
                    SpannableStringBuilder j1 = oxa.j1(false, "⭐️" + jycVar.amount, 0.7f, null);
                    int i18 = jycVar.period;
                    String M0 = i18 == 2592000 ? md6.M0(2131744470, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(j1);
                    textView4.setText(M0);
                    mu5Var.h((int) Math.max(yh5.h(j1, textView5.getPaint()), yh5.h(M0, textView4.getPaint())), true);
                    mu5Var.c.l(md6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                mu5Var.a(str2, z2, z3, !hif.D(w8dVar) && lc2.h(rd7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new gu5(this, w8dVar, str2, z2, z3, z, (byte) 0));
                mu5Var.e(w8dVar, null, str, false);
                ou5Var = this.c;
                if (i == ou5Var.q1) {
                    return;
                } else {
                    return;
                }
            }
        }
        w8dVar = w8dVar2;
        str = null;
        if (i != this.c.q1) {
        }
        str2 = null;
        z = false;
        z2 = false;
        z3 = false;
        mu5Var.a(str2, z2, z3, !hif.D(w8dVar) && lc2.h(rd7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new gu5(this, w8dVar, str2, z2, z3, z, (byte) 0));
        mu5Var.e(w8dVar, null, str, false);
        ou5Var = this.c;
        if (i == ou5Var.q1) {
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        ou5 ou5Var = this.c;
        switch (i) {
            case 1:
                view = new mu5(context);
                break;
            case 2:
                int i2 = eve.U6;
                View ubaVar = new uba(context, eve.v0(null, i2, false), 0);
                fwe.h(i2, null, ubaVar);
                view = ubaVar;
                break;
            case 3:
                hu5 hu5Var = new hu5(this, context, ou5Var.N1, ou5Var, ou5Var.a2);
                hu5Var.setDelegate(new kg4(this));
                hu5Var.setLayoutParams(new l89(-1, -2));
                view = hu5Var;
                break;
            case 4:
                view = new nu5(ou5Var, context);
                break;
            case 5:
                fl4 fl4Var = new fl4(context, null);
                fl4Var.setIsSingleCell(true);
                fl4Var.setViewType(10);
                fl4Var.x = false;
                fl4Var.setPaddingLeft(pm.M(10.0f));
                view = fl4Var;
                break;
            case 6:
                view = new m62(context, (byte) 11);
                break;
            case 7:
                view = new uba(context, (s98) null);
                break;
            case 8:
                ku5 ku5Var = new ku5(context);
                TextView textView = new TextView(context);
                ku5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                fwe.X(textView, eve.s6, null);
                textView.setGravity(1);
                ku5Var.addView(textView, f2i.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view = ku5Var;
                break;
            case 9:
                view = new lu5(ou5Var, context);
                break;
            default:
                view = new u85(context, ou5Var.K0);
                break;
        }
        return tm6.k(view, view, -1, -2);
    }
}
