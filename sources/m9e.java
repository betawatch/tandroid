// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class m9e extends c4 {
    public static final Parcelable.Creator<m9e> CREATOR = new g3e((byte) 25);
    public final int a;
    public final String b;

    public m9e(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.l(parcel, 3, this.b);
        i7f.s(parcel, r);
    }
}
