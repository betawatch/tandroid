// default package

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kt extends e4 {
    public static final Parcelable.Creator<kt> CREATOR = new qtg(27);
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
        return me1.d(this.a, ktVar.a) && me1.d(this.b, ktVar.b) && me1.d(this.c, ktVar.c) && me1.d(this.d, ktVar.d) && me1.d(this.e, ktVar.e) && me1.d(this.f, ktVar.f) && me1.d(this.h, ktVar.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f});
    }

    public final String toString() {
        ArrayList arrayList = this.c;
        int size = arrayList == null ? 0 : arrayList.size();
        String valueOf = String.valueOf(this.e);
        StringBuilder n = dja.n("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        n.append(size);
        n.append(", senderAppIdentifier: ");
        n.append(this.d);
        n.append(", senderAppLaunchUrl: ");
        s98.r(n, valueOf, ", iconUrl: ", this.f, ", type: ");
        n.append(this.h);
        return n.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.l(parcel, 3, this.b);
        c9i.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        c9i.l(parcel, 6, this.d);
        c9i.k(parcel, 7, this.e, i);
        c9i.l(parcel, 8, this.f);
        c9i.l(parcel, 9, this.h);
        c9i.a(parcel, 10, this.n);
        c9i.a(parcel, 11, this.r);
        c9i.s(parcel, r);
    }
}
