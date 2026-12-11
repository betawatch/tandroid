// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r3b b;

    public /* synthetic */ q3b(r3b r3bVar, byte b) {
        this.a = b;
        this.b = r3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        r3b r3bVar = this.b;
        switch (b) {
            case 0:
                r3bVar.r = false;
                r3bVar.invalidate();
                r3bVar.a();
                r3bVar.c();
                break;
            case 1:
                r3bVar.invalidate();
                break;
            default:
                r3bVar.setMessageCell(null);
                ArrayList arrayList = r3bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((z99) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
