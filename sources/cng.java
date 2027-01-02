// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cng extends lx6 {
    public static final dg6 b = new dg6("MediaRouterCallback", null);
    public final xlg a;

    public cng(xlg xlgVar) {
        c7i.h(xlgVar);
        this.a = xlgVar;
    }

    @Override // lx6
    public final void d(qx6 qx6Var) {
        try {
            xlg xlgVar = this.a;
            String str = qx6Var.c;
            Bundle bundle = qx6Var.s;
            Parcel R = xlgVar.R();
            R.writeString(str);
            rtg.c(R, bundle);
            xlgVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", xlg.class.getSimpleName());
        }
    }

    @Override // lx6
    public final void e(qx6 qx6Var) {
        try {
            xlg xlgVar = this.a;
            String str = qx6Var.c;
            Bundle bundle = qx6Var.s;
            Parcel R = xlgVar.R();
            R.writeString(str);
            rtg.c(R, bundle);
            xlgVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", xlg.class.getSimpleName());
        }
    }

    @Override // lx6
    public final void f(qx6 qx6Var) {
        try {
            xlg xlgVar = this.a;
            String str = qx6Var.c;
            Bundle bundle = qx6Var.s;
            Parcel R = xlgVar.R();
            R.writeString(str);
            rtg.c(R, bundle);
            xlgVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", xlg.class.getSimpleName());
        }
    }

    @Override // lx6
    public final void h(sx6 sx6Var, qx6 qx6Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        xlg xlgVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = qx6Var.c;
        dg6 dg6Var = b;
        Log.i(dg6Var.a, dg6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (qx6Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(qx6Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    sx6.b();
                    ArrayList arrayList = sx6.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        qx6 qx6Var2 = (qx6) obj;
                        str = qx6Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(qx6Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                dg6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                dg6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", xlg.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = xlgVar.T(xlgVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = qx6Var.s;
        if (readInt < 220400000) {
            Parcel R = xlgVar.R();
            R.writeString(str);
            rtg.c(R, bundle);
            xlgVar.V(R, 4);
            return;
        }
        Parcel R2 = xlgVar.R();
        R2.writeString(str);
        R2.writeString(str2);
        rtg.c(R2, bundle);
        xlgVar.V(R2, 8);
    }

    @Override // lx6
    public final void j(sx6 sx6Var, qx6 qx6Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = qx6Var.c;
        dg6 dg6Var = b;
        Log.i(dg6Var.a, dg6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (qx6Var.l != 1) {
            dg6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            xlg xlgVar = this.a;
            Bundle bundle = qx6Var.s;
            Parcel R = xlgVar.R();
            R.writeString(str);
            rtg.c(R, bundle);
            R.writeInt(i);
            xlgVar.V(R, 6);
        } catch (RemoteException e) {
            dg6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", xlg.class.getSimpleName());
        }
    }
}
