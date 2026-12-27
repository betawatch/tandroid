// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t53 extends c4 {
    public static final Parcelable.Creator<t53> CREATOR = new z51((byte) 12);
    public final String a;
    public final Bundle b;

    public t53(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 1, this.a);
        s4h.b(parcel, 2, this.b);
        s4h.s(parcel, r);
    }
}
