// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jjd extends c4 {
    public static final Parcelable.Creator<jjd> CREATOR = new rid(6);
    public final uid a;
    public final uid b;

    public jjd(uid uidVar, uid uidVar2) {
        this.a = uidVar;
        this.b = uidVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jjd)) {
            return false;
        }
        jjd jjdVar = (jjd) obj;
        return sd1.d(this.a, jjdVar.a) && sd1.d(this.b, jjdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 2, this.a, i);
        u2f.k(parcel, 3, this.b, i);
        u2f.s(parcel, r);
    }
}
