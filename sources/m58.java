// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class m58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o58 b;

    public /* synthetic */ m58(o58 o58Var, byte b) {
        this.a = b;
        this.b = o58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                o58Var.invalidate();
                o58Var.b();
                break;
            default:
                ArrayList arrayList = o58Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ic9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
