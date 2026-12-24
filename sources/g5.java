// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i01[] b;

    public /* synthetic */ g5(i01[] i01VarArr, byte b) {
        this.a = b;
        this.b = i01VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        i01[] i01VarArr = this.b;
        switch (b) {
            case 0:
                i01VarArr[0].dismiss();
                break;
            case 1:
                i01VarArr[0].dismiss();
                break;
            case 2:
                i01VarArr[0].dismiss();
                break;
            case 3:
                i01 i01Var = i01VarArr[0];
                if (i01Var != null) {
                    i01Var.dismiss();
                    break;
                }
                break;
            case 4:
                i01VarArr[0].dismiss();
                break;
            case 5:
                i01 i01Var2 = i01VarArr[0];
                if (i01Var2 != null) {
                    i01Var2.dismiss();
                    break;
                }
                break;
            case 6:
                i01VarArr[0].dismiss();
                break;
            case 7:
                i01VarArr[0].dismiss();
                break;
            case 8:
                i01VarArr[0].dismiss();
                break;
            default:
                i01VarArr[0].dismiss();
                break;
        }
    }
}
