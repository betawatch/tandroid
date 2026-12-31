// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a91 extends mia {
    public final /* synthetic */ v81 p0;
    public final /* synthetic */ b91 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a91(b91 b91Var, Context context, v81 v81Var) {
        super(0, null, context);
        this.q0 = b91Var;
        this.p0 = v81Var;
    }

    @Override // mia
    public final void a() {
        e91 e91Var = this.q0.n;
        v81 v81Var = this.p0;
        e91Var.b((k81) v81Var.getTag(), v81Var);
    }
}
