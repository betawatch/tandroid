// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tr5 extends c4 {
    public static final Parcelable.Creator<tr5> CREATOR = new fce((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public tr5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        i7f.s(parcel, r);
    }
}
