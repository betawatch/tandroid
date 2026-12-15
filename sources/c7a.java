// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c7a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g7a b;

    public /* synthetic */ c7a(g7a g7aVar, byte b) {
        this.a = b;
        this.b = g7aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g7a g7aVar = this.b;
        switch (b) {
            case 0:
                if (g7aVar.Z == null) {
                    g7aVar.dismiss();
                    break;
                }
                break;
            default:
                g7aVar.dismiss();
                break;
        }
    }
}
