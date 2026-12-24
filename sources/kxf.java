// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kxf extends c4 implements vv9 {
    public static final Parcelable.Creator<kxf> CREATOR = new psf(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // vv9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.p(parcel, 2, this.b);
        umf.m(parcel, 3, this.c);
        umf.s(parcel, r);
    }
}
