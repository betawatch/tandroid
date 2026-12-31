// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class de1 extends e4 {
    public static final Parcelable.Creator<de1> CREATOR = new d3h((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.l(parcel, 2, this.b);
        o8i.l(parcel, 3, this.c);
        int i2 = this.d;
        o8i.q(parcel, 4, 4);
        parcel.writeInt(i2);
        o8i.k(parcel, 5, this.e, i);
        o8i.s(parcel, r);
    }
}
