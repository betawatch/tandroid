// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bkg extends tcg {
    public static final dg6 d = new dg6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public bkg() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // tcg
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            xt7 xt7Var = new xt7(this);
            parcel2.writeNoException();
            rtg.d(parcel2, xt7Var);
            return true;
        }
        Set set = this.b;
        dg6 dg6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(dg6Var.a, dg6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((bog) it.next()).a.m();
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
        Log.i(dg6Var.a, dg6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            eog eogVar = ((bog) it2.next()).a;
            eog.f.b("Stopping RouteDiscovery.", new Object[0]);
            eogVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                slg slgVar = eogVar.e;
                sx6 sx6Var = (sx6) slgVar.b;
                if (sx6Var == null) {
                    sx6Var = sx6.d((Context) slgVar.a);
                    slgVar.b = sx6Var;
                }
                sx6Var.h(eogVar);
            } else {
                new v99(Looper.getMainLooper(), (byte) 3).post(new ing(eogVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
