// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ha8 extends c4 {
    public static final Parcelable.Creator<ha8> CREATOR = new dkd(4);
    public String a;
    public pe1 b;
    public UserAddress c;
    public pb8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.k(parcel, 2, this.b, i);
        c9f.k(parcel, 3, this.c, i);
        c9f.k(parcel, 4, this.d, i);
        c9f.l(parcel, 5, this.e);
        c9f.b(parcel, 6, this.f);
        c9f.l(parcel, 7, this.h);
        c9f.b(parcel, 8, this.n);
        c9f.s(parcel, r);
    }
}
