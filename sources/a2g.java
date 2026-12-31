// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class a2g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c2g b;

    public /* synthetic */ a2g(c2g c2gVar, byte b) {
        this.a = b;
        this.b = c2gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c2g c2gVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c2gVar.getResourceProvider(), c2gVar.getParentActivity());
                alertDialog$Builder.a.X = rf6.M0(2131742530, null);
                c50.v(null, 2131747363, alertDialog$Builder, null);
                break;
            default:
                c2gVar.k0();
                break;
        }
    }
}
