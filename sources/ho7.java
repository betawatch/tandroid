// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho7 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ho7(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        int i = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((jo7) obj2).k0(i, j, (bvb) obj);
                break;
            case 1:
                ax7 ax7Var = (ax7) obj2;
                Long l = (Long) obj;
                if (!ax7Var.L) {
                    final Context context = ax7Var.getContext();
                    final int i2 = ax7Var.a;
                    final kxc kxcVar = ax7Var.k1;
                    final long j2 = ax7Var.l1;
                    long longValue = l.longValue();
                    final ave aveVar = ax7Var.K0;
                    e61 e61Var = ax7Var.u1;
                    Objects.requireNonNull(e61Var);
                    final w57 w57Var = new w57(e61Var, (byte) 8);
                    final d41 d41Var = new d41(ax7Var.c, ax7Var.K0);
                    final zw7 zw7Var = new zw7(ax7Var, (byte) 1);
                    final zw7 zw7Var2 = new zw7(ax7Var, (byte) 2);
                    HashMap hashMap = ew7.a;
                    eje ejeVar = new eje();
                    ejeVar.slug = kxcVar.slug;
                    final long j3 = this.b;
                    ejeVar.amount = j3;
                    ejeVar.duration = i;
                    ejeVar.random_id = longValue;
                    ww7.j(kxcVar);
                    w57Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(ejeVar, new mc((byte) 0), new qjf() { // from class: bw7
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r13v0 */
                        /* JADX WARN: Type inference failed for: r13v1, types: [a61[], java.lang.String, qqe[]] */
                        /* JADX WARN: Type inference failed for: r13v5 */
                        @Override // qjf
                        public final void a(Object obj3, Object obj4) {
                            vv7 vv7Var;
                            jrd jrdVar = (jrd) obj3;
                            bvb bvbVar = (bvb) obj4;
                            w57.this.a(Boolean.FALSE);
                            int i3 = i2;
                            kxc kxcVar2 = kxcVar;
                            Context context2 = context;
                            ave aveVar2 = aveVar;
                            d41 d41Var2 = d41Var;
                            if (jrdVar == null || jrdVar.message == null) {
                                if (bvbVar != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(bvbVar.text)) {
                                    String str = kxcVar2.slug;
                                    hg7 c0 = hg7.c0(i3);
                                    c0.a.b(new kd7(c0, str, (byte) 14));
                                }
                                ww7.v(context2, i3, aveVar2, d41Var2, bvbVar, null);
                                return;
                            }
                            x55 p = ew7.p(context2, aveVar2, d41Var2, i3, jrdVar);
                            if (p == null) {
                                return;
                            }
                            String j4 = ww7.j(kxcVar2);
                            vv7 vv7Var2 = new vv7(context2, i3, kxcVar2, aveVar2);
                            long j5 = j2;
                            String r = j5 != 0 ? pth.r(i3, j5) : null;
                            vv7Var2.c1(pm.X2(!TextUtils.isEmpty(r) ? md6.a0(null, null, 2131749468, r, j4) : md6.a0(null, null, 2131749469, j4)), md6.M0(2131749467, null));
                            int h = ww7.h(kxcVar2);
                            long j6 = j3;
                            long r2 = ww7.r(h, j6);
                            long j7 = p.b;
                            long j8 = ((j7 + 99999) / 100000) * 100000;
                            long max = Math.max(0L, j8 - j6);
                            ?? r13 = 0;
                            String M0 = md6.M0(2131749434, null);
                            SpannableStringBuilder l2 = ww7.l(j6 - r2);
                            rqe rqeVar = vv7Var2.X1;
                            rqeVar.g(M0, l2, null, null);
                            if (r2 > 0) {
                                r13 = 0;
                                rqeVar.g(md6.M0(2131749436, null), TextUtils.concat(ww7.l(r2), " ", b61.b(ww7.i(h), null, aveVar2, null)), null, null);
                            }
                            if (j7 > j6) {
                                rqeVar.g(md6.M0(2131749401, r13), ww7.l(max), r13, r13);
                            }
                            rqeVar.g(md6.M0(2131749435, r13), ww7.l(j8), r13, r13);
                            rqeVar.g(md6.M0(2131749393, r13), j4, r13, r13);
                            int i4 = jrdVar.expires_at;
                            if (i4 > 0) {
                                vv7Var = vv7Var2;
                                rqeVar.g(md6.M0(2131749437, r13), md6.x(i4, true), r13, r13);
                            } else {
                                vv7Var = vv7Var2;
                            }
                            zbd zbdVar = new zbd();
                            zbdVar.offer_address = jrdVar.offer_address;
                            if (!TextUtils.isEmpty(kxcVar2.owner_address)) {
                                zbdVar.counterparty_address = kxcVar2.owner_address;
                            }
                            zbdVar.price = j6;
                            zbdVar.amount = j7;
                            zbdVar.service_fee = r2;
                            if (i4 > 0) {
                                zbdVar.flags |= 2;
                                zbdVar.expires_at = i4;
                            }
                            p.h = zbdVar;
                            p.i = kxcVar2;
                            vv7 vv7Var3 = vv7Var;
                            vv7Var3.b1(pm.X2(md6.M0(2131749440, null)));
                            vv7Var3.o2 = 2131749475;
                            vv7Var3.a1(p);
                            vv7Var3.s2 = new x65((Object) zw7Var2, (Object) p, i4, (byte) 21);
                            vv7Var3.Y0(new xp7(zw7Var, (byte) 5), new w57(kxcVar2, (byte) 7), new wv7(context2, i3, aveVar2, vv7Var3, (byte) 1));
                            vv7Var3.show();
                        }
                    });
                    break;
                }
                break;
            default:
                ((yga) obj2).K0(i, j, (ArrayList) obj);
                break;
        }
    }
}
