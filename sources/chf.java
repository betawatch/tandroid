// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class chf extends o9f {
    public static final jr6 d = new jr6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public chf() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // o9f
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            h68 h68Var = new h68(this);
            parcel2.writeNoException();
            sqf.d(parcel2, h68Var);
            return true;
        }
        Set set = this.b;
        jr6 jr6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(jr6Var.a, jr6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((alf) it.next()).a.m();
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
        Log.i(jr6Var.a, jr6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            dlf dlfVar = ((alf) it2.next()).a;
            dlf.f.b("Stopping RouteDiscovery.", new Object[0]);
            dlfVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                y4b y4bVar = dlfVar.e;
                z87 z87Var = (z87) y4bVar.c;
                if (z87Var == null) {
                    z87Var = z87.d((Context) y4bVar.b);
                    y4bVar.c = z87Var;
                }
                z87Var.h(dlfVar);
            } else {
                new mp9(Looper.getMainLooper(), (byte) 3).post(new hkf(dlfVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
