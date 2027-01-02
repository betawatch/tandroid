// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sgg extends e4 {
    public static final Parcelable.Creator<sgg> CREATOR = new reg((byte) 12);
    public final int a;
    public final ks2 b;
    public final bhg c;

    public sgg(int i, ks2 ks2Var, bhg bhgVar) {
        this.a = i;
        this.b = ks2Var;
        this.c = bhgVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9i.k(parcel, 2, this.b, i);
        c9i.k(parcel, 3, this.c, i);
        c9i.s(parcel, r);
    }
}
