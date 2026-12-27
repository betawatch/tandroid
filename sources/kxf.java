// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kxf extends c4 {
    public static final Parcelable.Creator<kxf> CREATOR = new yzf(14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final kxf h;
    public final u1g n;

    static {
        Process.myUid();
        Process.myPid();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public kxf(int i, int i2, String str, String str2, String str3, int i3, List list, kxf kxfVar) {
        a2g a2gVar;
        a2g a2gVar2;
        u1g u1gVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        m1g m1gVar = u1g.b;
        if (list instanceof h1g) {
            u1gVar = (u1g) ((h1g) list);
            if (u1gVar.k()) {
                Object[] array = u1gVar.toArray(h1g.a);
                int length = array.length;
                if (length == 0) {
                    a2gVar2 = a2g.e;
                    u1gVar = a2gVar2;
                } else {
                    a2gVar = new a2g(length, array);
                    u1gVar = a2gVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    j9f.i(uwb.i(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                a2gVar2 = a2g.e;
                u1gVar = a2gVar2;
            } else {
                a2gVar = new a2g(length2, array2);
                u1gVar = a2gVar;
            }
        }
        this.n = u1gVar;
        this.h = kxfVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kxf)) {
            return false;
        }
        kxf kxfVar = (kxf) obj;
        return this.a == kxfVar.a && this.b == kxfVar.b && this.e == kxfVar.e && this.c.equals(kxfVar.c) && kch.a(this.d, kxfVar.d) && kch.a(this.f, kxfVar.f) && kch.a(this.h, kxfVar.h) && this.n.equals(kxfVar.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.c, this.d, this.f});
    }

    public final String toString() {
        String str = this.c;
        int length = str.length() + 18;
        String str2 = this.d;
        if (str2 != null) {
            length += str2.length();
        }
        StringBuilder sb = new StringBuilder(length);
        sb.append(this.a);
        sb.append("/");
        sb.append(str);
        if (str2 != null) {
            sb.append("[");
            if (str2.startsWith(str)) {
                sb.append((CharSequence) str2, str.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        String str3 = this.f;
        if (str3 != null) {
            sb.append("/");
            sb.append(Integer.toHexString(str3.hashCode()));
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        s4h.l(parcel, 3, this.c);
        s4h.l(parcel, 4, this.d);
        s4h.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        s4h.l(parcel, 6, this.f);
        s4h.k(parcel, 7, this.h, i);
        s4h.p(parcel, 8, this.n);
        s4h.s(parcel, r);
    }
}
