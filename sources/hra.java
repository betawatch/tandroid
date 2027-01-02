// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hra implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;

    public /* synthetic */ hra(bta btaVar, byte b) {
        this.a = b;
        this.b = btaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bta btaVar = this.b;
        switch (b) {
            case 0:
                btaVar.U1(false);
                break;
            case 1:
                btaVar.g2();
                break;
            case 2:
                btaVar.onBackPressed();
                break;
            case 3:
                btaVar.Y1();
                break;
            case 4:
                btaVar.N1(btaVar.A1());
                break;
            case 5:
                if (!btaVar.e1()) {
                    btaVar.x2();
                    break;
                } else {
                    btaVar.z2();
                    break;
                }
            case 6:
                btaVar.onBackPressed();
                break;
            case 7:
                btaVar.S1();
                break;
            default:
                osa osaVar = btaVar.M2;
                osaVar.h.e();
                osaVar.i.e();
                osaVar.j.e();
                osaVar.k.e();
                break;
        }
    }
}
