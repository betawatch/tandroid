// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sa5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ct7 b;

    public /* synthetic */ sa5(ct7 ct7Var, byte b) {
        this.a = b;
        this.b = ct7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ct7 ct7Var = this.b;
        switch (b) {
            case 0:
                ct7Var.dismiss();
                break;
            default:
                ct7Var.dismiss();
                break;
        }
    }
}
