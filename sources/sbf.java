// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sbf extends c4 {
    public static final Parcelable.Creator<sbf> CREATOR = new iff((byte) 0);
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

    public sbf(int i, String str, String str2, String str3, String str4, String str5, String str6, byte b, byte b2, byte b3, byte b4, String str7) {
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
        if (obj == null || sbf.class != obj.getClass()) {
            return false;
        }
        sbf sbfVar = (sbf) obj;
        if (this.a != sbfVar.a || this.n != sbfVar.n || this.r != sbfVar.r || this.s != sbfVar.s || this.w != sbfVar.w || !this.b.equals(sbfVar.b)) {
            return false;
        }
        String str = sbfVar.c;
        String str2 = this.c;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        if (!this.d.equals(sbfVar.d) || !this.e.equals(sbfVar.e) || !this.f.equals(sbfVar.f)) {
            return false;
        }
        String str3 = sbfVar.h;
        String str4 = this.h;
        if (str4 == null ? str3 != null : !str4.equals(str3)) {
            return false;
        }
        String str5 = sbfVar.x;
        String str6 = this.x;
        return str6 != null ? str6.equals(str5) : str5 == null;
    }

    public final int hashCode() {
        int h = zu2.h((this.a + 31) * 31, 31, this.b);
        String str = this.c;
        int h2 = zu2.h(zu2.h(zu2.h((h + (str != null ? str.hashCode() : 0)) * 31, 31, this.d), 31, this.e), 31, this.f);
        String str2 = this.h;
        int hashCode = (((((((((h2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.n) * 31) + this.r) * 31) + this.s) * 31) + this.w) * 31;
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
        zu2.v(sb, this.r, ", categoryId=", this.s, ", categoryCount=");
        sb.append((int) this.w);
        sb.append(", packageName='");
        sb.append(this.x);
        sb.append("'}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        String str = this.b;
        c9f.l(parcel, 3, str);
        c9f.l(parcel, 4, this.c);
        c9f.l(parcel, 5, this.d);
        c9f.l(parcel, 6, this.e);
        c9f.l(parcel, 7, this.f);
        String str2 = this.h;
        if (str2 != null) {
            str = str2;
        }
        c9f.l(parcel, 8, str);
        c9f.q(parcel, 9, 4);
        parcel.writeInt(this.n);
        c9f.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        c9f.q(parcel, 11, 4);
        parcel.writeInt(this.s);
        c9f.q(parcel, 12, 4);
        parcel.writeInt(this.w);
        c9f.l(parcel, 13, this.x);
        c9f.s(parcel, r);
    }
}
