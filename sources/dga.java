// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dga implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iga b;

    public /* synthetic */ dga(iga igaVar, byte b) {
        this.a = b;
        this.b = igaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        iga igaVar = this.b;
        switch (b) {
            case 0:
                if (igaVar.d0 == null) {
                    igaVar.dismiss();
                    break;
                }
                break;
            default:
                igaVar.dismiss();
                break;
        }
    }
}
