// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wo7 b;

    public /* synthetic */ b75(wo7 wo7Var, byte b) {
        this.a = b;
        this.b = wo7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wo7 wo7Var = this.b;
        switch (b) {
            case 0:
                wo7Var.dismiss();
                break;
            default:
                wo7Var.dismiss();
                break;
        }
    }
}
