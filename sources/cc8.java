// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class cc8 extends c4 {
    public static final Parcelable.Creator<cc8> CREATOR = new ynd(4);
    public String a;
    public le1 b;
    public UserAddress c;
    public kd8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 1, this.a);
        vcf.k(parcel, 2, this.b, i);
        vcf.k(parcel, 3, this.c, i);
        vcf.k(parcel, 4, this.d, i);
        vcf.l(parcel, 5, this.e);
        vcf.b(parcel, 6, this.f);
        vcf.l(parcel, 7, this.h);
        vcf.b(parcel, 8, this.n);
        vcf.s(parcel, r);
    }
}
