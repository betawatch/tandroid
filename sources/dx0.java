// default package

import android.content.DialogInterface;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dx0(hy0 hy0Var, boolean[] zArr, ey0 ey0Var, String str) {
        this.a = (byte) 0;
        this.c = hy0Var;
        this.b = zArr;
        this.d = ey0Var;
        this.e = str;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        boolean[] zArr = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                hy0 hy0Var = (hy0) obj3;
                ey0 ey0Var = (ey0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str, "req_id"));
                    break;
                }
                break;
            case 1:
                k5c[] k5cVarArr = (k5c[]) obj3;
                d01[] d01VarArr = (d01[]) obj2;
                d01[] d01VarArr2 = (d01[]) obj;
                zArr[0] = true;
                k5c k5cVar = k5cVarArr[0];
                if (k5cVar != null) {
                    Arrays.fill(k5cVar.challenge_answer, (byte) 0);
                    k5cVarArr[0] = null;
                }
                d01 d01Var = d01VarArr[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                    d01VarArr[0] = null;
                }
                o68.a = null;
                d01 d01Var2 = d01VarArr2[0];
                if (d01Var2 != null) {
                    d01Var2.dismiss();
                    d01VarArr2[0] = null;
                    break;
                }
                break;
            case 2:
                qhe qheVar = (qhe) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                jhe jheVar = (jhe) obj;
                if (qheVar != null && !zArr[0]) {
                    qheVar.a(Boolean.FALSE);
                    if (!zArr2[0]) {
                        jheVar.a("cancelled", 0L);
                        zArr2[0] = true;
                        break;
                    }
                }
                break;
            default:
                qhe qheVar2 = (qhe) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                qhe qheVar3 = (qhe) obj;
                if (qheVar2 != null && !zArr[0]) {
                    qheVar2.a(Boolean.FALSE);
                    if (!zArr3[0] && qheVar3 != null) {
                        qheVar3.a("cancelled");
                        zArr3[0] = true;
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ dx0(sgb sgbVar, qhe qheVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = qheVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public /* synthetic */ dx0(boolean[] zArr, k5c[] k5cVarArr, d01[] d01VarArr, d01[] d01VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = k5cVarArr;
        this.d = d01VarArr;
        this.e = d01VarArr2;
    }
}
