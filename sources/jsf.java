// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class jsf extends c4 {
    public static final Parcelable.Creator<jsf> CREATOR = new fjf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final c5f c;

    public jsf(int i, ArrayList arrayList, c5f c5fVar) {
        this.a = i;
        this.b = arrayList;
        this.c = c5fVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        vcf.p(parcel, 2, this.b);
        vcf.k(parcel, 3, this.c, i);
        vcf.s(parcel, r);
    }
}
