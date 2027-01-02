// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oja implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sja b;

    public /* synthetic */ oja(sja sjaVar, byte b) {
        this.a = b;
        this.b = sjaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sja sjaVar = this.b;
        switch (b) {
            case 0:
                if (!sjaVar.R && sjaVar.Q) {
                    sjaVar.y(true);
                    break;
                } else {
                    e6 e6Var = sjaVar.n0;
                    if (e6Var != null) {
                        e6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (sjaVar.s.length() != 0) {
                    sjaVar.s.setText("");
                } else if (sjaVar.L()) {
                    while (sjaVar.L()) {
                        sjaVar.W();
                    }
                } else if (sjaVar.Q()) {
                    sjaVar.v();
                }
                sjaVar.s.requestFocus();
                pm.J3(sjaVar.s);
                break;
            default:
                if (sjaVar.s.length() == 0) {
                    if (!sjaVar.Q()) {
                        sjaVar.y(true);
                        break;
                    } else {
                        sjaVar.v();
                        break;
                    }
                } else {
                    sjaVar.s.setText("");
                    break;
                }
        }
    }
}
