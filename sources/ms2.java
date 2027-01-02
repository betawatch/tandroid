// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ms2 extends e4 {
    public static final Parcelable.Creator<ms2> CREATOR = new tuh((byte) 24);
    public final nm9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public ms2(nm9 nm9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = nm9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 1, this.a, i);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9i.g(parcel, 4, this.d);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        c9i.g(parcel, 6, this.f);
        c9i.s(parcel, r);
    }
}
