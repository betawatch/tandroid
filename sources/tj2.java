// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tj2 extends c4 {
    public static final Parcelable.Creator<tj2> CREATOR = new oig((byte) 2);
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
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 2, this.a, i);
        double d = this.b;
        wwh.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        wwh.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        wwh.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        wwh.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        wwh.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        wwh.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        wwh.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        wwh.p(parcel, 10, this.r);
        wwh.s(parcel, r);
    }
}
