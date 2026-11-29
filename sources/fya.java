// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gya b;

    public /* synthetic */ fya(gya gyaVar, byte b) {
        this.a = b;
        this.b = gyaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        gya gyaVar = this.b;
        switch (b) {
            case 0:
                gyaVar.r = false;
                gyaVar.invalidate();
                gyaVar.a();
                gyaVar.c();
                break;
            case 1:
                gyaVar.invalidate();
                break;
            default:
                gyaVar.setMessageCell(null);
                ArrayList arrayList = gyaVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((q49) obj).x(true);
                }
                arrayList.clear();
                break;
        }
    }
}
