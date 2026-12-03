// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class be3 implements d76 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public be3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        dk2 dk2Var = dk2.c;
        Class<?> cls = obj.getClass();
        bk2 bk2Var = (bk2) dk2Var.a.get(cls);
        this.c = bk2Var == null ? dk2Var.a(cls, null) : bk2Var;
    }

    @Override // d76
    public final void b(g76 g76Var, w66 w66Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                lz3 lz3Var = (lz3) obj;
                int i = ae3.a[w66Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? it2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new fw((byte) 7), 500L);
                    lz3Var.a.b(lz3Var);
                } else if (i == 7) {
                    pf6.i("ON_ANY must not been send by anybody");
                    break;
                }
                d76 d76Var = (d76) obj2;
                if (d76Var != null) {
                    d76Var.b(g76Var, w66Var);
                    break;
                }
                break;
            case 1:
                if (w66Var == w66.ON_START) {
                    ((y66) obj).b(this);
                    ((bp) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((bk2) obj2).a;
                bk2.a((List) hashMap.get(w66Var), g76Var, w66Var, obj);
                bk2.a((List) hashMap.get(w66.ON_ANY), g76Var, w66Var, obj);
                break;
        }
    }

    public /* synthetic */ be3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
