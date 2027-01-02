// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pmh extends e4 {
    public static final Parcelable.Creator<pmh> CREATOR = new vbh((byte) 14);
    public final int a;
    public final wrg b;

    public pmh(int i, wrg wrgVar) {
        this.a = i;
        this.b = wrgVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9i.k(parcel, 3, this.b, i);
        c9i.s(parcel, r);
    }
}
