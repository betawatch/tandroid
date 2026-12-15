// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g5b b;

    public /* synthetic */ f5b(g5b g5bVar, byte b) {
        this.a = b;
        this.b = g5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        g5b g5bVar = this.b;
        switch (b) {
            case 0:
                g5bVar.r = false;
                g5bVar.invalidate();
                g5bVar.a();
                g5bVar.c();
                break;
            case 1:
                g5bVar.invalidate();
                break;
            default:
                g5bVar.setMessageCell(null);
                ArrayList arrayList = g5bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((db9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
