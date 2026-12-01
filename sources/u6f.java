// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class u6f extends c4 {
    public static final Parcelable.Creator<u6f> CREATOR = new kaf((byte) 0);
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String h;
    public final byte n;
    public final byte r;
    public final byte s;
    public final byte w;
    public final String x;

    public u6f(int i, String str, String str2, String str3, String str4, String str5, String str6, byte b, byte b2, byte b3, byte b4, String str7) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.h = str6;
        this.n = b;
        this.r = b2;
        this.s = b3;
        this.w = b4;
        this.x = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u6f.class != obj.getClass()) {
            return false;
        }
        u6f u6fVar = (u6f) obj;
        if (this.a != u6fVar.a || this.n != u6fVar.n || this.r != u6fVar.r || this.s != u6fVar.s || this.w != u6fVar.w || !this.b.equals(u6fVar.b)) {
            return false;
        }
        String str = u6fVar.c;
        String str2 = this.c;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        if (!this.d.equals(u6fVar.d) || !this.e.equals(u6fVar.e) || !this.f.equals(u6fVar.f)) {
            return false;
        }
        String str3 = u6fVar.h;
        String str4 = this.h;
        if (str4 == null ? str3 != null : !str4.equals(str3)) {
            return false;
        }
        String str5 = u6fVar.x;
        String str6 = this.x;
        return str6 != null ? str6.equals(str5) : str5 == null;
    }

    public final int hashCode() {
        int j = et2.j((this.a + 31) * 31, 31, this.b);
        String str = this.c;
        int j2 = et2.j(et2.j(et2.j((j + (str != null ? str.hashCode() : 0)) * 31, 31, this.d), 31, this.e), 31, this.f);
        String str2 = this.h;
        int hashCode = (((((((((j2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.n) * 31) + this.r) * 31) + this.s) * 31) + this.w) * 31;
        String str3 = this.x;
        return hashCode + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AncsNotificationParcelable{, id=");
        sb.append(this.a);
        sb.append(", appId='");
        sb.append(this.b);
        sb.append("', dateTime='");
        sb.append(this.c);
        sb.append("', eventId=");
        sb.append((int) this.n);
        sb.append(", eventFlags=");
        et2.v(sb, this.r, ", categoryId=", this.s, ", categoryCount=");
        sb.append((int) this.w);
        sb.append(", packageName='");
        sb.append(this.x);
        sb.append("'}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        String str = this.b;
        x3f.l(parcel, 3, str);
        x3f.l(parcel, 4, this.c);
        x3f.l(parcel, 5, this.d);
        x3f.l(parcel, 6, this.e);
        x3f.l(parcel, 7, this.f);
        String str2 = this.h;
        if (str2 != null) {
            str = str2;
        }
        x3f.l(parcel, 8, str);
        x3f.q(parcel, 9, 4);
        parcel.writeInt(this.n);
        x3f.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        x3f.q(parcel, 11, 4);
        parcel.writeInt(this.s);
        x3f.q(parcel, 12, 4);
        parcel.writeInt(this.w);
        x3f.l(parcel, 13, this.x);
        x3f.s(parcel, r);
    }
}
