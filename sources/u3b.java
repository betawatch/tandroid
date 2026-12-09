// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3b b;

    public /* synthetic */ u3b(v3b v3bVar, byte b) {
        this.a = b;
        this.b = v3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        v3b v3bVar = this.b;
        switch (b) {
            case 0:
                v3bVar.r = false;
                v3bVar.invalidate();
                v3bVar.a();
                v3bVar.c();
                break;
            case 1:
                v3bVar.invalidate();
                break;
            default:
                v3bVar.setMessageCell(null);
                ArrayList arrayList = v3bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ia9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
