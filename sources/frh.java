// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class frh extends e4 {
    public static final Parcelable.Creator<frh> CREATOR = new cch((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public frh(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        o8i.p(parcel, 4, this.c);
        o8i.s(parcel, r);
    }
}
