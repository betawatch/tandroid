// default package

import android.content.Context;
import androidx.media3.effect.SingleInputVideoGraph$Factory;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hk7 implements bnf {
    public final /* synthetic */ byte a;
    public final rmf b;

    public hk7() {
        this.a = (byte) 1;
        this.b = new li8();
    }

    @Override // bnf
    public final dnf a(Context context, nl2 nl2Var, cnf cnfVar, Executor executor, long j, boolean z) {
        byte b = this.a;
        rmf rmfVar = this.b;
        switch (b) {
            case 0:
                return new ik7(context, (ae3) rmfVar, nl2Var, cnfVar, executor, z);
            default:
                try {
                    return ((bnf) SingleInputVideoGraph$Factory.class.getConstructor(rmf.class).newInstance((li8) rmfVar)).a(context, nl2Var, cnfVar, executor, j, z);
                } catch (Exception e) {
                    d7a.q(e);
                    return null;
                }
        }
    }

    public hk7(ae3 ae3Var) {
        this.a = (byte) 0;
        this.b = ae3Var;
    }
}
