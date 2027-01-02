// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o36 extends e4 {
    public static final Parcelable.Creator<o36> CREATOR = new wmg((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final l23 d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o36() {
        this(false, r1.toString(), false, null);
        Locale locale = Locale.getDefault();
        Pattern pattern = me1.a;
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
        if (!(obj instanceof o36)) {
            return false;
        }
        o36 o36Var = (o36) obj;
        return this.a == o36Var.a && me1.d(this.b, o36Var.b) && this.c == o36Var.c && me1.d(this.d, o36Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b, Boolean.valueOf(this.c), this.d});
    }

    public final String toString() {
        return "LaunchOptions(relaunchIfRunning=" + this.a + ", language=" + this.b + ", androidReceiverCompatible: " + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        c9i.l(parcel, 3, this.b);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9i.k(parcel, 5, this.d, i);
        c9i.s(parcel, r);
    }

    public o36(boolean z, String str, boolean z2, l23 l23Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = l23Var;
    }
}
