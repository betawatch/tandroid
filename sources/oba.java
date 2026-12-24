// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class oba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qba b;

    public /* synthetic */ oba(qba qbaVar, byte b) {
        this.a = b;
        this.b = qbaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qba qbaVar = this.b;
        switch (b) {
            case 0:
                qbaVar.o = false;
                qbaVar.l = false;
                break;
            case 1:
                qbaVar.o = false;
                break;
            case 2:
                qbaVar.k();
                break;
            case 3:
                qbaVar.g(false);
                break;
            default:
                if (!qbaVar.o) {
                    qbaVar.o = true;
                    ArrayList arrayList = new ArrayList(qbaVar.j);
                    et7 a0 = et7.a0(qbaVar.a);
                    a0.a.b(new dd9(qbaVar, a0, arrayList, (byte) 19));
                    break;
                }
                break;
        }
    }
}
