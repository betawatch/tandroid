// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mzg extends tcg implements zni {
    public static final /* synthetic */ int c = 0;
    public final xy b;

    public mzg(xy xyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = xyVar;
    }

    public final void T() {
        this.b.j().a(new abb((Object) this, (byte) 16));
    }

    public final void U(i96 i96Var) {
        xy xyVar = this.b;
        synchronized (xyVar) {
            i96 i96Var2 = (i96) xyVar.c;
            if (i96Var2 != i96Var) {
                i96Var2.b = null;
                xyVar.c = i96Var;
            }
        }
    }

    @Override // tcg
    public final boolean e(Parcel parcel, int i) {
        xy xyVar = this.b;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) ztg.a(parcel, LocationResult.CREATOR);
            ztg.b(parcel);
            xyVar.j().a(new cla(locationResult, (byte) 19));
            return true;
        }
        byte b = 3;
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        ztg.b(parcel);
        xyVar.j().a(new qhf(b));
        return true;
    }
}
