// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class v33 extends c4 {
    public static final Parcelable.Creator<v33> CREATOR = new p41((byte) 12);
    public final String a;
    public final Bundle b;

    public v33(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 1, this.a);
        m9f.b(parcel, 2, this.b);
        m9f.s(parcel, r);
    }
}
