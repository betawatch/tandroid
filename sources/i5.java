// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0[] b;

    public /* synthetic */ i5(ny0[] ny0VarArr, byte b) {
        this.a = b;
        this.b = ny0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ny0[] ny0VarArr = this.b;
        switch (b) {
            case 0:
                ny0VarArr[0].dismiss();
                break;
            case 1:
                ny0VarArr[0].dismiss();
                break;
            case 2:
                ny0VarArr[0].dismiss();
                break;
            case 3:
                ny0 ny0Var = ny0VarArr[0];
                if (ny0Var != null) {
                    ny0Var.dismiss();
                    break;
                }
                break;
            case 4:
                ny0VarArr[0].dismiss();
                break;
            case 5:
                ny0VarArr[0].dismiss();
                break;
            case 6:
                ny0 ny0Var2 = ny0VarArr[0];
                if (ny0Var2 != null) {
                    ny0Var2.dismiss();
                    break;
                }
                break;
            case 7:
                ny0VarArr[0].dismiss();
                break;
            case 8:
                ny0VarArr[0].dismiss();
                break;
            default:
                ny0VarArr[0].dismiss();
                break;
        }
    }
}
