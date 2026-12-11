// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class k0f extends c4 {
    public static final Parcelable.Creator<k0f> CREATOR = new eve((byte) 17);
    public Bundle a;
    public hb4[] b;
    public int c;
    public cv2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.b(parcel, 1, this.a);
        i7f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        i7f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        i7f.k(parcel, 4, this.d, i);
        i7f.s(parcel, r);
    }
}
