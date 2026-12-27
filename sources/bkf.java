// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bkf extends s87 {
    public static final jr6 b = new jr6("MediaRouterCallback", null);
    public final xif a;

    public bkf(xif xifVar) {
        t2h.h(xifVar);
        this.a = xifVar;
    }

    @Override // s87
    public final void d(x87 x87Var) {
        try {
            xif xifVar = this.a;
            String str = x87Var.c;
            Bundle bundle = x87Var.s;
            Parcel R = xifVar.R();
            R.writeString(str);
            sqf.c(R, bundle);
            xifVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", xif.class.getSimpleName());
        }
    }

    @Override // s87
    public final void e(x87 x87Var) {
        try {
            xif xifVar = this.a;
            String str = x87Var.c;
            Bundle bundle = x87Var.s;
            Parcel R = xifVar.R();
            R.writeString(str);
            sqf.c(R, bundle);
            xifVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", xif.class.getSimpleName());
        }
    }

    @Override // s87
    public final void f(x87 x87Var) {
        try {
            xif xifVar = this.a;
            String str = x87Var.c;
            Bundle bundle = x87Var.s;
            Parcel R = xifVar.R();
            R.writeString(str);
            sqf.c(R, bundle);
            xifVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", xif.class.getSimpleName());
        }
    }

    @Override // s87
    public final void h(z87 z87Var, x87 x87Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        xif xifVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = x87Var.c;
        jr6 jr6Var = b;
        Log.i(jr6Var.a, jr6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (x87Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(x87Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    z87.b();
                    ArrayList arrayList = z87.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        x87 x87Var2 = (x87) obj;
                        str = x87Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(x87Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                jr6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                jr6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", xif.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = xifVar.T(xifVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = x87Var.s;
        if (readInt < 220400000) {
            Parcel R = xifVar.R();
            R.writeString(str);
            sqf.c(R, bundle);
            xifVar.V(R, 4);
            return;
        }
        Parcel R2 = xifVar.R();
        R2.writeString(str);
        R2.writeString(str2);
        sqf.c(R2, bundle);
        xifVar.V(R2, 8);
    }

    @Override // s87
    public final void j(z87 z87Var, x87 x87Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = x87Var.c;
        jr6 jr6Var = b;
        Log.i(jr6Var.a, jr6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (x87Var.l != 1) {
            jr6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            xif xifVar = this.a;
            Bundle bundle = x87Var.s;
            Parcel R = xifVar.R();
            R.writeString(str);
            sqf.c(R, bundle);
            R.writeInt(i);
            xifVar.V(R, 6);
        } catch (RemoteException e) {
            jr6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", xif.class.getSimpleName());
        }
    }
}
