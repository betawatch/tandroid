// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sce extends c4 {
    public static final Parcelable.Creator<sce> CREATOR = new mce((byte) 12);
    public final loe a;
    public final loe b;

    public sce(loe loeVar, loe loeVar2) {
        this.a = loeVar;
        this.b = loeVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sce)) {
            return false;
        }
        sce sceVar = (sce) obj;
        return m4f.a(this.a, sceVar.a) && m4f.a(this.b, sceVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        loe loeVar = this.a;
        r7f.c(parcel, 1, loeVar == null ? null : loeVar.p());
        loe loeVar2 = this.b;
        r7f.c(parcel, 2, loeVar2 != null ? loeVar2.p() : null);
        r7f.s(parcel, r);
    }
}
