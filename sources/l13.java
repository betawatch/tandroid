// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l13 extends e4 {
    public static final Parcelable.Creator<l13> CREATOR = new m41((byte) 12);
    public final String a;
    public final Bundle b;

    public l13(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.b(parcel, 2, this.b);
        o8i.s(parcel, r);
    }
}
