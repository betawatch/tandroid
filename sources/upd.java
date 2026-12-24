// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class upd extends hid {
    public static final ql6 d = new ql6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public upd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // hid
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            o08 o08Var = new o08(this);
            parcel2.writeNoException();
            ozd.d(parcel2, o08Var);
            return true;
        }
        Set set = this.b;
        ql6 ql6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(ql6Var.a, ql6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((utd) it.next()).a.m();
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
        Log.i(ql6Var.a, ql6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            xtd xtdVar = ((utd) it2.next()).a;
            xtd.f.b("Stopping RouteDiscovery.", new Object[0]);
            xtdVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                awb awbVar = xtdVar.e;
                u37 u37Var = (u37) awbVar.c;
                if (u37Var == null) {
                    u37Var = u37.d((Context) awbVar.b);
                    awbVar.c = u37Var;
                }
                u37Var.h(xtdVar);
            } else {
                new yj9(Looper.getMainLooper(), (byte) 3).post(new btd(xtdVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
