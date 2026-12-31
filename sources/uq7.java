// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uq7 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uq7(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        int i = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((wq7) obj2).l0(i, j, (jxb) obj);
                break;
            case 1:
                qz7 qz7Var = (qz7) obj2;
                Long l = (Long) obj;
                if (!qz7Var.L) {
                    final Context context = qz7Var.getContext();
                    final int i2 = qz7Var.a;
                    final nxc nxcVar = qz7Var.k1;
                    final long j2 = qz7Var.l1;
                    long longValue = l.longValue();
                    final wue wueVar = qz7Var.K0;
                    k61 k61Var = qz7Var.u1;
                    Objects.requireNonNull(k61Var);
                    final i87 i87Var = new i87(k61Var, (byte) 8);
                    final j41 j41Var = new j41(qz7Var.c, qz7Var.K0);
                    final pz7 pz7Var = new pz7(qz7Var, (byte) 1);
                    final pz7 pz7Var2 = new pz7(qz7Var, (byte) 2);
                    HashMap hashMap = uy7.a;
                    wie wieVar = new wie();
                    wieVar.slug = nxcVar.slug;
                    final long j3 = this.b;
                    wieVar.amount = j3;
                    wieVar.duration = i;
                    wieVar.random_id = longValue;
                    mz7.j(nxcVar);
                    i87Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(wieVar, new mc((byte) 0), new rjf() { // from class: ry7
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r13v0 */
                        /* JADX WARN: Type inference failed for: r13v1, types: [g61[], java.lang.String, lqe[]] */
                        /* JADX WARN: Type inference failed for: r13v5 */
                        @Override // rjf
                        public final void a(Object obj3, Object obj4) {
                            ly7 ly7Var;
                            erd erdVar = (erd) obj3;
                            jxb jxbVar = (jxb) obj4;
                            i87.this.a(Boolean.FALSE);
                            int i3 = i2;
                            nxc nxcVar2 = nxcVar;
                            Context context2 = context;
                            wue wueVar2 = wueVar;
                            j41 j41Var2 = j41Var;
                            if (erdVar == null || erdVar.message == null) {
                                if (jxbVar != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(jxbVar.text)) {
                                    String str = nxcVar2.slug;
                                    wi7 c0 = wi7.c0(i3);
                                    c0.a.b(new zf7(c0, str, (byte) 14));
                                }
                                mz7.v(context2, i3, wueVar2, j41Var2, jxbVar, null);
                                return;
                            }
                            t75 p = uy7.p(context2, wueVar2, j41Var2, i3, erdVar);
                            if (p == null) {
                                return;
                            }
                            String j4 = mz7.j(nxcVar2);
                            ly7 ly7Var2 = new ly7(context2, i3, nxcVar2, wueVar2);
                            long j5 = j2;
                            String r = j5 != 0 ? nth.r(i3, j5) : null;
                            ly7Var2.c1(pm.X2(!TextUtils.isEmpty(r) ? rf6.a0(null, null, 2131749468, r, j4) : rf6.a0(null, null, 2131749469, j4)), rf6.M0(2131749467, null));
                            int h = mz7.h(nxcVar2);
                            long j6 = j3;
                            long r2 = mz7.r(h, j6);
                            long j7 = p.b;
                            long j8 = ((j7 + 99999) / 100000) * 100000;
                            long max = Math.max(0L, j8 - j6);
                            ?? r13 = 0;
                            String M0 = rf6.M0(2131749434, null);
                            SpannableStringBuilder l2 = mz7.l(j6 - r2);
                            mqe mqeVar = ly7Var2.X1;
                            mqeVar.g(M0, l2, null, null);
                            if (r2 > 0) {
                                r13 = 0;
                                mqeVar.g(rf6.M0(2131749436, null), TextUtils.concat(mz7.l(r2), " ", h61.b(mz7.i(h), null, wueVar2, null)), null, null);
                            }
                            if (j7 > j6) {
                                mqeVar.g(rf6.M0(2131749401, r13), mz7.l(max), r13, r13);
                            }
                            mqeVar.g(rf6.M0(2131749435, r13), mz7.l(j8), r13, r13);
                            mqeVar.g(rf6.M0(2131749393, r13), j4, r13, r13);
                            int i4 = erdVar.expires_at;
                            if (i4 > 0) {
                                ly7Var = ly7Var2;
                                mqeVar.g(rf6.M0(2131749437, r13), rf6.x(i4, true), r13, r13);
                            } else {
                                ly7Var = ly7Var2;
                            }
                            vbd vbdVar = new vbd();
                            vbdVar.offer_address = erdVar.offer_address;
                            if (!TextUtils.isEmpty(nxcVar2.owner_address)) {
                                vbdVar.flags |= 1;
                                vbdVar.counterparty_address = nxcVar2.owner_address;
                            }
                            vbdVar.price = j6;
                            vbdVar.amount = j7;
                            vbdVar.service_fee = r2;
                            if (i4 > 0) {
                                vbdVar.flags |= 2;
                                vbdVar.expires_at = i4;
                            }
                            p.h = vbdVar;
                            p.i = nxcVar2;
                            ly7 ly7Var3 = ly7Var;
                            ly7Var3.b1(pm.X2(rf6.M0(2131749440, null)));
                            ly7Var3.o2 = 2131749475;
                            ly7Var3.a1(p);
                            ly7Var3.s2 = new t85((Object) pz7Var2, (Object) p, i4, (byte) 21);
                            ly7Var3.Y0(new sr7(pz7Var, (byte) 6), new i87(nxcVar2, (byte) 7), new my7(context2, i3, wueVar2, ly7Var3, (byte) 1));
                            ly7Var3.show();
                        }
                    });
                    break;
                }
                break;
            default:
                ((tla) obj2).K0(i, j, (ArrayList) obj);
                break;
        }
    }
}
