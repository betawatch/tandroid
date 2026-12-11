// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class end extends c4 {
    public static final Parcelable.Creator<end> CREATOR = new bnd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public end(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof end)) {
            return false;
        }
        end endVar = (end) obj;
        return this.a == endVar.a && this.b == endVar.b && this.c == endVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        i7f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        i7f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        i7f.s(parcel, r);
    }
}
