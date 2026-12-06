// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class k43 extends c4 {
    public static final Parcelable.Creator<k43> CREATOR = new k41((byte) 13);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final String f;

    public k43(String str, Bundle bundle, Bundle bundle2, String str2, String str3, String str4) {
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
        boolean z = (vkb.h(str3) || vkb.h(str4)) ? false : true;
        boolean z2 = !vkb.h(str) && str3.length() == 0 && str4.length() == 0;
        if (z || z2) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + String.valueOf(str).length() + 31 + String.valueOf(str3).length() + 19 + 69);
        ez6.u(sb, "Either type: ", str, ", or requestType: ", str3);
        eg6.i(ez6.o(" and protocolType: ", str4, " must be specified, but at least one contains an invalid blank value.", sb));
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.b(parcel, 2, this.b);
        u6f.b(parcel, 3, this.c);
        u6f.l(parcel, 4, this.d);
        u6f.l(parcel, 5, this.e);
        u6f.l(parcel, 6, this.f);
        u6f.s(parcel, r);
    }
}
