// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tzg extends xcg implements goi {
    public static final /* synthetic */ int c = 0;
    public final yy b;

    public tzg(yy yyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = yyVar;
    }

    public final void T() {
        this.b.k().a(new ina((Object) this, (byte) 20));
    }

    public final void U(lb6 lb6Var) {
        yy yyVar = this.b;
        synchronized (yyVar) {
            lb6 lb6Var2 = (lb6) yyVar.c;
            if (lb6Var2 != lb6Var) {
                lb6Var2.b = null;
                yyVar.c = lb6Var;
            }
        }
    }

    @Override // xcg
    public final boolean e(Parcel parcel, int i) {
        byte b = 2;
        yy yyVar = this.b;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) gug.a(parcel, LocationResult.CREATOR);
            gug.b(parcel);
            yyVar.k().a(new kig(locationResult, b));
            return true;
        }
        byte b2 = 3;
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        gug.b(parcel);
        yyVar.k().a(new rhf(b2));
        return true;
    }
}
