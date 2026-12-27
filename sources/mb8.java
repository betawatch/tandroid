// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob8 b;

    public /* synthetic */ mb8(ob8 ob8Var, byte b) {
        this.a = b;
        this.b = ob8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                ob8Var.invalidate();
                ob8Var.b();
                break;
            default:
                ArrayList arrayList = ob8Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((qj9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
