// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g18 b;

    public /* synthetic */ e18(g18 g18Var, byte b) {
        this.a = b;
        this.b = g18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g18 g18Var = this.b;
        switch (b) {
            case 0:
                g18Var.invalidate();
                g18Var.b();
                break;
            default:
                ArrayList arrayList = g18Var.e;
                int size = arrayList.size();
                int i = 0;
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
