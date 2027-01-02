// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class up6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vp6 b;

    public /* synthetic */ up6(vp6 vp6Var, byte b) {
        this.a = b;
        this.b = vp6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vp6 vp6Var = this.b;
        switch (b) {
            case 0:
                vp6Var.d();
                pm.h3(new up6(vp6Var, (byte) 1));
                break;
            default:
                vp6Var.X = false;
                vp6Var.Y = false;
                vp6Var.Z = null;
                ArrayList arrayList = vp6Var.a0;
                vp6Var.a0 = null;
                if (arrayList != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((Runnable) arrayList.get(i)).run();
                    }
                    break;
                }
                break;
        }
    }
}
