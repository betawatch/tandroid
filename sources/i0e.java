// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i0e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n0e b;

    public /* synthetic */ i0e(n0e n0eVar, byte b) {
        this.a = b;
        this.b = n0eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n0e n0eVar = this.b;
        switch (b) {
            case 0:
                new w09((e) n0eVar, 11, false).show();
                break;
            default:
                n0eVar.e.requestFocus();
                an.J3(n0eVar.e);
                break;
        }
    }
}
