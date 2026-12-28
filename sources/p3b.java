// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class p3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q3b b;

    public /* synthetic */ p3b(q3b q3bVar, byte b) {
        this.a = b;
        this.b = q3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        q3b q3bVar = this.b;
        switch (b) {
            case 0:
                q3bVar.r = false;
                q3bVar.invalidate();
                q3bVar.a();
                q3bVar.c();
                break;
            case 1:
                q3bVar.invalidate();
                break;
            default:
                q3bVar.setMessageCell(null);
                ArrayList arrayList = q3bVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((pa9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
