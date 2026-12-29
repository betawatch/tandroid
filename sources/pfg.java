// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pfg extends c4 {
    public static final Parcelable.Creator<pfg> CREATOR = new mfg((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public pfg(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pfg)) {
            return false;
        }
        pfg pfgVar = (pfg) obj;
        return this.a == pfgVar.a && this.b == pfgVar.b && this.c == pfgVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        n0i.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        n0i.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        n0i.s(parcel, r);
    }
}
