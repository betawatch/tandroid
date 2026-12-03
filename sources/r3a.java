// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r3a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3a b;

    public /* synthetic */ r3a(v3a v3aVar, byte b) {
        this.a = b;
        this.b = v3aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        v3a v3aVar = this.b;
        switch (b) {
            case 0:
                if (v3aVar.Z == null) {
                    v3aVar.dismiss();
                    break;
                }
                break;
            default:
                v3aVar.dismiss();
                break;
        }
    }
}
