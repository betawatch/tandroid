// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ra8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta8 b;

    public /* synthetic */ ra8(ta8 ta8Var, byte b) {
        this.a = b;
        this.b = ta8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ta8 ta8Var = this.b;
        switch (b) {
            case 0:
                ta8Var.invalidate();
                ta8Var.b();
                break;
            default:
                ArrayList arrayList = ta8Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((vi9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
