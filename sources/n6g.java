// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n6g extends c4 {
    public static final Parcelable.Creator<n6g> CREATOR = new y47((byte) 25);
    public final String a;

    public n6g(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.s(parcel, r);
    }
}
