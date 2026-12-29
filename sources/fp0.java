// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bxb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ubf e;

    public /* synthetic */ fp0(bxb bxbVar, int i, ArrayList arrayList, ubf ubfVar, byte b) {
        this.a = b;
        this.b = bxbVar;
        this.c = i;
        this.d = arrayList;
        this.e = ubfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ubf ubfVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        bxb bxbVar = this.b;
        switch (b) {
            case 0:
                if (bxbVar == null) {
                    mp0.o(i, arrayList);
                }
                ubfVar.a(arrayList);
                break;
            default:
                if (bxbVar == null) {
                    mp0.o(i, arrayList);
                }
                ubfVar.a(arrayList);
                break;
        }
    }
}
