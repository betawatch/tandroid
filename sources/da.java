// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class da extends e4 {
    public static final Parcelable.Creator<da> CREATOR = new wmg((byte) 19);
    public final long a;
    public final String b;
    public final long c;
    public final boolean d;
    public final String[] e;
    public final boolean f;
    public final boolean h;

    public da(long j, String str, long j2, boolean z, String[] strArr, boolean z2, boolean z3) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = z;
        this.e = strArr;
        this.f = z2;
        this.h = z3;
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.b);
            long j = this.a;
            Pattern pattern = me1.a;
            jSONObject.put("position", j / 1000.0d);
            jSONObject.put("isWatched", this.d);
            jSONObject.put("isEmbedded", this.f);
            jSONObject.put("duration", this.c / 1000.0d);
            jSONObject.put("expanded", this.h);
            String[] strArr = this.e;
            if (strArr != null) {
                JSONArray jSONArray = new JSONArray();
                for (String str : strArr) {
                    jSONArray.put(str);
                }
                jSONObject.put("breakClipIds", jSONArray);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof da)) {
            return false;
        }
        da daVar = (da) obj;
        return me1.d(this.b, daVar.b) && this.a == daVar.a && this.c == daVar.c && this.d == daVar.d && Arrays.equals(this.e, daVar.e) && this.f == daVar.f && this.h == daVar.h;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        c9i.l(parcel, 3, this.b);
        c9i.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9i.m(parcel, 6, this.e);
        c9i.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        c9i.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        c9i.s(parcel, r);
    }
}
