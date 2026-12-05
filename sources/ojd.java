// default package

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ojd extends acd {
    public static final ui6 d = new ui6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public ojd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override // acd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            ix7 ix7Var = new ix7(this);
            parcel2.writeNoException();
            itd.d(parcel2, ix7Var);
            return true;
        }
        Set set = this.b;
        ui6 ui6Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(ui6Var.a, ui6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((pnd) it.next()).a.m();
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
        Log.i(ui6Var.a, ui6Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            snd sndVar = ((pnd) it2.next()).a;
            snd.f.b("Stopping RouteDiscovery.", new Object[0]);
            sndVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                wqb wqbVar = sndVar.e;
                t07 t07Var = (t07) wqbVar.c;
                if (t07Var == null) {
                    t07Var = t07.d((Context) wqbVar.b);
                    wqbVar.c = t07Var;
                }
                t07Var.h(sndVar);
            } else {
                new qf9(Looper.getMainLooper(), (byte) 3).post(new wmd(sndVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
