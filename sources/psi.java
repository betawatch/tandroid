// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class psi extends e4 {
    public static final Parcelable.Creator<psi> CREATOR = new edi((byte) 28);
    public final float[] a;
    public final Bitmap b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int h;

    public psi(float[] fArr, Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
        this.a = fArr;
        this.b = bitmap;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.h = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        float[] fArr = this.a;
        if (fArr != null) {
            int r2 = c9i.r(parcel, 1);
            parcel.writeFloatArray(fArr);
            c9i.s(parcel, r2);
        }
        c9i.k(parcel, 2, this.b, i);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        c9i.q(parcel, 6, 4);
        parcel.writeInt(this.f);
        c9i.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        c9i.s(parcel, r);
    }
}
