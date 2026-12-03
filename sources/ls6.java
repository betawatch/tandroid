// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class ls6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms6 b;

    public /* synthetic */ ls6(ms6 ms6Var, byte b) {
        this.a = b;
        this.b = ms6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ms6 ms6Var = this.b;
        switch (b) {
            case 0:
                ms6Var.d();
                pl.e3(new ls6(ms6Var, (byte) 1));
                break;
            default:
                ms6Var.X = false;
                ms6Var.Y = false;
                ms6Var.Z = null;
                ArrayList arrayList = ms6Var.a0;
                ms6Var.a0 = null;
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
