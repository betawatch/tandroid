// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ojf extends c4 {
    public static final Parcelable.Creator<ojf> CREATOR = new kaf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final iwe c;

    public ojf(int i, ArrayList arrayList, iwe iweVar) {
        this.a = i;
        this.b = arrayList;
        this.c = iweVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.p(parcel, 2, this.b);
        x3f.k(parcel, 3, this.c, i);
        x3f.s(parcel, r);
    }
}
