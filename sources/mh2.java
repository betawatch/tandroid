// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mh2 extends e4 {
    public static final Parcelable.Creator<mh2> CREATOR = new qtg((byte) 2);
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
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 2, this.a, i);
        double d = this.b;
        c9i.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        c9i.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        c9i.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        c9i.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        c9i.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        c9i.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        c9i.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        c9i.p(parcel, 10, this.r);
        c9i.s(parcel, r);
    }
}
