// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class uid extends c4 {
    public static final Parcelable.Creator<uid> CREATOR = new rid((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public uid(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uid)) {
            return false;
        }
        uid uidVar = (uid) obj;
        return this.a == uidVar.a && this.b == uidVar.b && this.c == uidVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        u2f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        u2f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        u2f.s(parcel, r);
    }
}
