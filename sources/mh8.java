// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mh8 extends c4 {
    public static final Parcelable.Creator<mh8> CREATOR = new kff((byte) 9);
    public boolean a;
    public boolean b;
    public ag1 c;
    public boolean d;
    public r1b e;
    public ArrayList f;
    public ti8 h;
    public b5e n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        boolean z = this.a;
        s4h.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        s4h.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        s4h.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        s4h.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        s4h.k(parcel, 5, this.e, i);
        s4h.h(parcel, 6, this.f);
        s4h.k(parcel, 7, this.h, i);
        s4h.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        s4h.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        s4h.l(parcel, 10, this.s);
        s4h.b(parcel, 11, this.w);
        s4h.s(parcel, r);
    }
}
