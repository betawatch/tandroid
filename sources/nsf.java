// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nsf extends c4 {
    public static final Parcelable.Creator<nsf> CREATOR = new zcf((byte) 28);
    public final float[] a;
    public final Bitmap b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int h;

    public nsf(float[] fArr, Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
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
        int r = q6f.r(parcel, 20293);
        float[] fArr = this.a;
        if (fArr != null) {
            int r2 = q6f.r(parcel, 1);
            parcel.writeFloatArray(fArr);
            q6f.s(parcel, r2);
        }
        q6f.k(parcel, 2, this.b, i);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        q6f.q(parcel, 6, 4);
        parcel.writeInt(this.f);
        q6f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        q6f.s(parcel, r);
    }
}
