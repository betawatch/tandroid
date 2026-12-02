// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
