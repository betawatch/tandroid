// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class oze extends c4 {
    public static final Parcelable.Creator<oze> CREATOR = new oue((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public oze(int i, int i2, float f, int i3) {
        if (i != 1) {
            zf6.i("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(1);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        q6f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        q6f.s(parcel, r);
    }
}
