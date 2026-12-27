// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gm2 extends c4 {
    public static final Parcelable.Creator<gm2> CREATOR = new rqf((byte) 2);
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
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 2, this.a, i);
        double d = this.b;
        s4h.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        s4h.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        s4h.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        s4h.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        s4h.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        s4h.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        s4h.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        s4h.p(parcel, 10, this.r);
        s4h.s(parcel, r);
    }
}
