// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fdf extends c4 implements ru9 {
    public static final Parcelable.Creator<fdf> CREATOR = new mbf((byte) 10);
    public final ArrayList a;
    public final String b;

    public fdf(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // ru9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.n(parcel, 1, this.a);
        s4h.l(parcel, 2, this.b);
        s4h.s(parcel, r);
    }
}
