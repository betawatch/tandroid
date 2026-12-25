// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hxf extends c4 {
    public static final Parcelable.Creator<hxf> CREATOR = new grf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public hxf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        nlf.l(parcel, 3, this.c);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        nlf.s(parcel, r);
    }
}
