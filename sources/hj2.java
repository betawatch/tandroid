// default package

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hj2 extends e4 {
    public static final Parcelable.Creator<hj2> CREATOR = new jig((byte) 1);
    public final Intent a;

    public hj2(Intent intent) {
        this.a = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 1, this.a, i);
        c9i.s(parcel, r);
    }
}
