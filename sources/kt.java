// default package

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kt extends e4 {
    public static final Parcelable.Creator<kt> CREATOR = new xtg(27);
    public final String a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final Boolean n;
    public final Boolean r;

    public kt(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = str3;
        this.e = uri;
        this.f = str4;
        this.h = str5;
        this.n = bool;
        this.r = bool2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kt)) {
            return false;
        }
        kt ktVar = (kt) obj;
        return se1.d(this.a, ktVar.a) && se1.d(this.b, ktVar.b) && se1.d(this.c, ktVar.c) && se1.d(this.d, ktVar.d) && se1.d(this.e, ktVar.e) && se1.d(this.f, ktVar.f) && se1.d(this.h, ktVar.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f});
    }

    public final String toString() {
        ArrayList arrayList = this.c;
        int size = arrayList == null ? 0 : arrayList.size();
        String valueOf = String.valueOf(this.e);
        StringBuilder o = loa.o("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        o.append(size);
        o.append(", senderAppIdentifier: ");
        o.append(this.d);
        o.append(", senderAppLaunchUrl: ");
        dd8.r(o, valueOf, ", iconUrl: ", this.f, ", type: ");
        o.append(this.h);
        return o.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        o8i.l(parcel, 6, this.d);
        o8i.k(parcel, 7, this.e, i);
        o8i.l(parcel, 8, this.f);
        o8i.l(parcel, 9, this.h);
        o8i.a(parcel, 10, this.n);
        o8i.a(parcel, 11, this.r);
        o8i.s(parcel, r);
    }
}
