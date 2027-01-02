// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uu6 extends e4 {
    public final MediaInfo a;
    public final mv6 b;
    public final Boolean c;
    public final long d;
    public final double e;
    public final long[] f;
    public String h;
    public final JSONObject n;
    public final String r;
    public final String s;
    public final String w;
    public final String x;
    public final long y;
    public static final dg6 H = new dg6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<uu6> CREATOR = new qtg(9);

    public uu6(MediaInfo mediaInfo, mv6 mv6Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = mv6Var;
        this.c = bool;
        this.d = j;
        this.e = d;
        this.f = jArr;
        this.n = jSONObject;
        this.r = str;
        this.s = str2;
        this.w = str3;
        this.x = str4;
        this.y = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uu6)) {
            return false;
        }
        uu6 uu6Var = (uu6) obj;
        return ky5.a(this.n, uu6Var.n) && y5i.a(this.a, uu6Var.a) && y5i.a(this.b, uu6Var.b) && y5i.a(this.c, uu6Var.c) && this.d == uu6Var.d && this.e == uu6Var.e && Arrays.equals(this.f, uu6Var.f) && y5i.a(this.r, uu6Var.r) && y5i.a(this.s, uu6Var.s) && y5i.a(this.w, uu6Var.w) && y5i.a(this.x, uu6Var.x) && this.y == uu6Var.y;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Long.valueOf(this.d), Double.valueOf(this.e), this.f, String.valueOf(this.n), this.r, this.s, this.w, this.x, Long.valueOf(this.y)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.n;
        this.h = jSONObject == null ? null : jSONObject.toString();
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 2, this.a, i);
        c9i.k(parcel, 3, this.b, i);
        c9i.a(parcel, 4, this.c);
        c9i.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        c9i.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        c9i.j(parcel, 7, this.f);
        c9i.l(parcel, 8, this.h);
        c9i.l(parcel, 9, this.r);
        c9i.l(parcel, 10, this.s);
        c9i.l(parcel, 11, this.w);
        c9i.l(parcel, 12, this.x);
        c9i.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        c9i.s(parcel, r);
    }
}
