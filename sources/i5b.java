// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class i5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j5b b;

    public /* synthetic */ i5b(j5b j5bVar, byte b) {
        this.a = b;
        this.b = j5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        j5b j5bVar = this.b;
        switch (b) {
            case 0:
                j5bVar.r = false;
                j5bVar.invalidate();
                j5bVar.a();
                j5bVar.c();
                break;
            case 1:
                j5bVar.invalidate();
                break;
            default:
                j5bVar.setMessageCell(null);
                ArrayList arrayList = j5bVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ic9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
