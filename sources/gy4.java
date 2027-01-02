// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy4 b;

    public /* synthetic */ gy4(iy4 iy4Var, byte b) {
        this.a = b;
        this.b = iy4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        iy4 iy4Var = this.b;
        switch (b) {
            case 0:
                iy4Var.c(null);
                break;
            default:
                iy4Var.d();
                break;
        }
    }
}
