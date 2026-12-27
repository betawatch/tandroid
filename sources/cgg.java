// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cgg extends c4 {
    public static final Parcelable.Creator<cgg> CREATOR = new y8g(19);
    public final k2h[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public cgg(k2h[] k2hVarArr, String str, boolean z, Account account) {
        this.a = k2hVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cgg) {
            cgg cggVar = (cgg) obj;
            if (m1h.a(this.b, cggVar.b) && m1h.a(Boolean.valueOf(this.c), Boolean.valueOf(cggVar.c)) && m1h.a(this.d, cggVar.d) && Arrays.equals(this.a, cggVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Boolean.valueOf(this.c), this.d, Integer.valueOf(Arrays.hashCode(this.a))});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.o(parcel, 1, this.a, i);
        s4h.l(parcel, 2, this.b);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        s4h.k(parcel, 4, this.d, i);
        s4h.s(parcel, r);
    }
}
