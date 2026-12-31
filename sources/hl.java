// default package

import android.net.Uri;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class hl implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl b;

    public /* synthetic */ hl(jl jlVar, byte b) {
        this.a = b;
        this.b = jlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jl jlVar = this.b;
        switch (b) {
            case 0:
                jlVar.a.unregisterReceiver(jlVar.d);
                break;
            case 1:
                jlVar.a();
                break;
            default:
                Uri uri = jl.g;
                jlVar.b();
                break;
        }
    }
}
