// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class iad extends c4 implements sg9 {
    public static final Parcelable.Creator<iad> CREATOR = new p8d((byte) 10);
    public final ArrayList a;
    public final String b;

    public iad(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // sg9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.n(parcel, 1, this.a);
        a1f.l(parcel, 2, this.b);
        a1f.s(parcel, r);
    }
}
