// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class edd extends c4 implements dj9 {
    public static final Parcelable.Creator<edd> CREATOR = new lbd((byte) 10);
    public final ArrayList a;
    public final String b;

    public edd(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // dj9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.n(parcel, 1, this.a);
        y3f.l(parcel, 2, this.b);
        y3f.s(parcel, r);
    }
}
