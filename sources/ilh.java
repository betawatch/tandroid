// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ilh extends c4 {
    public static final Parcelable.Creator<ilh> CREATOR = new gah(22);
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String h;
    public final boolean n;
    public final int r;

    public ilh(String str, int i, int i2, String str2, mhg mhgVar) {
        t2h.h(str);
        this.a = str;
        this.b = i;
        this.c = i2;
        this.h = str2;
        this.d = null;
        this.e = null;
        this.f = true;
        this.n = false;
        this.r = mhgVar.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ilh) {
            ilh ilhVar = (ilh) obj;
            if (m1h.a(this.a, ilhVar.a) && this.b == ilhVar.b && this.c == ilhVar.c && m1h.a(this.h, ilhVar.h) && m1h.a(this.d, ilhVar.d) && m1h.a(this.e, ilhVar.e) && this.f == ilhVar.f && this.n == ilhVar.n && this.r == ilhVar.r) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b), Integer.valueOf(this.c), this.h, this.d, this.e, Boolean.valueOf(this.f), Boolean.valueOf(this.n), Integer.valueOf(this.r)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayLoggerContext[package=");
        sb.append(this.a);
        sb.append(",packageVersionCode=");
        sb.append(this.b);
        sb.append(",logSource=");
        sb.append(this.c);
        sb.append(",logSourceName=");
        sb.append(this.h);
        sb.append(",uploadAccount=");
        sb.append(this.d);
        sb.append(",loggingId=");
        sb.append(this.e);
        sb.append(",logAndroidId=");
        sb.append(this.f);
        sb.append(",isAnonymous=");
        sb.append(this.n);
        sb.append(",qosTier=");
        return uwb.j(sb, this.r, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        s4h.l(parcel, 5, this.d);
        s4h.l(parcel, 6, this.e);
        s4h.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        s4h.l(parcel, 8, this.h);
        s4h.q(parcel, 9, 4);
        parcel.writeInt(this.n ? 1 : 0);
        s4h.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        s4h.s(parcel, r);
    }

    public ilh(String str, int i, int i2, String str2, String str3, boolean z, String str4, boolean z2, int i3) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
        this.e = str3;
        this.f = z;
        this.h = str4;
        this.n = z2;
        this.r = i3;
    }
}
