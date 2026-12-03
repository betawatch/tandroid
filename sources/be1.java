// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class be1 extends c4 {
    public static final Parcelable.Creator<be1> CREATOR = new a1e((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 1, this.a);
        w4f.l(parcel, 2, this.b);
        w4f.l(parcel, 3, this.c);
        int i2 = this.d;
        w4f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        w4f.k(parcel, 5, this.e, i);
        w4f.s(parcel, r);
    }
}
