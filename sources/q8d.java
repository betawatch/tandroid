// default package

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class q8d extends c4 {
    public static final Parcelable.Creator<q8d> CREATOR = new vgd((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q8d(JSONObject jSONObject) {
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
        if (obj != null && (obj instanceof q8d)) {
            q8d q8dVar = (q8d) obj;
            if (l6f.a(this.b, q8dVar.b) && this.c == q8dVar.c && this.d == q8dVar.d) {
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
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.k(parcel, 2, this.b, i);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q9f.s(parcel, r);
    }

    public q8d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            ji6.j("url cannot be null");
            throw null;
        }
        if (i < 0 || i2 < 0) {
            ji6.j("width and height must not be negative");
            throw null;
        }
    }

    public q8d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
