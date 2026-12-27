// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fsb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ksb b;

    public /* synthetic */ fsb(ksb ksbVar, byte b) {
        this.a = b;
        this.b = ksbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ksb ksbVar = this.b;
        switch (b) {
            case 0:
                ksbVar.V0();
                break;
            default:
                ksbVar.Y0();
                break;
        }
    }
}
