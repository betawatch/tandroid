// default package

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class l8d extends c4 {
    public static final Parcelable.Creator<l8d> CREATOR = new rgd((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l8d(JSONObject jSONObject) {
        this(r0, jSONObject.optInt("width", 0), jSONObject.optInt("height", 0));
        Uri uri = Uri.EMPTY;
        if (jSONObject.has("url")) {
            try {
                uri = Uri.parse(jSONObject.getString("url"));
            } catch (JSONException unused) {
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof l8d)) {
            l8d l8dVar = (l8d) obj;
            if (h6f.a(this.b, l8dVar.b) && this.c == l8dVar.c && this.d == l8dVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        String uri = this.b.toString();
        StringBuilder n = zu2.n("Image ", this.c, "x", this.d, " ");
        n.append(uri);
        return n.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.k(parcel, 2, this.b, i);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        m9f.s(parcel, r);
    }

    public l8d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            gi6.j("url cannot be null");
            throw null;
        }
        if (i < 0 || i2 < 0) {
            gi6.j("width and height must not be negative");
            throw null;
        }
    }

    public l8d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
