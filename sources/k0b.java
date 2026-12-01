// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l0b b;

    public /* synthetic */ k0b(l0b l0bVar, byte b) {
        this.a = b;
        this.b = l0bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        l0b l0bVar = this.b;
        switch (b) {
            case 0:
                l0bVar.r = false;
                l0bVar.invalidate();
                l0bVar.a();
                l0bVar.c();
                break;
            case 1:
                l0bVar.invalidate();
                break;
            default:
                l0bVar.setMessageCell(null);
                ArrayList arrayList = l0bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((t69) obj).x(true);
                }
                arrayList.clear();
                break;
        }
    }
}
