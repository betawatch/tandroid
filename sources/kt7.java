// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kt7 extends c4 {
    public static final Parcelable.Creator<kt7> CREATOR = new zsf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public kt7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u6f.l(parcel, 4, this.c);
        u6f.s(parcel, r);
    }
}
