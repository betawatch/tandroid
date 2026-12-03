// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class d66 extends c4 {
    public static final Parcelable.Creator<d66> CREATOR = new ukd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final f53 d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d66() {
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
        if (!(obj instanceof d66)) {
            return false;
        }
        d66 d66Var = (d66) obj;
        return this.a == d66Var.a && re1.d(this.b, d66Var.b) && this.c == d66Var.c && re1.d(this.d, d66Var.d);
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

    public d66(boolean z, String str, boolean z2, f53 f53Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = f53Var;
    }
}
