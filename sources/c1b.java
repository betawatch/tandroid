// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1b b;

    public /* synthetic */ c1b(d1b d1bVar, byte b) {
        this.a = b;
        this.b = d1bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        d1b d1bVar = this.b;
        switch (b) {
            case 0:
                d1bVar.r = false;
                d1bVar.invalidate();
                d1bVar.a();
                d1bVar.c();
                break;
            case 1:
                d1bVar.invalidate();
                break;
            default:
                d1bVar.setMessageCell(null);
                ArrayList arrayList = d1bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((k79) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
