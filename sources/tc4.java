// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
