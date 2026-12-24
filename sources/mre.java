// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mre extends c4 {
    public static final Parcelable.Creator<mre> CREATOR = new gre((byte) 12);
    public final e3f a;
    public final e3f b;

    public mre(e3f e3fVar, e3f e3fVar2) {
        this.a = e3fVar;
        this.b = e3fVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mre)) {
            return false;
        }
        mre mreVar = (mre) obj;
        return tjf.a(this.a, mreVar.a) && tjf.a(this.b, mreVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        e3f e3fVar = this.a;
        umf.c(parcel, 1, e3fVar == null ? null : e3fVar.p());
        e3f e3fVar2 = this.b;
        umf.c(parcel, 2, e3fVar2 != null ? e3fVar2.p() : null);
        umf.s(parcel, r);
    }
}
