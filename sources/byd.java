// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class byd extends oqd {
    public static final pr6 d = new pr6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public byd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // oqd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            m68 m68Var = new m68(this);
            parcel2.writeNoException();
            r7e.d(parcel2, m68Var);
            return true;
        }
        Set set = this.b;
        pr6 pr6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(pr6Var.a, pr6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((z1e) it.next()).a.m();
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
        Log.i(pr6Var.a, pr6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            c2e c2eVar = ((z1e) it2.next()).a;
            c2e.f.b("Stopping RouteDiscovery.", new Object[0]);
            c2eVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                f5b f5bVar = c2eVar.e;
                g97 g97Var = (g97) f5bVar.c;
                if (g97Var == null) {
                    g97Var = g97.d((Context) f5bVar.b);
                    f5bVar.c = g97Var;
                }
                g97Var.h(c2eVar);
            } else {
                new rp9(Looper.getMainLooper(), (byte) 3).post(new g1e(c2eVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
