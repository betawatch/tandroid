// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class eg1 extends c4 {
    public static final Parcelable.Creator<eg1> CREATOR = new yge((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.l(parcel, 2, this.b);
        nlf.l(parcel, 3, this.c);
        int i2 = this.d;
        nlf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        nlf.k(parcel, 5, this.e, i);
        nlf.s(parcel, r);
    }
}
