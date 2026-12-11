// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class m5f extends c4 {
    public static final Parcelable.Creator<m5f> CREATOR = new eve((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        int i2 = this.a;
        i7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        i7f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        i7f.s(parcel, r);
    }
}
