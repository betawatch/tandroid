// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class g5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h01[] b;

    public /* synthetic */ g5(h01[] h01VarArr, byte b) {
        this.a = b;
        this.b = h01VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        h01[] h01VarArr = this.b;
        switch (b) {
            case 0:
                h01VarArr[0].dismiss();
                break;
            case 1:
                h01VarArr[0].dismiss();
                break;
            case 2:
                h01VarArr[0].dismiss();
                break;
            case 3:
                h01 h01Var = h01VarArr[0];
                if (h01Var != null) {
                    h01Var.dismiss();
                    break;
                }
                break;
            case 4:
                h01VarArr[0].dismiss();
                break;
            case 5:
                h01 h01Var2 = h01VarArr[0];
                if (h01Var2 != null) {
                    h01Var2.dismiss();
                    break;
                }
                break;
            case 6:
                h01VarArr[0].dismiss();
                break;
            case 7:
                h01VarArr[0].dismiss();
                break;
            case 8:
                h01VarArr[0].dismiss();
                break;
            default:
                h01VarArr[0].dismiss();
                break;
        }
    }
}
