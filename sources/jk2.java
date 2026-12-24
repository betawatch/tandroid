// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jk2 extends c4 {
    public static final Parcelable.Creator<jk2> CREATOR = new nzd((byte) 2);
    public LatLng a;
    public double b;
    public float c;
    public int d;
    public int e;
    public float f;
    public boolean h;
    public boolean n;
    public ArrayList r;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.k(parcel, 2, this.a, i);
        double d = this.b;
        ucf.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        ucf.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        ucf.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        ucf.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        ucf.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        ucf.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        ucf.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        ucf.p(parcel, 10, this.r);
        ucf.s(parcel, r);
    }
}
