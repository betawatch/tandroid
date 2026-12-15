// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jk2 extends c4 {
    public static final Parcelable.Creator<jk2> CREATOR = new dwd((byte) 2);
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
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 2, this.a, i);
        double d = this.b;
        q9f.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        q9f.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        q9f.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        q9f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        q9f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        q9f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        q9f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        q9f.p(parcel, 10, this.r);
        q9f.s(parcel, r);
    }
}
