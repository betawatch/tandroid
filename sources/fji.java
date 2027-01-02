// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fji extends e4 {
    public static final Parcelable.Creator<fji> CREATOR = new edi((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public fji(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        c9i.l(parcel, 3, this.c);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9i.s(parcel, r);
    }
}
