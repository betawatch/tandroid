// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uf1 extends yf1 {
    public final /* synthetic */ byte K = 1;
    public final /* synthetic */ be9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf1(vf1 vf1Var, Activity activity, nvb nvbVar) {
        super(activity, nvbVar);
        this.L = vf1Var;
        this.a = true;
    }

    @Override // yf1
    public final String getUsernameEditable() {
        byte b = this.K;
        be9 be9Var = this.L;
        switch (b) {
            case 0:
                return ((vf1) be9Var).c.r;
            default:
                n7 n7Var = ((mb2) be9Var).c.j3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf1(mb2 mb2Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.L = mb2Var;
    }
}
