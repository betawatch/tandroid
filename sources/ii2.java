// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ii2 extends c4 {
    public static final Parcelable.Creator<ii2> CREATOR = new opd((byte) 2);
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
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 2, this.a, i);
        double d = this.b;
        u2f.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        u2f.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        u2f.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        u2f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        u2f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        u2f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        u2f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        u2f.p(parcel, 10, this.r);
        u2f.s(parcel, r);
    }
}
