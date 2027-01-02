// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fph extends e4 {
    public static final Parcelable.Creator<fph> CREATOR = new vbh((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public fph(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.b);
        c9i.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        c9i.l(parcel, 4, this.a);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        c9i.s(parcel, r);
    }
}
