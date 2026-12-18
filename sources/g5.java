// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz0[] b;

    public /* synthetic */ g5(jz0[] jz0VarArr, byte b) {
        this.a = b;
        this.b = jz0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jz0[] jz0VarArr = this.b;
        switch (b) {
            case 0:
                jz0VarArr[0].dismiss();
                break;
            case 1:
                jz0VarArr[0].dismiss();
                break;
            case 2:
                jz0VarArr[0].dismiss();
                break;
            case 3:
                jz0 jz0Var = jz0VarArr[0];
                if (jz0Var != null) {
                    jz0Var.dismiss();
                    break;
                }
                break;
            case 4:
                jz0VarArr[0].dismiss();
                break;
            case 5:
                jz0 jz0Var2 = jz0VarArr[0];
                if (jz0Var2 != null) {
                    jz0Var2.dismiss();
                    break;
                }
                break;
            case 6:
                jz0VarArr[0].dismiss();
                break;
            case 7:
                jz0VarArr[0].dismiss();
                break;
            case 8:
                jz0VarArr[0].dismiss();
                break;
            default:
                jz0VarArr[0].dismiss();
                break;
        }
    }
}
