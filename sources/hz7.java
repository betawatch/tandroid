// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz7 b;

    public /* synthetic */ hz7(jz7 jz7Var, byte b) {
        this.a = b;
        this.b = jz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jz7 jz7Var = this.b;
        switch (b) {
            case 0:
                jz7Var.invalidate();
                jz7Var.b();
                break;
            default:
                ArrayList arrayList = jz7Var.e;
                int size = arrayList.size();
                int i = 0;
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
