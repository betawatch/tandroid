// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jle extends c4 {
    public static final Parcelable.Creator<jle> CREATOR = new w7e((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public jle(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.b);
        u2f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        u2f.l(parcel, 4, this.a);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        u2f.s(parcel, r);
    }
}
