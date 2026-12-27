// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r6h extends c4 {
    public static final Parcelable.Creator<r6h> CREATOR = new gah((byte) 0);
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

    public r6h(int i, String str, String str2, String str3, String str4, String str5, String str6, byte b, byte b2, byte b3, byte b4, String str7) {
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
        if (obj == null || r6h.class != obj.getClass()) {
            return false;
        }
        r6h r6hVar = (r6h) obj;
        if (this.a != r6hVar.a || this.n != r6hVar.n || this.r != r6hVar.r || this.s != r6hVar.s || this.w != r6hVar.w || !this.b.equals(r6hVar.b)) {
            return false;
        }
        String str = r6hVar.c;
        String str2 = this.c;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        if (!this.d.equals(r6hVar.d) || !this.e.equals(r6hVar.e) || !this.f.equals(r6hVar.f)) {
            return false;
        }
        String str3 = r6hVar.h;
        String str4 = this.h;
        if (str4 == null ? str3 != null : !str4.equals(str3)) {
            return false;
        }
        String str5 = r6hVar.x;
        String str6 = this.x;
        return str6 != null ? str6.equals(str5) : str5 == null;
    }

    public final int hashCode() {
        int k = rw2.k((this.a + 31) * 31, 31, this.b);
        String str = this.c;
        int k2 = rw2.k(rw2.k(rw2.k((k + (str != null ? str.hashCode() : 0)) * 31, 31, this.d), 31, this.e), 31, this.f);
        String str2 = this.h;
        int hashCode = (((((((((k2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.n) * 31) + this.r) * 31) + this.s) * 31) + this.w) * 31;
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
        rw2.w(sb, this.r, ", categoryId=", this.s, ", categoryCount=");
        sb.append((int) this.w);
        sb.append(", packageName='");
        sb.append(this.x);
        sb.append("'}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        String str = this.b;
        s4h.l(parcel, 3, str);
        s4h.l(parcel, 4, this.c);
        s4h.l(parcel, 5, this.d);
        s4h.l(parcel, 6, this.e);
        s4h.l(parcel, 7, this.f);
        String str2 = this.h;
        if (str2 != null) {
            str = str2;
        }
        s4h.l(parcel, 8, str);
        s4h.q(parcel, 9, 4);
        parcel.writeInt(this.n);
        s4h.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        s4h.q(parcel, 11, 4);
        parcel.writeInt(this.s);
        s4h.q(parcel, 12, 4);
        parcel.writeInt(this.w);
        s4h.l(parcel, 13, this.x);
        s4h.s(parcel, r);
    }
}
