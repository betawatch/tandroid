// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b58 extends e4 {
    public static final Parcelable.Creator<b58> CREATOR = new jig((byte) 9);
    public boolean a;
    public boolean b;
    public yd1 c;
    public boolean d;
    public xha e;
    public ArrayList f;
    public d68 h;
    public d9f n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        boolean z = this.a;
        c9i.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        c9i.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        c9i.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        c9i.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        c9i.k(parcel, 5, this.e, i);
        c9i.h(parcel, 6, this.f);
        c9i.k(parcel, 7, this.h, i);
        c9i.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        c9i.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        c9i.l(parcel, 10, this.s);
        c9i.b(parcel, 11, this.w);
        c9i.s(parcel, r);
    }
}
