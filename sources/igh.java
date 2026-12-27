// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class igh extends c4 {
    public static final Parcelable.Creator<igh> CREATOR = new gah((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public igh(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 1, this.a);
        s4h.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        s4h.l(parcel, 3, this.c);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        s4h.s(parcel, r);
    }
}
