// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rw5 extends c4 {
    public static final Parcelable.Creator<rw5> CREATOR = new kaf((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.h(parcel, 2, this.a);
        x3f.l(parcel, 4, this.b);
        x3f.l(parcel, 5, this.c);
        x3f.h(parcel, 6, this.d);
        boolean z = this.e;
        x3f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        x3f.l(parcel, 8, this.f);
        x3f.s(parcel, r);
    }
}
