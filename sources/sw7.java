// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ jq7 b;
    public final /* synthetic */ fq7[] c;

    public /* synthetic */ sw7(jq7 jq7Var, fq7[] fq7VarArr) {
        this.b = jq7Var;
        this.c = fq7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fq7[] fq7VarArr = this.c;
        jq7 jq7Var = this.b;
        switch (b) {
            case 0:
                fq7 fq7Var = fq7VarArr[0];
                if (fq7Var != null) {
                    jq7Var.n(fq7Var, 1);
                    fq7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(jq7Var, fq7VarArr);
                break;
        }
    }

    public /* synthetic */ sw7(fq7[] fq7VarArr, jq7 jq7Var) {
        this.c = fq7VarArr;
        this.b = jq7Var;
    }
}
