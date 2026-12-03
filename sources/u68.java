// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class u68 extends c4 {
    public static final Parcelable.Creator<u68> CREATOR = new dgd((byte) 9);
    public boolean a;
    public boolean b;
    public ce1 c;
    public boolean d;
    public tpa e;
    public ArrayList f;
    public c88 h;
    public j8c n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        boolean z = this.a;
        v4f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        v4f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        v4f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        v4f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        v4f.k(parcel, 5, this.e, i);
        v4f.h(parcel, 6, this.f);
        v4f.k(parcel, 7, this.h, i);
        v4f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        v4f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        v4f.l(parcel, 10, this.s);
        v4f.b(parcel, 11, this.w);
        v4f.s(parcel, r);
    }
}
