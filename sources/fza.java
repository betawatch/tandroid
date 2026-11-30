// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gza b;

    public /* synthetic */ fza(gza gzaVar, byte b) {
        this.a = b;
        this.b = gzaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        gza gzaVar = this.b;
        switch (b) {
            case 0:
                gzaVar.r = false;
                gzaVar.invalidate();
                gzaVar.a();
                gzaVar.c();
                break;
            case 1:
                gzaVar.invalidate();
                break;
            default:
                gzaVar.setMessageCell(null);
                ArrayList arrayList = gzaVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((p59) obj).x(true);
                }
                arrayList.clear();
                break;
        }
    }
}
