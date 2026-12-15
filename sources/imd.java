// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class imd extends ted {
    public static final bl6 d = new bl6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public imd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // ted
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            hz7 hz7Var = new hz7(this);
            parcel2.writeNoException();
            awd.d(parcel2, hz7Var);
            return true;
        }
        Set set = this.b;
        bl6 bl6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(bl6Var.a, bl6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((iqd) it.next()).a.m();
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
        Log.i(bl6Var.a, bl6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            lqd lqdVar = ((iqd) it2.next()).a;
            lqd.f.b("Stopping RouteDiscovery.", new Object[0]);
            lqdVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                eza ezaVar = lqdVar.e;
                o27 o27Var = (o27) ezaVar.c;
                if (o27Var == null) {
                    o27Var = o27.d((Context) ezaVar.b);
                    ezaVar.c = o27Var;
                }
                o27Var.h(lqdVar);
            } else {
                new ai9(Looper.getMainLooper(), (byte) 3).post(new ppd(lqdVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
