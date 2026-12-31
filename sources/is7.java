// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class is7 extends e4 {
    public static final Parcelable.Creator<is7> CREATOR = new cti((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public is7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o8i.l(parcel, 4, this.c);
        o8i.s(parcel, r);
    }
}
