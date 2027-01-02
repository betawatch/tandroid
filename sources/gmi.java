// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gmi extends e4 {
    public static final Parcelable.Creator<gmi> CREATOR = new edi((byte) 18);
    public final int a;
    public final ArrayList b;
    public final bzh c;

    public gmi(int i, ArrayList arrayList, bzh bzhVar) {
        this.a = i;
        this.b = arrayList;
        this.c = bzhVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9i.p(parcel, 2, this.b);
        c9i.k(parcel, 3, this.c, i);
        c9i.s(parcel, r);
    }
}
