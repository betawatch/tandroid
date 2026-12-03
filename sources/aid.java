// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class aid extends mad {
    public static final ji6 d = new ji6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public aid() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // mad
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            zv7 zv7Var = new zv7(this);
            parcel2.writeNoException();
            trd.d(parcel2, zv7Var);
            return true;
        }
        Set set = this.b;
        ji6 ji6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(ji6Var.a, ji6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((amd) it.next()).a.m();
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
        Log.i(ji6Var.a, ji6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            dmd dmdVar = ((amd) it2.next()).a;
            dmd.f.b("Stopping RouteDiscovery.", new Object[0]);
            dmdVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                jpb jpbVar = dmdVar.e;
                i07 i07Var = (i07) jpbVar.c;
                if (i07Var == null) {
                    i07Var = i07.d((Context) jpbVar.b);
                    jpbVar.c = i07Var;
                }
                i07Var.h(dmdVar);
            } else {
                new le9(Looper.getMainLooper(), (byte) 3).post(new hld(dmdVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
