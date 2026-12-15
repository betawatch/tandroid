// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ecf extends c4 {
    public static final Parcelable.Creator<ecf> CREATOR = new uff((byte) 0);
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

    public ecf(int i, String str, String str2, String str3, String str4, String str5, String str6, byte b, byte b2, byte b3, byte b4, String str7) {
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
        if (obj == null || ecf.class != obj.getClass()) {
            return false;
        }
        ecf ecfVar = (ecf) obj;
        if (this.a != ecfVar.a || this.n != ecfVar.n || this.r != ecfVar.r || this.s != ecfVar.s || this.w != ecfVar.w || !this.b.equals(ecfVar.b)) {
            return false;
        }
        String str = ecfVar.c;
        String str2 = this.c;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        if (!this.d.equals(ecfVar.d) || !this.e.equals(ecfVar.e) || !this.f.equals(ecfVar.f)) {
            return false;
        }
        String str3 = ecfVar.h;
        String str4 = this.h;
        if (str4 == null ? str3 != null : !str4.equals(str3)) {
            return false;
        }
        String str5 = ecfVar.x;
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
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        String str = this.b;
        o9f.l(parcel, 3, str);
        o9f.l(parcel, 4, this.c);
        o9f.l(parcel, 5, this.d);
        o9f.l(parcel, 6, this.e);
        o9f.l(parcel, 7, this.f);
        String str2 = this.h;
        if (str2 != null) {
            str = str2;
        }
        o9f.l(parcel, 8, str);
        o9f.q(parcel, 9, 4);
        parcel.writeInt(this.n);
        o9f.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        o9f.q(parcel, 11, 4);
        parcel.writeInt(this.s);
        o9f.q(parcel, 12, 4);
        parcel.writeInt(this.w);
        o9f.l(parcel, 13, this.x);
        o9f.s(parcel, r);
    }
}
