// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e1b b;

    public /* synthetic */ d1b(e1b e1bVar, byte b) {
        this.a = b;
        this.b = e1bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        e1b e1bVar = this.b;
        switch (b) {
            case 0:
                e1bVar.r = false;
                e1bVar.invalidate();
                e1bVar.a();
                e1bVar.c();
                break;
            case 1:
                e1bVar.invalidate();
                break;
            default:
                e1bVar.setMessageCell(null);
                ArrayList arrayList = e1bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((l79) obj).x(true);
                }
                arrayList.clear();
                break;
        }
    }
}
