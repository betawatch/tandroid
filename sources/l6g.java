// default package

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l6g extends e4 {
    public static final Parcelable.Creator<l6g> CREATOR = new reg((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l6g(JSONObject jSONObject) {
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
        if (obj != null && (obj instanceof l6g)) {
            l6g l6gVar = (l6g) obj;
            if (y5i.a(this.b, l6gVar.b) && this.c == l6gVar.c && this.d == l6gVar.d) {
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
        StringBuilder p = sr2.p("Image ", this.c, "x", this.d, " ");
        p.append(uri);
        return p.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9i.k(parcel, 2, this.b, i);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9i.s(parcel, r);
    }

    public l6g(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            ld6.l("url cannot be null");
            throw null;
        }
        if (i < 0 || i2 < 0) {
            ld6.l("width and height must not be negative");
            throw null;
        }
    }

    public l6g(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
