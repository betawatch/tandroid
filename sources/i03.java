// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i03 extends e4 {
    public static final Parcelable.Creator<i03> CREATOR = new g41((byte) 12);
    public final String a;
    public final Bundle b;

    public i03(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.b(parcel, 2, this.b);
        c9i.s(parcel, r);
    }
}
