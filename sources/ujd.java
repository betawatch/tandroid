// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ujd extends gcd {
    public static final zi6 d = new zi6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public ujd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // gcd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            px7 px7Var = new px7(this);
            parcel2.writeNoException();
            ntd.d(parcel2, px7Var);
            return true;
        }
        Set set = this.b;
        zi6 zi6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(zi6Var.a, zi6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((und) it.next()).a.m();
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
        Log.i(zi6Var.a, zi6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            xnd xndVar = ((und) it2.next()).a;
            xnd.f.b("Stopping RouteDiscovery.", new Object[0]);
            xndVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                cxa cxaVar = xndVar.e;
                z07 z07Var = (z07) cxaVar.c;
                if (z07Var == null) {
                    z07Var = z07.d((Context) cxaVar.b);
                    cxaVar.c = z07Var;
                }
                z07Var.h(xndVar);
            } else {
                new ag9(Looper.getMainLooper(), (byte) 3).post(new bnd(xndVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
