// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class c1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1d b;

    public /* synthetic */ c1d(d1d d1dVar, byte b) {
        this.a = b;
        this.b = d1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d1d d1dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d1dVar.getResourceProvider(), d1dVar.getParentActivity());
                alertDialog$Builder.a.U = fg6.M0(2131742717, null);
                f10.u(null, 2131747506, alertDialog$Builder, null);
                break;
            default:
                d1dVar.d0();
                break;
        }
    }
}
