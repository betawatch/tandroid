// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hq9 extends c4 {
    public static final Parcelable.Creator<hq9> CREATOR = new aa7((byte) 17);
    public final Bundle a;
    public pu b;

    public hq9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.b(parcel, 2, this.a);
        s4h.s(parcel, r);
    }
}
