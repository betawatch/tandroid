// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mgg extends e4 {
    public static final Parcelable.Creator<mgg> CREATOR = new reg((byte) 11);
    public final int a;
    public final zgg b;

    public mgg(int i, zgg zggVar) {
        this.a = i;
        this.b = zggVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9i.k(parcel, 2, this.b, i);
        c9i.s(parcel, r);
    }
}
