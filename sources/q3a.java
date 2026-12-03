// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q3a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u3a b;

    public /* synthetic */ q3a(u3a u3aVar, byte b) {
        this.a = b;
        this.b = u3aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        u3a u3aVar = this.b;
        switch (b) {
            case 0:
                if (u3aVar.Z == null) {
                    u3aVar.dismiss();
                    break;
                }
                break;
            default:
                u3aVar.dismiss();
                break;
        }
    }
}
