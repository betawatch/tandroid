// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class gba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iba b;

    public /* synthetic */ gba(iba ibaVar, byte b) {
        this.a = b;
        this.b = ibaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iba ibaVar = this.b;
        switch (b) {
            case 0:
                ibaVar.o = false;
                ibaVar.l = false;
                break;
            case 1:
                ibaVar.o = false;
                break;
            case 2:
                ibaVar.k();
                break;
            case 3:
                ibaVar.g(false);
                break;
            default:
                if (!ibaVar.o) {
                    ibaVar.o = true;
                    ArrayList arrayList = new ArrayList(ibaVar.j);
                    at7 b0 = at7.b0(ibaVar.a);
                    b0.a.b(new zc9(ibaVar, b0, arrayList, (byte) 19));
                    break;
                }
                break;
        }
    }
}
