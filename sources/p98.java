// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class p98 extends c4 {
    public static final Parcelable.Creator<p98> CREATOR = new rid(4);
    public String a;
    public me1 b;
    public UserAddress c;
    public wa8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.k(parcel, 2, this.b, i);
        r7f.k(parcel, 3, this.c, i);
        r7f.k(parcel, 4, this.d, i);
        r7f.l(parcel, 5, this.e);
        r7f.b(parcel, 6, this.f);
        r7f.l(parcel, 7, this.h);
        r7f.b(parcel, 8, this.n);
        r7f.s(parcel, r);
    }
}
