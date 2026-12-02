// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class bj2 extends c4 {
    public static final Parcelable.Creator<bj2> CREATOR = new sqd((byte) 2);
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
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 2, this.a, i);
        double d = this.b;
        y3f.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        y3f.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        y3f.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        y3f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        y3f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        y3f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        y3f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        y3f.p(parcel, 10, this.r);
        y3f.s(parcel, r);
    }
}
