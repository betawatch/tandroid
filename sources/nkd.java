// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nkd extends zcd {
    public static final ek6 d = new ek6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public nkd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // zcd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            uy7 uy7Var = new uy7(this);
            parcel2.writeNoException();
            fud.d(parcel2, uy7Var);
            return true;
        }
        Set set = this.b;
        ek6 ek6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(ek6Var.a, ek6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((nod) it.next()).a.m();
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
        Log.i(ek6Var.a, ek6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            qod qodVar = ((nod) it2.next()).a;
            qod.f.b("Stopping RouteDiscovery.", new Object[0]);
            qodVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                yxa yxaVar = qodVar.e;
                d27 d27Var = (d27) yxaVar.c;
                if (d27Var == null) {
                    d27Var = d27.d((Context) yxaVar.b);
                    yxaVar.c = d27Var;
                }
                d27Var.h(qodVar);
            } else {
                new eh9(Looper.getMainLooper(), (byte) 3).post(new und(qodVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
