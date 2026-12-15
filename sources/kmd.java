// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kmd extends ved {
    public static final cl6 d = new cl6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public kmd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // ved
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            iz7 iz7Var = new iz7(this);
            parcel2.writeNoException();
            cwd.d(parcel2, iz7Var);
            return true;
        }
        Set set = this.b;
        cl6 cl6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(cl6Var.a, cl6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((kqd) it.next()).a.m();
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
        Log.i(cl6Var.a, cl6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            nqd nqdVar = ((kqd) it2.next()).a;
            nqd.f.b("Stopping RouteDiscovery.", new Object[0]);
            nqdVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                fza fzaVar = nqdVar.e;
                p27 p27Var = (p27) fzaVar.c;
                if (p27Var == null) {
                    p27Var = p27.d((Context) fzaVar.b);
                    fzaVar.c = p27Var;
                }
                p27Var.h(nqdVar);
            } else {
                new bi9(Looper.getMainLooper(), (byte) 3).post(new rpd(nqdVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
