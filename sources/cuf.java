// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class cuf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ euf b;

    public /* synthetic */ cuf(euf eufVar, byte b) {
        this.a = b;
        this.b = eufVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        euf eufVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eufVar.getResourceProvider(), eufVar.getParentActivity());
                alertDialog$Builder.a.X = fj6.M0(2131742532, null);
                h50.v(null, 2131747363, alertDialog$Builder, null);
                break;
            default:
                eufVar.l0();
                break;
        }
    }
}
