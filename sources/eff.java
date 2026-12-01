// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class eff extends c4 implements dj9 {
    public static final Parcelable.Creator<eff> CREATOR = new kaf(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // dj9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 1, this.a, i);
        x3f.p(parcel, 2, this.b);
        x3f.m(parcel, 3, this.c);
        x3f.s(parcel, r);
    }
}
