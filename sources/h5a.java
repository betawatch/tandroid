// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h5a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l5a b;

    public /* synthetic */ h5a(l5a l5aVar, byte b) {
        this.a = b;
        this.b = l5aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                l5aVar.Z1.clear();
                l5aVar.T1.d.b(true);
                l5aVar.j1(true, false);
                break;
            default:
                l5aVar.e1(false);
                break;
        }
    }
}
