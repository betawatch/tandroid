// default package

import android.util.Log;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class hrd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vrd b;

    public /* synthetic */ hrd(vrd vrdVar, byte b) {
        this.a = b;
        this.b = vrdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vrd vrdVar = this.b;
        switch (b) {
            case 0:
                ek6 ek6Var = vrd.i;
                Log.i(ek6Var.a, ek6Var.d("transfer with type = %d has timed out", Integer.valueOf(vrdVar.e)));
                vrdVar.b(101);
                break;
            default:
                sm9 sm9Var = new sm9((Object) vrdVar, (byte) 26);
                bia biaVar = vrdVar.f;
                o5f.h(biaVar);
                biaVar.a(sm9Var);
                break;
        }
    }
}
