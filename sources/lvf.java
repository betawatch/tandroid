// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lvf extends c4 {
    public static final Parcelable.Creator<lvf> CREATOR = new wff((byte) 28);
    public final float[] a;
    public final Bitmap b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int h;

    public lvf(float[] fArr, Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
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
        int r = q9f.r(parcel, 20293);
        float[] fArr = this.a;
        if (fArr != null) {
            int r2 = q9f.r(parcel, 1);
            parcel.writeFloatArray(fArr);
            q9f.s(parcel, r2);
        }
        q9f.k(parcel, 2, this.b, i);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q9f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        q9f.q(parcel, 6, 4);
        parcel.writeInt(this.f);
        q9f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        q9f.s(parcel, r);
    }
}
