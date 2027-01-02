// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dii extends e4 {
    public static final Parcelable.Creator<dii> CREATOR = new edi((byte) 14);
    public final String a;
    public final String b;
    public final bzh c;
    public final String d;
    public final String e;
    public final Float f;
    public final vpi h;

    public dii(String str, String str2, bzh bzhVar, String str3, String str4, Float f, vpi vpiVar) {
        this.a = str;
        this.b = str2;
        this.c = bzhVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = vpiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dii.class == obj.getClass()) {
            dii diiVar = (dii) obj;
            if (fni.a(this.a, diiVar.a) && fni.a(this.b, diiVar.b) && fni.a(this.c, diiVar.c) && fni.a(this.d, diiVar.d) && fni.a(this.e, diiVar.e) && fni.a(this.f, diiVar.f) && fni.a(this.h, diiVar.h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.h);
        String valueOf2 = String.valueOf(this.c);
        StringBuilder n = dja.n("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        n.append(this.e);
        n.append("', starRating=");
        n.append(this.f);
        n.append(", wearDetails=");
        s98.r(n, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return b50.k(n, valueOf2, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.l(parcel, 2, this.b);
        c9i.k(parcel, 3, this.c, i);
        c9i.l(parcel, 4, this.d);
        c9i.l(parcel, 5, this.e);
        c9i.e(parcel, 6, this.f);
        c9i.k(parcel, 7, this.h, i);
        c9i.s(parcel, r);
    }
}
