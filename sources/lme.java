// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lme extends c4 {
    public static final Parcelable.Creator<lme> CREATOR = new z8e((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public lme(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.b);
        x3f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        x3f.l(parcel, 4, this.a);
        x3f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        x3f.s(parcel, r);
    }
}
