// default package

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class roa extends c4 {
    public static final Parcelable.Creator<roa> CREATOR = new had((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final j19 r;

    public roa(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, j19 j19Var) {
        r0f.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = j19Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof roa)) {
            return false;
        }
        roa roaVar = (roa) obj;
        return nze.a(this.a, roaVar.a) && nze.a(this.b, roaVar.b) && nze.a(this.c, roaVar.c) && nze.a(this.d, roaVar.d) && nze.a(this.e, roaVar.e) && nze.a(this.f, roaVar.f) && nze.a(this.h, roaVar.h) && nze.a(this.n, roaVar.n) && nze.a(this.r, roaVar.r);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.l(parcel, 2, this.b);
        u2f.l(parcel, 3, this.c);
        u2f.l(parcel, 4, this.d);
        u2f.k(parcel, 5, this.e, i);
        u2f.l(parcel, 6, this.f);
        u2f.l(parcel, 7, this.h);
        u2f.l(parcel, 8, this.n);
        u2f.k(parcel, 9, this.r, i);
        u2f.s(parcel, r);
    }
}
