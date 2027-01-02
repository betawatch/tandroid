// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rdg extends e4 {
    public static final Parcelable.Creator<rdg> CREATOR = new ty6((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public rdg(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9i.l(parcel, 2, this.b);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        c9i.s(parcel, r);
    }
}
