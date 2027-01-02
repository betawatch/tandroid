// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a58 extends e4 {
    public static final Parcelable.Creator<a58> CREATOR = new jig(4);
    public String a;
    public xd1 b;
    public UserAddress c;
    public c68 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.k(parcel, 2, this.b, i);
        c9i.k(parcel, 3, this.c, i);
        c9i.k(parcel, 4, this.d, i);
        c9i.l(parcel, 5, this.e);
        c9i.b(parcel, 6, this.f);
        c9i.l(parcel, 7, this.h);
        c9i.b(parcel, 8, this.n);
        c9i.s(parcel, r);
    }
}
