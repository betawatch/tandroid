// default package

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ht extends c4 {
    public static final Parcelable.Creator<ht> CREATOR = new oig(27);
    public final String a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final Boolean n;
    public final Boolean r;

    public ht(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2) {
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
        if (!(obj instanceof ht)) {
            return false;
        }
        ht htVar = (ht) obj;
        return gf1.d(this.a, htVar.a) && gf1.d(this.b, htVar.b) && gf1.d(this.c, htVar.c) && gf1.d(this.d, htVar.d) && gf1.d(this.e, htVar.e) && gf1.d(this.f, htVar.f) && gf1.d(this.h, htVar.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f});
    }

    public final String toString() {
        ArrayList arrayList = this.c;
        int size = arrayList == null ? 0 : arrayList.size();
        String valueOf = String.valueOf(this.e);
        StringBuilder n = emb.n("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        n.append(size);
        n.append(", senderAppIdentifier: ");
        n.append(this.d);
        n.append(", senderAppLaunchUrl: ");
        ss6.x(n, valueOf, ", iconUrl: ", this.f, ", type: ");
        n.append(this.h);
        return n.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        wwh.l(parcel, 6, this.d);
        wwh.k(parcel, 7, this.e, i);
        wwh.l(parcel, 8, this.f);
        wwh.l(parcel, 9, this.h);
        wwh.a(parcel, 10, this.n);
        wwh.a(parcel, 11, this.r);
        wwh.s(parcel, r);
    }
}
