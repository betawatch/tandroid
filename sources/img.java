// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class img extends c4 {
    public static final Parcelable.Creator<img> CREATOR = new y8g((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public img(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.b);
        s4h.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        s4h.l(parcel, 4, this.a);
        s4h.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        s4h.s(parcel, r);
    }
}
