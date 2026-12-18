// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jod implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kod b;

    public /* synthetic */ jod(kod kodVar, byte b) {
        this.a = b;
        this.b = kodVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cod a;
        byte b = this.a;
        kod kodVar = this.b;
        switch (b) {
            case 0:
                if (kodVar.w != 0) {
                    kodVar.i(false);
                    break;
                }
                break;
            default:
                int i = kodVar.K;
                if (i != 0) {
                    int i2 = i - 1;
                    kodVar.K = i2;
                    if (i2 == 0) {
                        if (kodVar.L) {
                            a = kodVar.r;
                        } else {
                            View view = kodVar.I;
                            RectF rectF = and.e;
                            WeakHashMap weakHashMap = c2d.a;
                            a = and.a(v1d.a(view), view, view.getRootView());
                        }
                        kodVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
