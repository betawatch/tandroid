// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rif extends dbf {
    public static final lr6 d = new lr6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public rif() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // dbf
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            v68 v68Var = new v68(this);
            parcel2.writeNoException();
            hsf.d(parcel2, v68Var);
            return true;
        }
        Set set = this.b;
        lr6 lr6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(lr6Var.a, lr6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((pmf) it.next()).a.m();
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
        Log.i(lr6Var.a, lr6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            smf smfVar = ((pmf) it2.next()).a;
            smf.f.b("Stopping RouteDiscovery.", new Object[0]);
            smfVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                x5b x5bVar = smfVar.e;
                n97 n97Var = (n97) x5bVar.c;
                if (n97Var == null) {
                    n97Var = n97.d((Context) x5bVar.b);
                    x5bVar.c = n97Var;
                }
                n97Var.h(smfVar);
            } else {
                new lq9(Looper.getMainLooper(), (byte) 3).post(new wlf(smfVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
