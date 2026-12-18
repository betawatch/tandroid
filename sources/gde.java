// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gde extends c4 {
    public static final Parcelable.Creator<gde> CREATOR = new rfe((byte) 15);
    public final long a;
    public final sp5[] b;
    public final int c;
    public final boolean d;

    public gde(long j, sp5[] sp5VarArr, int i, boolean z) {
        this.a = j;
        this.b = sp5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        hkf.o(parcel, 3, this.b, i);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        hkf.s(parcel, r);
    }
}
