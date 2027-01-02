// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hqa implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;
    public final /* synthetic */ bx7[] c;
    public final /* synthetic */ kxc d;

    public /* synthetic */ hqa(bta btaVar, bx7[] bx7VarArr, kxc kxcVar, byte b) {
        this.a = b;
        this.b = btaVar;
        this.c = bx7VarArr;
        this.d = kxcVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        bx7[] bx7VarArr = this.c;
        bta btaVar = this.b;
        byte b2 = 8;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                bx7VarArr[0].dismiss();
                Context context = btaVar.getContext();
                int i = btaVar.a;
                long longValue = l.longValue();
                ave aveVar = btaVar.K0;
                e61 e61Var = btaVar.e2;
                Objects.requireNonNull(e61Var);
                w57 w57Var = new w57(e61Var, (byte) 8);
                d41 j = btaVar.j();
                opa opaVar = new opa(btaVar, b2);
                HashMap hashMap = ww7.a;
                kxc kxcVar = this.d;
                if (kxcVar != null && !TextUtils.isEmpty(kxcVar.slug)) {
                    kje kjeVar = new kje();
                    kjeVar.slug = kxcVar.slug;
                    kjeVar.amount = longValue;
                    String j2 = ww7.j(kxcVar);
                    ww7.s(context, i, kjeVar, kxcVar.onchain_sale ? Boolean.valueOf(kxcVar.fixed_sale) : null, aveVar, w57Var, j, new mw7(longValue, kxcVar, context, i, aveVar, j2, opaVar), null);
                    break;
                }
                break;
            default:
                bx7VarArr[0].dismiss();
                Context context2 = btaVar.getContext();
                int i2 = btaVar.a;
                long longValue2 = l.longValue();
                ave aveVar2 = btaVar.K0;
                e61 e61Var2 = btaVar.e2;
                Objects.requireNonNull(e61Var2);
                w57 w57Var2 = new w57(e61Var2, (byte) 8);
                d41 j3 = btaVar.j();
                opa opaVar2 = new opa(btaVar, (byte) 9);
                HashMap hashMap2 = ww7.a;
                kxc kxcVar2 = this.d;
                if (!TextUtils.isEmpty(kxcVar2.slug)) {
                    kje kjeVar2 = new kje();
                    kjeVar2.slug = kxcVar2.slug;
                    kjeVar2.amount = longValue2;
                    ww7.s(context2, i2, kjeVar2, Boolean.TRUE, aveVar2, w57Var2, j3, new mw7(kxcVar2, longValue2, context2, i2, aveVar2, ww7.j(kxcVar2), opaVar2), null);
                    break;
                }
                break;
        }
    }
}
