// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bch extends e4 {
    public static final Parcelable.Creator<bch> CREATOR = new vbh((byte) 12);
    public final tnh a;
    public final tnh b;

    public bch(tnh tnhVar, tnh tnhVar2) {
        this.a = tnhVar;
        this.b = tnhVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bch)) {
            return false;
        }
        bch bchVar = (bch) obj;
        return y5i.a(this.a, bchVar.a) && y5i.a(this.b, bchVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        tnh tnhVar = this.a;
        c9i.c(parcel, 1, tnhVar == null ? null : tnhVar.p());
        tnh tnhVar2 = this.b;
        c9i.c(parcel, 2, tnhVar2 != null ? tnhVar2.p() : null);
        c9i.s(parcel, r);
    }
}
