// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class un5 extends e4 {
    public static final Parcelable.Creator<un5> CREATOR = new vbh((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public un5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9i.s(parcel, r);
    }
}
