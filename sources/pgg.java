// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pgg extends e4 implements qi9 {
    public static final Parcelable.Creator<pgg> CREATOR = new veg((byte) 10);
    public final ArrayList a;
    public final String b;

    public pgg(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // qi9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.n(parcel, 1, this.a);
        o8i.l(parcel, 2, this.b);
        o8i.s(parcel, r);
    }
}
