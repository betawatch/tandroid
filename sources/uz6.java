// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class uz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo3 b;
    public final /* synthetic */ bz6 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ wz6 e;

    public /* synthetic */ uz6(wz6 wz6Var, zo3 zo3Var, bz6 bz6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = wz6Var;
        this.b = zo3Var;
        this.c = bz6Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        bz6 bz6Var = this.c;
        wz6 wz6Var = this.e;
        zo3 zo3Var = this.b;
        switch (b) {
            case 0:
                zo3Var.V(wz6Var, bz6Var, arrayList);
                break;
            default:
                zo3Var.V(wz6Var, bz6Var, arrayList);
                break;
        }
    }
}
