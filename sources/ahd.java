// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ahd extends m9d {
    public static final ph6 d = new ph6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public ahd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // m9d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            iv7 iv7Var = new iv7(this);
            parcel2.writeNoException();
            sqd.d(parcel2, iv7Var);
            return true;
        }
        Set set = this.b;
        ph6 ph6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(ph6Var.a, ph6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((zkd) it.next()).a.m();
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
        Log.i(ph6Var.a, ph6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            cld cldVar = ((zkd) it2.next()).a;
            cld.f.b("Stopping RouteDiscovery.", new Object[0]);
            cldVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                whb whbVar = cldVar.e;
                pz6 pz6Var = (pz6) whbVar.c;
                if (pz6Var == null) {
                    pz6Var = pz6.d((Context) whbVar.b);
                    whbVar.c = pz6Var;
                }
                pz6Var.h(cldVar);
            } else {
                new ud9(Looper.getMainLooper(), (byte) 3).post(new gkd(cldVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
