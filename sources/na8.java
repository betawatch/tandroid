// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class na8 extends c4 {
    public static final Parcelable.Creator<na8> CREATOR = new f7g(4);
    public String a;
    public re1 b;
    public UserAddress c;
    public ob8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.k(parcel, 2, this.b, i);
        wwh.k(parcel, 3, this.c, i);
        wwh.k(parcel, 4, this.d, i);
        wwh.l(parcel, 5, this.e);
        wwh.b(parcel, 6, this.f);
        wwh.l(parcel, 7, this.h);
        wwh.b(parcel, 8, this.n);
        wwh.s(parcel, r);
    }
}
