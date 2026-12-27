// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c67 extends c4 {
    public final MediaInfo a;
    public final t67 b;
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
    public static final jr6 H = new jr6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<c67> CREATOR = new rqf(9);

    public c67(MediaInfo mediaInfo, t67 t67Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = t67Var;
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
        if (!(obj instanceof c67)) {
            return false;
        }
        c67 c67Var = (c67) obj;
        return r96.a(this.n, c67Var.n) && m1h.a(this.a, c67Var.a) && m1h.a(this.b, c67Var.b) && m1h.a(this.c, c67Var.c) && this.d == c67Var.d && this.e == c67Var.e && Arrays.equals(this.f, c67Var.f) && m1h.a(this.r, c67Var.r) && m1h.a(this.s, c67Var.s) && m1h.a(this.w, c67Var.w) && m1h.a(this.x, c67Var.x) && this.y == c67Var.y;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Long.valueOf(this.d), Double.valueOf(this.e), this.f, String.valueOf(this.n), this.r, this.s, this.w, this.x, Long.valueOf(this.y)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.n;
        this.h = jSONObject == null ? null : jSONObject.toString();
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 2, this.a, i);
        s4h.k(parcel, 3, this.b, i);
        s4h.a(parcel, 4, this.c);
        s4h.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        s4h.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        s4h.j(parcel, 7, this.f);
        s4h.l(parcel, 8, this.h);
        s4h.l(parcel, 9, this.r);
        s4h.l(parcel, 10, this.s);
        s4h.l(parcel, 11, this.w);
        s4h.l(parcel, 12, this.x);
        s4h.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        s4h.s(parcel, r);
    }
}
