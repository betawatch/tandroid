// default package

import android.util.Log;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class etd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ std b;

    public /* synthetic */ etd(std stdVar, byte b) {
        this.a = b;
        this.b = stdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        std stdVar = this.b;
        switch (b) {
            case 0:
                cl6 cl6Var = std.i;
                Log.i(cl6Var.a, cl6Var.d("transfer with type = %d has timed out", Integer.valueOf(stdVar.e)));
                stdVar.b(101);
                break;
            default:
                a09 a09Var = new a09(stdVar, (byte) 29);
                hja hjaVar = stdVar.f;
                l7f.h(hjaVar);
                hjaVar.a(a09Var);
                break;
        }
    }
}
