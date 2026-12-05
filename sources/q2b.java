// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r2b b;

    public /* synthetic */ q2b(r2b r2bVar, byte b) {
        this.a = b;
        this.b = r2bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        r2b r2bVar = this.b;
        switch (b) {
            case 0:
                r2bVar.r = false;
                r2bVar.invalidate();
                r2bVar.a();
                r2bVar.c();
                break;
            case 1:
                r2bVar.invalidate();
                break;
            default:
                r2bVar.setMessageCell(null);
                ArrayList arrayList = r2bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((u89) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
