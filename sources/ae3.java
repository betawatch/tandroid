// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ae3 implements m76 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public ae3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        ck2 ck2Var = ck2.c;
        Class<?> cls = obj.getClass();
        ak2 ak2Var = (ak2) ck2Var.a.get(cls);
        this.c = ak2Var == null ? ck2Var.a(cls, null) : ak2Var;
    }

    @Override // m76
    public final void b(p76 p76Var, f76 f76Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                mz3 mz3Var = (mz3) obj;
                int i = zd3.a[f76Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? it2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new fw((byte) 7), 500L);
                    mz3Var.a.b(mz3Var);
                } else if (i == 7) {
                    zf6.i("ON_ANY must not been send by anybody");
                    break;
                }
                m76 m76Var = (m76) obj2;
                if (m76Var != null) {
                    m76Var.b(p76Var, f76Var);
                    break;
                }
                break;
            case 1:
                if (f76Var == f76.ON_START) {
                    ((h76) obj).b(this);
                    ((bp) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((ak2) obj2).a;
                ak2.a((List) hashMap.get(f76Var), p76Var, f76Var, obj);
                ak2.a((List) hashMap.get(f76.ON_ANY), p76Var, f76Var, obj);
                break;
        }
    }

    public /* synthetic */ ae3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
