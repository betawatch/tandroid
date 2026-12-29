// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class j3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n3a b;

    public /* synthetic */ j3a(n3a n3aVar, byte b) {
        this.a = b;
        this.b = n3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n3a n3aVar = this.b;
        switch (b) {
            case 0:
                n3aVar.o = false;
                n3aVar.l = false;
                break;
            case 1:
                n3aVar.o = false;
                break;
            case 2:
                n3aVar.k();
                break;
            case 3:
                n3aVar.g(false);
                break;
            default:
                if (!n3aVar.o) {
                    n3aVar.o = true;
                    ArrayList arrayList = new ArrayList(n3aVar.j);
                    cn7 c0 = cn7.c0(n3aVar.a);
                    c0.a.b(new e49(n3aVar, c0, arrayList, (byte) 20));
                    break;
                }
                break;
        }
    }
}
