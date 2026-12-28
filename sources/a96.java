// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class a96 extends c4 {
    public static final Parcelable.Creator<a96> CREATOR = new sbg((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final c53 d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a96() {
        this(false, r1.toString(), false, null);
        Locale locale = Locale.getDefault();
        Pattern pattern = gf1.a;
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
        if (!(obj instanceof a96)) {
            return false;
        }
        a96 a96Var = (a96) obj;
        return this.a == a96Var.a && gf1.d(this.b, a96Var.b) && this.c == a96Var.c && gf1.d(this.d, a96Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b, Boolean.valueOf(this.c), this.d});
    }

    public final String toString() {
        return "LaunchOptions(relaunchIfRunning=" + this.a + ", language=" + this.b + ", androidReceiverCompatible: " + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        wwh.l(parcel, 3, this.b);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        wwh.k(parcel, 5, this.d, i);
        wwh.s(parcel, r);
    }

    public a96(boolean z, String str, boolean z2, c53 c53Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = c53Var;
    }
}
