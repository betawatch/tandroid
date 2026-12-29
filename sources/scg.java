// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class scg extends h5g {
    public static final zl6 d = new zl6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public scg() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // h5g
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            u08 u08Var = new u08(this);
            parcel2.writeNoException();
            jmg.d(parcel2, u08Var);
            return true;
        }
        Set set = this.b;
        zl6 zl6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(zl6Var.a, zl6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((rgg) it.next()).a.m();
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
        Log.i(zl6Var.a, zl6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            ugg uggVar = ((rgg) it2.next()).a;
            ugg.f.b("Stopping RouteDiscovery.", new Object[0]);
            uggVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                ul9 ul9Var = uggVar.e;
                x37 x37Var = (x37) ul9Var.c;
                if (x37Var == null) {
                    x37Var = x37.d((Context) ul9Var.b);
                    ul9Var.c = x37Var;
                }
                x37Var.h(uggVar);
            } else {
                new yi9(Looper.getMainLooper(), (byte) 3).post(new yfg(uggVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
