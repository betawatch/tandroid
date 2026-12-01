// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ddd extends c4 implements dj9 {
    public static final Parcelable.Creator<ddd> CREATOR = new kbd((byte) 10);
    public final ArrayList a;
    public final String b;

    public ddd(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // dj9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.n(parcel, 1, this.a);
        x3f.l(parcel, 2, this.b);
        x3f.s(parcel, r);
    }
}
