// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gfh extends c4 {
    public static final Parcelable.Creator<gfh> CREATOR = new gah((byte) 14);
    public final String a;
    public final String b;
    public final ewg c;
    public final String d;
    public final String e;
    public final Float f;
    public final anh h;

    public gfh(String str, String str2, ewg ewgVar, String str3, String str4, Float f, anh anhVar) {
        this.a = str;
        this.b = str2;
        this.c = ewgVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = anhVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gfh.class == obj.getClass()) {
            gfh gfhVar = (gfh) obj;
            if (rgh.a(this.a, gfhVar.a) && rgh.a(this.b, gfhVar.b) && rgh.a(this.c, gfhVar.c) && rgh.a(this.d, gfhVar.d) && rgh.a(this.e, gfhVar.e) && rgh.a(this.f, gfhVar.f) && rgh.a(this.h, gfhVar.h)) {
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
        StringBuilder m = uwb.m("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        m.append(this.e);
        m.append("', starRating=");
        m.append(this.f);
        m.append(", wearDetails=");
        cz6.w(m, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return w50.k(m, valueOf2, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 1, this.a);
        s4h.l(parcel, 2, this.b);
        s4h.k(parcel, 3, this.c, i);
        s4h.l(parcel, 4, this.d);
        s4h.l(parcel, 5, this.e);
        s4h.e(parcel, 6, this.f);
        s4h.k(parcel, 7, this.h, i);
        s4h.s(parcel, r);
    }
}
