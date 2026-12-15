// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kpd extends c4 {
    public static final Parcelable.Creator<kpd> CREATOR = new hpd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public kpd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kpd)) {
            return false;
        }
        kpd kpdVar = (kpd) obj;
        return this.a == kpdVar.a && this.b == kpdVar.b && this.c == kpdVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        q9f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        q9f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        q9f.s(parcel, r);
    }
}
