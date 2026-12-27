// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r88 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ q28 b;
    public final /* synthetic */ m28[] c;

    public /* synthetic */ r88(q28 q28Var, m28[] m28VarArr) {
        this.b = q28Var;
        this.c = m28VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m28[] m28VarArr = this.c;
        q28 q28Var = this.b;
        switch (b) {
            case 0:
                m28 m28Var = m28VarArr[0];
                if (m28Var != null) {
                    q28Var.n(m28Var, 1);
                    m28VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(q28Var, m28VarArr);
                break;
        }
    }

    public /* synthetic */ r88(m28[] m28VarArr, q28 q28Var) {
        this.c = m28VarArr;
        this.b = q28Var;
    }
}
