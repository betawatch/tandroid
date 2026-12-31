// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy0[] b;

    public /* synthetic */ i5(sy0[] sy0VarArr, byte b) {
        this.a = b;
        this.b = sy0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sy0[] sy0VarArr = this.b;
        switch (b) {
            case 0:
                sy0VarArr[0].dismiss();
                break;
            case 1:
                sy0VarArr[0].dismiss();
                break;
            case 2:
                sy0VarArr[0].dismiss();
                break;
            case 3:
                sy0 sy0Var = sy0VarArr[0];
                if (sy0Var != null) {
                    sy0Var.dismiss();
                    break;
                }
                break;
            case 4:
                sy0VarArr[0].dismiss();
                break;
            case 5:
                sy0VarArr[0].dismiss();
                break;
            case 6:
                sy0 sy0Var2 = sy0VarArr[0];
                if (sy0Var2 != null) {
                    sy0Var2.dismiss();
                    break;
                }
                break;
            case 7:
                sy0VarArr[0].dismiss();
                break;
            case 8:
                sy0VarArr[0].dismiss();
                break;
            default:
                sy0VarArr[0].dismiss();
                break;
        }
    }
}
