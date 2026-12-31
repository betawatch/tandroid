// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class aqi extends e4 {
    public static final Parcelable.Creator<aqi> CREATOR = new cti((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static aqi b(oh2 oh2Var) {
        aqi aqiVar = new aqi();
        le0 le0Var = (le0) oh2Var.b;
        aqiVar.a = le0Var.a;
        aqiVar.b = le0Var.b;
        aqiVar.e = le0Var.c;
        aqiVar.c = 0;
        aqiVar.d = 0L;
        return aqiVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        int i2 = this.a;
        o8i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        o8i.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        o8i.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        o8i.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        o8i.q(parcel, 6, 4);
        parcel.writeInt(i5);
        o8i.s(parcel, r);
    }
}
