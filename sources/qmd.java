// default package

import android.util.Log;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qmd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ end b;

    public /* synthetic */ qmd(end endVar, byte b) {
        this.a = b;
        this.b = endVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        end endVar = this.b;
        switch (b) {
            case 0:
                rg6 rg6Var = end.i;
                Log.i(rg6Var.a, rg6Var.d("transfer with type = %d has timed out", Integer.valueOf(endVar.e)));
                endVar.b(101);
                break;
            default:
                ucd ucdVar = new ucd((Object) endVar, (byte) 3);
                uda udaVar = endVar.f;
                r0f.h(udaVar);
                udaVar.a(ucdVar);
                break;
        }
    }
}
