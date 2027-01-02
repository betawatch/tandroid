// default package

import android.content.DialogInterface;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ov0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ov0(sw0 sw0Var, boolean[] zArr, qw0 qw0Var, String str) {
        this.a = (byte) 0;
        this.c = sw0Var;
        this.b = zArr;
        this.d = qw0Var;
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
                sw0 sw0Var = (sw0) obj3;
                qw0 qw0Var = (qw0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    sw0Var.u(qw0Var, "requested_chat_failed", sw0.x(str, "req_id"));
                    break;
                }
                break;
            case 1:
                f6c[] f6cVarArr = (f6c[]) obj3;
                ny0[] ny0VarArr = (ny0[]) obj2;
                ny0[] ny0VarArr2 = (ny0[]) obj;
                zArr[0] = true;
                f6c f6cVar = f6cVarArr[0];
                if (f6cVar != null) {
                    Arrays.fill(f6cVar.challenge_answer, (byte) 0);
                    f6cVarArr[0] = null;
                }
                ny0 ny0Var = ny0VarArr[0];
                if (ny0Var != null) {
                    ny0Var.dismiss();
                    ny0VarArr[0] = null;
                }
                q5i.a = null;
                ny0 ny0Var2 = ny0VarArr2[0];
                if (ny0Var2 != null) {
                    ny0Var2.dismiss();
                    ny0VarArr2[0] = null;
                    break;
                }
                break;
            case 2:
                xjf xjfVar = (xjf) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                xjf xjfVar2 = (xjf) obj;
                if (xjfVar != null && !zArr[0]) {
                    xjfVar.a(Boolean.FALSE);
                    if (!zArr2[0] && xjfVar2 != null) {
                        xjfVar2.a("cancelled");
                        zArr2[0] = true;
                        break;
                    }
                }
                break;
            default:
                xjf xjfVar3 = (xjf) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                qjf qjfVar = (qjf) obj;
                if (xjfVar3 != null && !zArr[0]) {
                    xjfVar3.a(Boolean.FALSE);
                    if (!zArr3[0]) {
                        qjfVar.a("cancelled", 0L);
                        zArr3[0] = true;
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ov0(nva nvaVar, xjf xjfVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = xjfVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public /* synthetic */ ov0(boolean[] zArr, f6c[] f6cVarArr, ny0[] ny0VarArr, ny0[] ny0VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = f6cVarArr;
        this.d = ny0VarArr;
        this.e = ny0VarArr2;
    }
}
