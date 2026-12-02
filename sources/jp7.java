// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq7 b;

    public /* synthetic */ jp7(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                hq7Var.e1();
                break;
            default:
                hq7Var.finishPreviewFragment();
                break;
        }
    }
}
