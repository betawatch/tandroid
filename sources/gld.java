// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class gld implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cmd b;

    public /* synthetic */ gld(cmd cmdVar, byte b) {
        this.a = b;
        this.b = cmdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cmd cmdVar = this.b;
        switch (b) {
            case 0:
                jpb jpbVar = cmdVar.e;
                i07 i07Var = (i07) jpbVar.c;
                if (i07Var == null) {
                    i07Var = i07.d((Context) jpbVar.b);
                    jpbVar.c = i07Var;
                }
                i07Var.h(cmdVar);
                break;
            default:
                cmdVar.n();
                break;
        }
    }
}
