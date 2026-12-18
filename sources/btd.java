// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class btd extends c4 implements eu9 {
    public static final Parcelable.Creator<btd> CREATOR = new ird((byte) 10);
    public final ArrayList a;
    public final String b;

    public btd(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // eu9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.n(parcel, 1, this.a);
        hkf.l(parcel, 2, this.b);
        hkf.s(parcel, r);
    }
}
