// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n13 extends e4 {
    public static final Parcelable.Creator<n13> CREATOR = new g41((byte) 13);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final String f;

    public n13(String str, Bundle bundle, Bundle bundle2, String str2, String str3, String str4) {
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
        boolean z = (qab.h(str3) || qab.h(str4)) ? false : true;
        boolean z2 = !qab.h(str) && str3.length() == 0 && str4.length() == 0;
        if (z || z2) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + String.valueOf(str).length() + 31 + String.valueOf(str3).length() + 19 + 69);
        s98.r(sb, "Either type: ", str, ", or requestType: ", str3);
        ld6.l(tm6.r(" and protocolType: ", str4, " must be specified, but at least one contains an invalid blank value.", sb));
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.b(parcel, 2, this.b);
        c9i.b(parcel, 3, this.c);
        c9i.l(parcel, 4, this.d);
        c9i.l(parcel, 5, this.e);
        c9i.l(parcel, 6, this.f);
        c9i.s(parcel, r);
    }
}
