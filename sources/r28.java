// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t28 b;

    public /* synthetic */ r28(t28 t28Var, byte b) {
        this.a = b;
        this.b = t28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t28 t28Var = this.b;
        switch (b) {
            case 0:
                t28Var.invalidate();
                t28Var.b();
                break;
            default:
                ArrayList arrayList = t28Var.e;
                int size = arrayList.size();
                int i = 0;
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
