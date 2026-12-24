// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ric implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wic b;

    public /* synthetic */ ric(wic wicVar, byte b) {
        this.a = b;
        this.b = wicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wic wicVar = this.b;
        switch (b) {
            case 0:
                new z19((e) wicVar, 11, false).show();
                break;
            default:
                wicVar.e.requestFocus();
                cn.I3(wicVar.e);
                break;
        }
    }
}
