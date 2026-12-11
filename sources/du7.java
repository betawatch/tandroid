// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class du7 extends c4 {
    public static final Parcelable.Creator<du7> CREATOR = new ktf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public du7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        i7f.l(parcel, 4, this.c);
        i7f.s(parcel, r);
    }
}
