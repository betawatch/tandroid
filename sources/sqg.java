// default package

import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class sqg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ grg b;

    public /* synthetic */ sqg(grg grgVar, byte b) {
        this.a = b;
        this.b = grgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        grg grgVar = this.b;
        switch (b) {
            case 0:
                dg6 dg6Var = grg.i;
                Log.i(dg6Var.a, dg6Var.d("transfer with type = %d has timed out", Integer.valueOf(grgVar.e)));
                grgVar.b(101);
                break;
            default:
                pcb pcbVar = new pcb(grgVar, (byte) 13);
                g9a g9aVar = grgVar.f;
                c7i.h(g9aVar);
                g9aVar.a(pcbVar);
                break;
        }
    }
}
