// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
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
                ArrayList arrayList = j5bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((gb9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
