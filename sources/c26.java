// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class c26 extends c4 {
    public static final Parcelable.Creator<c26> CREATOR = new z8e((byte) 3);
    public String a;
    public String b;
    public ArrayList c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.p(parcel, 4, this.c);
        x3f.s(parcel, r);
    }
}
