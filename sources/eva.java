// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class eva implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;
    public final /* synthetic */ rz7[] c;
    public final /* synthetic */ nxc d;

    public /* synthetic */ eva(zxa zxaVar, rz7[] rz7VarArr, nxc nxcVar, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = rz7VarArr;
        this.d = nxcVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        rz7[] rz7VarArr = this.c;
        zxa zxaVar = this.b;
        byte b2 = 8;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                rz7VarArr[0].dismiss();
                Context context = zxaVar.getContext();
                int i = zxaVar.a;
                long longValue = l.longValue();
                wue wueVar = zxaVar.K0;
                k61 k61Var = zxaVar.e2;
                Objects.requireNonNull(k61Var);
                i87 i87Var = new i87(k61Var, (byte) 8);
                j41 j = zxaVar.j();
                rua ruaVar = new rua(zxaVar, (byte) 7);
                HashMap hashMap = mz7.a;
                nxc nxcVar = this.d;
                if (nxcVar != null && !TextUtils.isEmpty(nxcVar.slug)) {
                    cje cjeVar = new cje();
                    cjeVar.slug = nxcVar.slug;
                    cjeVar.amount = longValue;
                    String j2 = mz7.j(nxcVar);
                    mz7.s(context, i, cjeVar, nxcVar.onchain_sale ? Boolean.valueOf(nxcVar.fixed_sale) : null, wueVar, i87Var, j, new ez7(longValue, nxcVar, context, i, wueVar, j2, ruaVar), null);
                    break;
                }
                break;
            default:
                rz7VarArr[0].dismiss();
                Context context2 = zxaVar.getContext();
                int i2 = zxaVar.a;
                long longValue2 = l.longValue();
                wue wueVar2 = zxaVar.K0;
                k61 k61Var2 = zxaVar.e2;
                Objects.requireNonNull(k61Var2);
                i87 i87Var2 = new i87(k61Var2, (byte) 8);
                j41 j3 = zxaVar.j();
                rua ruaVar2 = new rua(zxaVar, b2);
                HashMap hashMap2 = mz7.a;
                nxc nxcVar2 = this.d;
                if (!TextUtils.isEmpty(nxcVar2.slug)) {
                    cje cjeVar2 = new cje();
                    cjeVar2.slug = nxcVar2.slug;
                    cjeVar2.amount = longValue2;
                    mz7.s(context2, i2, cjeVar2, Boolean.TRUE, wueVar2, i87Var2, j3, new ez7(nxcVar2, longValue2, context2, i2, wueVar2, mz7.j(nxcVar2), ruaVar2), null);
                    break;
                }
                break;
        }
    }
}
