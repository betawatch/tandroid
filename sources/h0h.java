// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h0h extends e4 {
    public static final Parcelable.Creator<h0h> CREATOR = new w2h(14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final h0h h;
    public final s4h n;

    static {
        Process.myUid();
        Process.myPid();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h0h(int i, int i2, String str, String str2, String str3, int i3, List list, h0h h0hVar) {
        y4h y4hVar;
        y4h y4hVar2;
        s4h s4hVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        k4h k4hVar = s4h.b;
        if (list instanceof f4h) {
            s4hVar = (s4h) ((f4h) list);
            if (s4hVar.k()) {
                Object[] array = s4hVar.toArray(f4h.a);
                int length = array.length;
                if (length == 0) {
                    y4hVar2 = y4h.e;
                    s4hVar = y4hVar2;
                } else {
                    y4hVar = new y4h(length, array);
                    s4hVar = y4hVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    tag.j(dja.j(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                y4hVar2 = y4h.e;
                s4hVar = y4hVar2;
            } else {
                y4hVar = new y4h(length2, array2);
                s4hVar = y4hVar;
            }
        }
        this.n = s4hVar;
        this.h = h0hVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h0h)) {
            return false;
        }
        h0h h0hVar = (h0h) obj;
        return this.a == h0hVar.a && this.b == h0hVar.b && this.e == h0hVar.e && this.c.equals(h0hVar.c) && ski.a(this.d, h0hVar.d) && ski.a(this.f, h0hVar.f) && ski.a(this.h, h0hVar.h) && this.n.equals(h0hVar.n);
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
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9i.l(parcel, 3, this.c);
        c9i.l(parcel, 4, this.d);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        c9i.l(parcel, 6, this.f);
        c9i.k(parcel, 7, this.h, i);
        c9i.p(parcel, 8, this.n);
        c9i.s(parcel, r);
    }
}
