// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jmf extends c4 {
    public static final Parcelable.Creator<jmf> CREATOR = new fdf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final bze c;

    public jmf(int i, ArrayList arrayList, bze bzeVar) {
        this.a = i;
        this.b = arrayList;
        this.c = bzeVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.p(parcel, 2, this.b);
        u6f.k(parcel, 3, this.c, i);
        u6f.s(parcel, r);
    }
}
