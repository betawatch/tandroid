// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k0b b;

    public /* synthetic */ j0b(k0b k0bVar, byte b) {
        this.a = b;
        this.b = k0bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        k0b k0bVar = this.b;
        switch (b) {
            case 0:
                k0bVar.r = false;
                k0bVar.invalidate();
                k0bVar.a();
                k0bVar.c();
                break;
            case 1:
                k0bVar.invalidate();
                break;
            default:
                k0bVar.setMessageCell(null);
                ArrayList arrayList = k0bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((r69) obj).x(true);
                }
                arrayList.clear();
                break;
        }
    }
}
