// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class smd extends c4 {
    public static final Parcelable.Creator<smd> CREATOR = new pmd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public smd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof smd)) {
            return false;
        }
        smd smdVar = (smd) obj;
        return this.a == smdVar.a && this.b == smdVar.b && this.c == smdVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        u6f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        u6f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        u6f.s(parcel, r);
    }
}
