// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ef0 extends c4 {
    public static final Parcelable.Creator<ef0> CREATOR = new zre((byte) 2);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.l(parcel, 4, this.c);
        x3f.l(parcel, 5, this.d);
        x3f.l(parcel, 6, this.e);
        x3f.l(parcel, 7, this.f);
        x3f.l(parcel, 8, this.h);
        x3f.s(parcel, r);
    }
}
