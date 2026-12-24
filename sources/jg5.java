// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jg5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oz7 b;

    public /* synthetic */ jg5(oz7 oz7Var, byte b) {
        this.a = b;
        this.b = oz7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        oz7 oz7Var = this.b;
        switch (b) {
            case 0:
                oz7Var.dismiss();
                break;
            default:
                oz7Var.dismiss();
                break;
        }
    }
}
