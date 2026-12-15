// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h5b b;

    public /* synthetic */ g5b(h5b h5bVar, byte b) {
        this.a = b;
        this.b = h5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        h5b h5bVar = this.b;
        switch (b) {
            case 0:
                h5bVar.r = false;
                h5bVar.invalidate();
                h5bVar.a();
                h5bVar.c();
                break;
            case 1:
                h5bVar.invalidate();
                break;
            default:
                h5bVar.setMessageCell(null);
                ArrayList arrayList = h5bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((eb9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
