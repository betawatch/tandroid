// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kzd extends xrd {
    public static final sr6 d = new sr6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public kzd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // xrd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            a78 a78Var = new a78(this);
            parcel2.writeNoException();
            a9e.d(parcel2, a78Var);
            return true;
        }
        Set set = this.b;
        sr6 sr6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(sr6Var.a, sr6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((i3e) it.next()).a.m();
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
        Log.i(sr6Var.a, sr6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            l3e l3eVar = ((i3e) it2.next()).a;
            l3e.f.b("Stopping RouteDiscovery.", new Object[0]);
            l3eVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                e6b e6bVar = l3eVar.e;
                v97 v97Var = (v97) e6bVar.c;
                if (v97Var == null) {
                    v97Var = v97.d((Context) e6bVar.b);
                    e6bVar.c = v97Var;
                }
                v97Var.h(l3eVar);
            } else {
                new rq9(Looper.getMainLooper(), (byte) 3).post(new p2e(l3eVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
