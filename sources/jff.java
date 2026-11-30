// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jff extends c4 {
    public static final Parcelable.Creator<jff> CREATOR = new i9f((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public jff(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        u2f.l(parcel, 3, this.c);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u2f.s(parcel, r);
    }
}
