// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class b66 extends c4 {
    public static final Parcelable.Creator<b66> CREATOR = new ukd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final e53 d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b66() {
        this(false, r1.toString(), false, null);
        Locale locale = Locale.getDefault();
        Pattern pattern = qe1.a;
        StringBuilder sb = new StringBuilder(20);
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (!TextUtils.isEmpty(country)) {
            sb.append('-');
            sb.append(country);
        }
        String variant = locale.getVariant();
        if (!TextUtils.isEmpty(variant)) {
            sb.append('-');
            sb.append(variant);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b66)) {
            return false;
        }
        b66 b66Var = (b66) obj;
        return this.a == b66Var.a && qe1.d(this.b, b66Var.b) && this.c == b66Var.c && qe1.d(this.d, b66Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b, Boolean.valueOf(this.c), this.d});
    }

    public final String toString() {
        return "LaunchOptions(relaunchIfRunning=" + this.a + ", language=" + this.b + ", androidReceiverCompatible: " + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        v4f.l(parcel, 3, this.b);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        v4f.k(parcel, 5, this.d, i);
        v4f.s(parcel, r);
    }

    public b66(boolean z, String str, boolean z2, e53 e53Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = e53Var;
    }
}
