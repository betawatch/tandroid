// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class b05 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d05 b;

    public /* synthetic */ b05(d05 d05Var, byte b) {
        this.a = b;
        this.b = d05Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d05 d05Var = this.b;
        switch (b) {
            case 0:
                d05Var.c(null);
                break;
            default:
                d05Var.d();
                break;
        }
    }
}
