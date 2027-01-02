// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk3 b;

    public /* synthetic */ tk3(uk3 uk3Var, byte b) {
        this.a = b;
        this.b = uk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uk3 uk3Var = this.b;
        switch (b) {
            case 0:
                uk3Var.c = false;
                uk3Var.b.run();
                ArrayList arrayList = uk3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - uk3Var.f > 3600000) {
                    arrayList.clear();
                    uk3Var.e = false;
                    uk3Var.g = null;
                    uk3Var.a();
                    break;
                }
                break;
            default:
                uk3Var.i = false;
                break;
        }
    }
}
