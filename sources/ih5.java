// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ih5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sh5 b;

    public /* synthetic */ ih5(sh5 sh5Var, byte b) {
        this.a = b;
        this.b = sh5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sh5 sh5Var = this.b;
        switch (b) {
            case 0:
                if (!sh5Var.a() && !sh5Var.d) {
                    sh5Var.d = false;
                    if (!sh5Var.f) {
                        sh5Var.f = true;
                        sh5Var.b.c();
                    }
                    if (!sh5Var.e) {
                        sh5Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!sh5Var.a() && !sh5Var.d) {
                    sh5Var.d = false;
                    if (!sh5Var.f) {
                        sh5Var.f = true;
                        sh5Var.b.c();
                    }
                    if (!sh5Var.e) {
                        sh5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
