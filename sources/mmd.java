// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mmd extends xed {
    public static final el6 d = new el6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public mmd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // xed
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            kz7 kz7Var = new kz7(this);
            parcel2.writeNoException();
            ewd.d(parcel2, kz7Var);
            return true;
        }
        Set set = this.b;
        el6 el6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(el6Var.a, el6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((mqd) it.next()).a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            if (i != 4) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(12451000);
            return true;
        }
        Log.i(el6Var.a, el6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            pqd pqdVar = ((mqd) it2.next()).a;
            pqd.f.b("Stopping RouteDiscovery.", new Object[0]);
            pqdVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                hza hzaVar = pqdVar.e;
                r27 r27Var = (r27) hzaVar.c;
                if (r27Var == null) {
                    r27Var = r27.d((Context) hzaVar.b);
                    hzaVar.c = r27Var;
                }
                r27Var.h(pqdVar);
            } else {
                new di9(Looper.getMainLooper(), (byte) 3).post(new tpd(pqdVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
