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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lw5 extends qb9 {
    public final /* synthetic */ qw5 c;

    public lw5(qw5 qw5Var) {
        this.c = qw5Var;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int b = rc9Var.b();
        qw5 qw5Var = this.c;
        if (b == qw5Var.q1) {
            return qw5Var.k1.admin_id != zhf.h(qw5Var.a).n;
        }
        if (b < qw5Var.v1 || b >= qw5Var.w1) {
            return b >= qw5Var.H1 && b < qw5Var.I1;
        }
        return true;
    }

    @Override // vb9
    public final int b() {
        return this.c.L1;
    }

    @Override // vb9
    public final int d(int i) {
        qw5 qw5Var = this.c;
        if (i == qw5Var.p1 || i == qw5Var.G1 || i == qw5Var.u1 || i == qw5Var.n1) {
            return 0;
        }
        if (i == qw5Var.q1) {
            return 1;
        }
        if (i >= qw5Var.H1 && i < qw5Var.I1) {
            return 1;
        }
        if (i >= qw5Var.v1 && i < qw5Var.w1) {
            return 1;
        }
        if (i == qw5Var.r1 || i == qw5Var.s1) {
            return 2;
        }
        if (i == qw5Var.A1) {
            return 3;
        }
        if (i == qw5Var.B1) {
            return 4;
        }
        if (i == qw5Var.C1) {
            return 5;
        }
        if (i == 0 || i == qw5Var.D1 || i == qw5Var.E1) {
            return 6;
        }
        if (i == qw5Var.t1) {
            return 7;
        }
        if (i == qw5Var.F1) {
            return 8;
        }
        return i == qw5Var.o1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        int i2;
        int i3;
        long j;
        csb csbVar;
        ksb ksbVar;
        s8d s8dVar;
        String str;
        String str2;
        boolean z;
        boolean z2;
        boolean z3;
        qw5 qw5Var;
        gyc gycVar;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = rc9Var.f;
        if (i4 == 0) {
            qa5 qa5Var = (qa5) rc9Var.a;
            qw5 qw5Var2 = this.c;
            if (i == qw5Var2.p1) {
                qa5Var.setText(rf6.M0(2131748554, null));
                qa5Var.setRightText(null);
                return;
            }
            if (i == qw5Var2.n1) {
                qa5Var.setText(rf6.M0(2131748529, null));
                qa5Var.setRightText(null);
                return;
            }
            if (i != qw5Var2.u1) {
                if (i == qw5Var2.x1) {
                    qa5Var.setText(rf6.G(qw5Var2.k1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    qa5Var.setRightText(null);
                    return;
                } else {
                    if (i == qw5Var2.G1) {
                        qa5Var.setText(rf6.G(qw5Var2.k1.requested, "JoinRequests", new Object[0]));
                        qa5Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            kxb kxbVar = qw5Var2.k1;
            int i5 = kxbVar.usage;
            if (i5 > 0) {
                qa5Var.setText(rf6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                qa5Var.setText(rf6.M0(kxbVar.subscription_pricing == null ? 2131747723 : 2131747721, null));
            }
            kxb kxbVar2 = this.c.k1;
            if (kxbVar2.expired || kxbVar2.revoked || (i2 = kxbVar2.usage_limit) <= 0 || (i3 = kxbVar2.usage) <= 0) {
                qa5Var.setRightText(null);
                return;
            } else {
                qa5Var.setRightText(rf6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                w86 w86Var = (w86) rc9Var.a;
                w86Var.e(0, null, false);
                w86Var.setLink(this.c.k1.link);
                w86Var.setRevoke(this.c.k1.revoked);
                w86Var.setPermanent(this.c.k1.permanent);
                w86Var.setCanEdit(this.c.d2);
                w86Var.b(!this.c.d2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    mw5 mw5Var = (mw5) rc9Var.a;
                    int i6 = this.c.k1.usage_limit;
                    if (i6 <= 0) {
                        mw5Var.a.setVisibility(8);
                        return;
                    } else {
                        mw5Var.a.setText(rf6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        mw5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    nw5 nw5Var = (nw5) rc9Var.a;
                    kxb kxbVar3 = this.c.k1;
                    gyc gycVar2 = kxbVar3.subscription_pricing;
                    int i7 = kxbVar3.usage;
                    nw5Var.getClass();
                    if (gycVar2 != null) {
                        int i8 = gycVar2.period;
                        if (i8 == 2592000) {
                            nw5Var.b.setText(n2b.j1(false, rf6.a0(null, null, 2131748528, Long.valueOf(gycVar2.amount)).concat(i7 > 0 ? loa.k(i7, " x ") : ""), 0.8f, null));
                            TextView textView = nw5Var.c;
                            if (i7 == 0) {
                                a0 = rf6.M0(2131747721, null);
                            } else {
                                wj0 h = wj0.h();
                                double d = gycVar2.amount / 1000.0d;
                                qw5 qw5Var3 = nw5Var.f;
                                int i9 = qw5.g2;
                                a0 = rf6.a0(null, null, 2131748527, h.e((long) (d * gg7.w1(qw5Var3.a).r4.K3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = nw5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(n2b.j1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(gycVar2.amount), str4).concat(i7 > 0 ? loa.k(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = nw5Var.c;
                        if (i7 == 0) {
                            format = rf6.M0(2131747721, null);
                        } else {
                            wj0 h2 = wj0.h();
                            double d2 = gycVar2.amount / 1000.0d;
                            qw5 qw5Var4 = nw5Var.f;
                            int i10 = qw5.g2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * gg7.w1(qw5Var4.a).r4.K3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            pw5 pw5Var = (pw5) rc9Var.a;
            pm.r(pw5Var.x);
            pw5Var.y = false;
            bwe.X(pw5Var.getTextView(), ave.v6, null);
            pw5Var.setFixedSize(0);
            kxb kxbVar4 = this.c.k1;
            if (kxbVar4.revoked) {
                pw5Var.setText(rf6.M0(2131748537, null));
                return;
            }
            if (kxbVar4.expired) {
                int i11 = kxbVar4.usage_limit;
                if (i11 > 0 && i11 == kxbVar4.usage) {
                    pw5Var.setText(rf6.M0(2131748538, null));
                    return;
                } else {
                    pw5Var.setText(rf6.M0(2131748539, null));
                    bwe.X(pw5Var.getTextView(), ave.j7, null);
                    return;
                }
            }
            if (kxbVar4.expire_date <= 0) {
                pw5Var.setFixedSize(-1);
                pw5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            qw5 qw5Var5 = this.c;
            long j2 = (qw5Var5.b2 * 1000) + currentTimeMillis;
            long j3 = qw5Var5.k1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                pw5Var.setText(rf6.a0("LinkExpiresIn", null, 2131748552, rf6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            pw5Var.y = true;
            bt3 bt3Var = pw5Var.x;
            pm.r(bt3Var);
            if (pw5Var.y) {
                pm.i3(bt3Var, 500L);
            }
            pw5Var.setText(rf6.a0("LinkExpiresInTime", null, 2131748551, str5));
            return;
        }
        ow5 ow5Var = (ow5) rc9Var.a;
        qw5 qw5Var6 = this.c;
        if (i == qw5Var6.q1) {
            j = qw5Var6.k1.admin_id;
            csbVar = null;
        } else {
            int i13 = qw5Var6.v1;
            ArrayList arrayList = qw5Var6.W1;
            int i14 = qw5Var6.y1;
            if (i14 != -1 && i >= i14) {
                arrayList = qw5Var6.X1;
                i13 = i14;
            }
            int i15 = qw5Var6.H1;
            if (i15 != -1 && i >= i15) {
                arrayList = qw5Var6.Y1;
                i13 = i15;
            }
            csb csbVar2 = (csb) arrayList.get(i - i13);
            j = csbVar2.user_id;
            csbVar = csbVar2;
        }
        s8d s8dVar2 = (s8d) this.c.l1.get(Long.valueOf(j));
        lqb lqbVar = this.c.m1;
        if (lqbVar != null && lqbVar.participants != null) {
            for (int i16 = 0; i16 < this.c.m1.participants.participants.size(); i16++) {
                if (this.c.m1.participants.participants.get(i16).user_id == j) {
                    ksbVar = this.c.m1.participants.participants.get(i16);
                    break;
                }
            }
        }
        ksbVar = null;
        qw5 qw5Var7 = this.c;
        if (i == qw5Var7.q1) {
            s8dVar2 = (s8d) qw5Var7.l1.get(Long.valueOf(j));
            if (s8dVar2 == null) {
                s8dVar2 = gg7.w1(this.c.a).b2(Long.valueOf(this.c.k1.admin_id));
            }
            if (s8dVar2 != null) {
                str = rf6.s(this.c.k1.date, false);
                s8dVar = s8dVar2;
                if (i != this.c.q1 && ksbVar != null) {
                    if (ksbVar instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) ksbVar).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = rf6.M0(2131752356, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = rf6.M0(2131752457, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == zhf.h(this.c.a).e();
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
                        String str7 = ksbVar.rank;
                        if (ksbVar instanceof osb) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = rf6.M0(2131752356, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (ksbVar instanceof msb) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = rf6.M0(2131752457, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = ksbVar.inviter_id == zhf.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    ow5Var.a(str2, z2, z3, !iif.D(s8dVar) && gd2.h(gg7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new iw5(this, s8dVar, str2, z2, z3, z, (byte) 0));
                    ow5Var.e(s8dVar, null, str, false);
                    qw5Var = this.c;
                    if (i == qw5Var.q1 || (gycVar = qw5Var.k1.subscription_pricing) == null || csbVar == null) {
                        return;
                    }
                    int i17 = csbVar.date;
                    TextView textView4 = ow5Var.g0;
                    TextView textView5 = ow5Var.f0;
                    SpannableStringBuilder j1 = n2b.j1(false, "⭐️" + gycVar.amount, 0.7f, null);
                    int i18 = gycVar.period;
                    String M0 = i18 == 2592000 ? rf6.M0(2131744474, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(j1);
                    textView4.setText(M0);
                    ow5Var.h((int) Math.max(wj5.h(j1, textView5.getPaint()), wj5.h(M0, textView4.getPaint())), true);
                    ow5Var.c.l(rf6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                ow5Var.a(str2, z2, z3, !iif.D(s8dVar) && gd2.h(gg7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new iw5(this, s8dVar, str2, z2, z3, z, (byte) 0));
                ow5Var.e(s8dVar, null, str, false);
                qw5Var = this.c;
                if (i == qw5Var.q1) {
                    return;
                } else {
                    return;
                }
            }
        }
        s8dVar = s8dVar2;
        str = null;
        if (i != this.c.q1) {
        }
        str2 = null;
        z = false;
        z2 = false;
        z3 = false;
        ow5Var.a(str2, z2, z3, !iif.D(s8dVar) && gd2.h(gg7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new iw5(this, s8dVar, str2, z2, z3, z, (byte) 0));
        ow5Var.e(s8dVar, null, str, false);
        qw5Var = this.c;
        if (i == qw5Var.q1) {
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        qw5 qw5Var = this.c;
        switch (i) {
            case 1:
                view = new ow5(context);
                break;
            case 2:
                int i2 = ave.U6;
                View igaVar = new iga(context, ave.v0(null, i2, false), 0);
                bwe.h(i2, null, igaVar);
                view = igaVar;
                break;
            case 3:
                jw5 jw5Var = new jw5(this, context, qw5Var.N1, qw5Var, qw5Var.a2);
                jw5Var.setDelegate(new bn3((Object) this, (byte) 13));
                jw5Var.setLayoutParams(new dc9(-1, -2));
                view = jw5Var;
                break;
            case 4:
                view = new pw5(qw5Var, context);
                break;
            case 5:
                zm4 zm4Var = new zm4(context, null);
                zm4Var.setIsSingleCell(true);
                zm4Var.setViewType(10);
                zm4Var.x = false;
                zm4Var.setPaddingLeft(pm.M(10.0f));
                view = zm4Var;
                break;
            case 6:
                view = new b72(context, (byte) 11);
                break;
            case 7:
                view = new iga(context, (dd8) null);
                break;
            case 8:
                mw5 mw5Var = new mw5(context);
                TextView textView = new TextView(context);
                mw5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                bwe.X(textView, ave.s6, null);
                textView.setGravity(1);
                mw5Var.addView(textView, g2i.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view = mw5Var;
                break;
            case 9:
                view = new nw5(qw5Var, context);
                break;
            default:
                view = new qa5(context, qw5Var.K0);
                break;
        }
        return zo6.j(view, view, -1, -2);
    }
}
