// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dqe extends c4 {
    public static final Parcelable.Creator<dqe> CREATOR = new xpe((byte) 12);
    public final v1f a;
    public final v1f b;

    public dqe(v1f v1fVar, v1f v1fVar2) {
        this.a = v1fVar;
        this.b = v1fVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dqe)) {
            return false;
        }
        dqe dqeVar = (dqe) obj;
        return lif.a(this.a, dqeVar.a) && lif.a(this.b, dqeVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        v1f v1fVar = this.a;
        nlf.c(parcel, 1, v1fVar == null ? null : v1fVar.p());
        v1f v1fVar2 = this.b;
        nlf.c(parcel, 2, v1fVar2 != null ? v1fVar2.p() : null);
        nlf.s(parcel, r);
    }
}
