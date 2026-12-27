// default package

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n2b extends c4 {
    public static final Parcelable.Creator<n2b> CREATOR = new mbf((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final ie9 r;

    public n2b(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, ie9 ie9Var) {
        t2h.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = ie9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n2b)) {
            return false;
        }
        n2b n2bVar = (n2b) obj;
        return m1h.a(this.a, n2bVar.a) && m1h.a(this.b, n2bVar.b) && m1h.a(this.c, n2bVar.c) && m1h.a(this.d, n2bVar.d) && m1h.a(this.e, n2bVar.e) && m1h.a(this.f, n2bVar.f) && m1h.a(this.h, n2bVar.h) && m1h.a(this.n, n2bVar.n) && m1h.a(this.r, n2bVar.r);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 1, this.a);
        s4h.l(parcel, 2, this.b);
        s4h.l(parcel, 3, this.c);
        s4h.l(parcel, 4, this.d);
        s4h.k(parcel, 5, this.e, i);
        s4h.l(parcel, 6, this.f);
        s4h.l(parcel, 7, this.h);
        s4h.l(parcel, 8, this.n);
        s4h.k(parcel, 9, this.r, i);
        s4h.s(parcel, r);
    }
}
