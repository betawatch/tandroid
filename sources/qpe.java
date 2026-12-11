// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qpe extends c4 {
    public static final Parcelable.Creator<qpe> CREATOR = new fce((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public qpe(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.b);
        i7f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        i7f.l(parcel, 4, this.a);
        i7f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        i7f.s(parcel, r);
    }
}
