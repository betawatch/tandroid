// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class o66 extends c4 {
    public static final Parcelable.Creator<o66> CREATOR = new psf((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.h(parcel, 2, this.a);
        umf.l(parcel, 4, this.b);
        umf.l(parcel, 5, this.c);
        umf.h(parcel, 6, this.d);
        boolean z = this.e;
        umf.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        umf.l(parcel, 8, this.f);
        umf.s(parcel, r);
    }
}
