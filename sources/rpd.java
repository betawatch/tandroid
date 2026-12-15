// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rpd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nqd b;

    public /* synthetic */ rpd(nqd nqdVar, byte b) {
        this.a = b;
        this.b = nqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nqd nqdVar = this.b;
        switch (b) {
            case 0:
                fza fzaVar = nqdVar.e;
                p27 p27Var = (p27) fzaVar.c;
                if (p27Var == null) {
                    p27Var = p27.d((Context) fzaVar.b);
                    fzaVar.c = p27Var;
                }
                p27Var.h(nqdVar);
                break;
            default:
                nqdVar.n();
                break;
        }
    }
}
