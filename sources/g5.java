// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d01[] b;

    public /* synthetic */ g5(d01[] d01VarArr, byte b) {
        this.a = b;
        this.b = d01VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d01[] d01VarArr = this.b;
        switch (b) {
            case 0:
                d01VarArr[0].dismiss();
                break;
            case 1:
                d01VarArr[0].dismiss();
                break;
            case 2:
                d01VarArr[0].dismiss();
                break;
            case 3:
                d01 d01Var = d01VarArr[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                    break;
                }
                break;
            case 4:
                d01VarArr[0].dismiss();
                break;
            case 5:
                d01 d01Var2 = d01VarArr[0];
                if (d01Var2 != null) {
                    d01Var2.dismiss();
                    break;
                }
                break;
            case 6:
                d01VarArr[0].dismiss();
                break;
            case 7:
                d01VarArr[0].dismiss();
                break;
            case 8:
                d01VarArr[0].dismiss();
                break;
            default:
                d01VarArr[0].dismiss();
                break;
        }
    }
}
