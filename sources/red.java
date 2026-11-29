// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class red extends d7d {
    public static final hg6 d = new hg6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public red() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // d7d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            gt7 gt7Var = new gt7(this);
            parcel2.writeNoException();
            jod.d(parcel2, gt7Var);
            return true;
        }
        Set set = this.b;
        hg6 hg6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(hg6Var.a, hg6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((qid) it.next()).a.m();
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
        Log.i(hg6Var.a, hg6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            tid tidVar = ((qid) it2.next()).a;
            tid.f.b("Stopping RouteDiscovery.", new Object[0]);
            tidVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                ufb ufbVar = tidVar.e;
                iy6 iy6Var = (iy6) ufbVar.c;
                if (iy6Var == null) {
                    iy6Var = iy6.d((Context) ufbVar.b);
                    ufbVar.c = iy6Var;
                }
                iy6Var.h(tidVar);
            } else {
                new tb9(Looper.getMainLooper(), (byte) 3).post(new xhd(tidVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
