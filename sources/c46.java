// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c46 extends c4 {
    public static final Parcelable.Creator<c46> CREATOR = new lhd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final m43 d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c46() {
        this(false, r1.toString(), false, null);
        Locale locale = Locale.getDefault();
        Pattern pattern = re1.a;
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
        if (!(obj instanceof c46)) {
            return false;
        }
        c46 c46Var = (c46) obj;
        return this.a == c46Var.a && re1.d(this.b, c46Var.b) && this.c == c46Var.c && re1.d(this.d, c46Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b, Boolean.valueOf(this.c), this.d});
    }

    public final String toString() {
        return "LaunchOptions(relaunchIfRunning=" + this.a + ", language=" + this.b + ", androidReceiverCompatible: " + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m1f.l(parcel, 3, this.b);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m1f.k(parcel, 5, this.d, i);
        m1f.s(parcel, r);
    }

    public c46(boolean z, String str, boolean z2, m43 m43Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = m43Var;
    }
}
