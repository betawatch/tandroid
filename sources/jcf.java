// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jcf extends c4 {
    public static final Parcelable.Creator<jcf> CREATOR = new oa7((byte) 25);
    public final String a;

    public jcf(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.s(parcel, r);
    }
}
