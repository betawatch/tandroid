// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class p9i extends e4 {
    public static final Parcelable.Creator<p9i> CREATOR = new edi((byte) 0);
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

    public p9i(int i, String str, String str2, String str3, String str4, String str5, String str6, byte b, byte b2, byte b3, byte b4, String str7) {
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
        if (obj == null || p9i.class != obj.getClass()) {
            return false;
        }
        p9i p9iVar = (p9i) obj;
        if (this.a != p9iVar.a || this.n != p9iVar.n || this.r != p9iVar.r || this.s != p9iVar.s || this.w != p9iVar.w || !this.b.equals(p9iVar.b)) {
            return false;
        }
        String str = p9iVar.c;
        String str2 = this.c;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        if (!this.d.equals(p9iVar.d) || !this.e.equals(p9iVar.e) || !this.f.equals(p9iVar.f)) {
            return false;
        }
        String str3 = p9iVar.h;
        String str4 = this.h;
        if (str4 == null ? str3 != null : !str4.equals(str3)) {
            return false;
        }
        String str5 = p9iVar.x;
        String str6 = this.x;
        return str6 != null ? str6.equals(str5) : str5 == null;
    }

    public final int hashCode() {
        int k = sr2.k((this.a + 31) * 31, 31, this.b);
        String str = this.c;
        int k2 = sr2.k(sr2.k(sr2.k((k + (str != null ? str.hashCode() : 0)) * 31, 31, this.d), 31, this.e), 31, this.f);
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
        sr2.v(sb, this.r, ", categoryId=", this.s, ", categoryCount=");
        sb.append((int) this.w);
        sb.append(", packageName='");
        sb.append(this.x);
        sb.append("'}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        String str = this.b;
        c9i.l(parcel, 3, str);
        c9i.l(parcel, 4, this.c);
        c9i.l(parcel, 5, this.d);
        c9i.l(parcel, 6, this.e);
        c9i.l(parcel, 7, this.f);
        String str2 = this.h;
        if (str2 != null) {
            str = str2;
        }
        c9i.l(parcel, 8, str);
        c9i.q(parcel, 9, 4);
        parcel.writeInt(this.n);
        c9i.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        c9i.q(parcel, 11, 4);
        parcel.writeInt(this.s);
        c9i.q(parcel, 12, 4);
        parcel.writeInt(this.w);
        c9i.l(parcel, 13, this.x);
        c9i.s(parcel, r);
    }
}
