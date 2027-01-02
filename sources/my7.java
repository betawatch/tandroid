// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class my7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy7 b;

    public /* synthetic */ my7(oy7 oy7Var, byte b) {
        this.a = b;
        this.b = oy7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oy7 oy7Var = this.b;
        switch (b) {
            case 0:
                oy7Var.invalidate();
                oy7Var.b();
                break;
            default:
                ArrayList arrayList = oy7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((n39) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
