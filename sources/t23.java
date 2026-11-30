// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class t23 extends c4 {
    public static final Parcelable.Creator<t23> CREATOR = new h31((byte) 13);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final String f;

    public t23(String str, Bundle bundle, Bundle bundle2, String str2, String str3, String str4) {
        str.getClass();
        bundle.getClass();
        bundle2.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = bundle;
        this.c = bundle2;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        boolean z = (bhb.h(str3) || bhb.h(str4)) ? false : true;
        boolean z2 = !bhb.h(str) && str3.length() == 0 && str4.length() == 0;
        if (z || z2) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + String.valueOf(str).length() + 31 + String.valueOf(str3).length() + 19 + 69);
        uv6.v(sb, "Either type: ", str, ", or requestType: ", str3);
        wd6.i(uv6.p(" and protocolType: ", str4, " must be specified, but at least one contains an invalid blank value.", sb));
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.b(parcel, 2, this.b);
        u2f.b(parcel, 3, this.c);
        u2f.l(parcel, 4, this.d);
        u2f.l(parcel, 5, this.e);
        u2f.l(parcel, 6, this.f);
        u2f.s(parcel, r);
    }
}
