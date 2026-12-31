// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cci implements xai {
    public final w56 a;
    public final q9i b;

    public cci(Context context, q9i q9iVar) {
        this.b = q9iVar;
        y61 y61Var = y61.e;
        ocf.b(context);
        mcf c = ocf.a().c(y61Var);
        if (y61.d.contains(new y44("json"))) {
            new w56(new sbi(c, (byte) 0));
        }
        this.a = new w56(new sbi(c, (byte) 1));
    }

    @Override // xai
    public final void a(yy yyVar) {
        this.b.getClass();
        ((ncf) this.a.get()).a(yyVar.b ? mb0.a(yyVar.l()) : new mb0(null, yyVar.l(), xr8.b, null), new v8f((byte) 8));
    }
}
