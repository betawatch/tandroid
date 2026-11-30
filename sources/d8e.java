// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d8e extends c4 {
    public static final Parcelable.Creator<d8e> CREATOR = new w7e((byte) 12);
    public final wje a;
    public final wje b;

    public d8e(wje wjeVar, wje wjeVar2) {
        this.a = wjeVar;
        this.b = wjeVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d8e)) {
            return false;
        }
        d8e d8eVar = (d8e) obj;
        return nze.a(this.a, d8eVar.a) && nze.a(this.b, d8eVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        wje wjeVar = this.a;
        u2f.c(parcel, 1, wjeVar == null ? null : wjeVar.p());
        wje wjeVar2 = this.b;
        u2f.c(parcel, 2, wjeVar2 != null ? wjeVar2.p() : null);
        u2f.s(parcel, r);
    }
}
