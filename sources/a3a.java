// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a3a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e3a b;

    public /* synthetic */ a3a(e3a e3aVar, byte b) {
        this.a = b;
        this.b = e3aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        e3a e3aVar = this.b;
        switch (b) {
            case 0:
                if (e3aVar.Z == null) {
                    e3aVar.dismiss();
                    break;
                }
                break;
            default:
                e3aVar.dismiss();
                break;
        }
    }
}
