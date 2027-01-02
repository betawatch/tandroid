// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gg5 extends e4 {
    public static final Parcelable.Creator<gg5> CREATOR = new qtg(3);
    public final String a;
    public final byte[] b;
    public final int c;

    public gg5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.c(parcel, 3, this.b);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9i.s(parcel, r);
    }
}
