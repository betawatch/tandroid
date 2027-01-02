// default package

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tia extends e4 {
    public static final Parcelable.Creator<tia> CREATOR = new reg((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final jz8 r;

    public tia(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, jz8 jz8Var) {
        c7i.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = jz8Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tia)) {
            return false;
        }
        tia tiaVar = (tia) obj;
        return y5i.a(this.a, tiaVar.a) && y5i.a(this.b, tiaVar.b) && y5i.a(this.c, tiaVar.c) && y5i.a(this.d, tiaVar.d) && y5i.a(this.e, tiaVar.e) && y5i.a(this.f, tiaVar.f) && y5i.a(this.h, tiaVar.h) && y5i.a(this.n, tiaVar.n) && y5i.a(this.r, tiaVar.r);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.l(parcel, 2, this.b);
        c9i.l(parcel, 3, this.c);
        c9i.l(parcel, 4, this.d);
        c9i.k(parcel, 5, this.e, i);
        c9i.l(parcel, 6, this.f);
        c9i.l(parcel, 7, this.h);
        c9i.l(parcel, 8, this.n);
        c9i.k(parcel, 9, this.r, i);
        c9i.s(parcel, r);
    }
}
