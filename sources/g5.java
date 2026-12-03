// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly0[] b;

    public /* synthetic */ g5(ly0[] ly0VarArr, byte b) {
        this.a = b;
        this.b = ly0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ly0[] ly0VarArr = this.b;
        switch (b) {
            case 0:
                ly0VarArr[0].dismiss();
                break;
            case 1:
                ly0VarArr[0].dismiss();
                break;
            case 2:
                ly0VarArr[0].dismiss();
                break;
            case 3:
                ly0 ly0Var = ly0VarArr[0];
                if (ly0Var != null) {
                    ly0Var.dismiss();
                    break;
                }
                break;
            case 4:
                ly0VarArr[0].dismiss();
                break;
            case 5:
                ly0 ly0Var2 = ly0VarArr[0];
                if (ly0Var2 != null) {
                    ly0Var2.dismiss();
                    break;
                }
                break;
            case 6:
                ly0VarArr[0].dismiss();
                break;
            case 7:
                ly0VarArr[0].dismiss();
                break;
            case 8:
                ly0VarArr[0].dismiss();
                break;
            default:
                ly0VarArr[0].dismiss();
                break;
        }
    }
}
