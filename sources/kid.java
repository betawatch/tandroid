// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kid extends c4 implements dn9 {
    public static final Parcelable.Creator<kid> CREATOR = new rgd((byte) 10);
    public final ArrayList a;
    public final String b;

    public kid(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // dn9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.n(parcel, 1, this.a);
        m9f.l(parcel, 2, this.b);
        m9f.s(parcel, r);
    }
}
