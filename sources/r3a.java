// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
