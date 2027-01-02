// default package

import android.net.Uri;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
