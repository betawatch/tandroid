// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class na8 extends c4 {
    public static final Parcelable.Creator<na8> CREATOR = new qkd(4);
    public String a;
    public pe1 b;
    public UserAddress c;
    public vb8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 1, this.a);
        q9f.k(parcel, 2, this.b, i);
        q9f.k(parcel, 3, this.c, i);
        q9f.k(parcel, 4, this.d, i);
        q9f.l(parcel, 5, this.e);
        q9f.b(parcel, 6, this.f);
        q9f.l(parcel, 7, this.h);
        q9f.b(parcel, 8, this.n);
        q9f.s(parcel, r);
    }
}
