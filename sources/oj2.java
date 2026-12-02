// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class oj2 extends c4 {
    public static final Parcelable.Creator<oj2> CREATOR = new srd((byte) 2);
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
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 2, this.a, i);
        double d = this.b;
        w4f.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        w4f.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        w4f.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        w4f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        w4f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        w4f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        w4f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        w4f.p(parcel, 10, this.r);
        w4f.s(parcel, r);
    }
}
