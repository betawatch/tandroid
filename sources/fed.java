// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fed extends r6d {
    public static final mf6 d = new mf6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public fed() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // r6d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            ws7 ws7Var = new ws7(this);
            parcel2.writeNoException();
            xnd.d(parcel2, ws7Var);
            return true;
        }
        Set set = this.b;
        mf6 mf6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(mf6Var.a, mf6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((eid) it.next()).a.m();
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
        Log.i(mf6Var.a, mf6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            hid hidVar = ((eid) it2.next()).a;
            hid.f.b("Stopping RouteDiscovery.", new Object[0]);
            hidVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                z9b z9bVar = hidVar.e;
                px6 px6Var = (px6) z9bVar.c;
                if (px6Var == null) {
                    px6Var = px6.d((Context) z9bVar.b);
                    z9bVar.c = px6Var;
                }
                px6Var.h(hidVar);
            } else {
                new jb9(Looper.getMainLooper(), (byte) 3).post(new lhd(hidVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
