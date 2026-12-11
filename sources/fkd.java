// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fkd extends scd {
    public static final dk6 d = new dk6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public fkd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // scd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            hy7 hy7Var = new hy7(this);
            parcel2.writeNoException();
            ztd.d(parcel2, hy7Var);
            return true;
        }
        Set set = this.b;
        dk6 dk6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(dk6Var.a, dk6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((god) it.next()).a.m();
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
        Log.i(dk6Var.a, dk6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            jod jodVar = ((god) it2.next()).a;
            jod.f.b("Stopping RouteDiscovery.", new Object[0]);
            jodVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                sxa sxaVar = jodVar.e;
                r17 r17Var = (r17) sxaVar.c;
                if (r17Var == null) {
                    r17Var = r17.d((Context) sxaVar.b);
                    sxaVar.c = r17Var;
                }
                r17Var.h(jodVar);
            } else {
                new vg9(Looper.getMainLooper(), (byte) 3).post(new nnd(jodVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
