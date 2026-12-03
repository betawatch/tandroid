// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class tc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jf b;

    public /* synthetic */ tc4(jf jfVar, byte b) {
        this.a = b;
        this.b = jfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jf jfVar = this.b;
        switch (b) {
            case 0:
                ((bd4) jfVar.c).a(jfVar.b, -4, (ArrayList) jfVar.d);
                break;
            case 1:
                ((bd4) jfVar.c).a(jfVar.b, -3, (ArrayList) jfVar.d);
                break;
            default:
                ((bd4) jfVar.c).a(jfVar.b, -4, (ArrayList) jfVar.d);
                break;
        }
    }
}
