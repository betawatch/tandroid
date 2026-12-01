// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ege extends c4 {
    public static final Parcelable.Creator<ege> CREATOR = new z8e(19);
    public final o2f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public ege(o2f[] o2fVarArr, String str, boolean z, Account account) {
        this.a = o2fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ege) {
            ege egeVar = (ege) obj;
            if (r0f.a(this.b, egeVar.b) && r0f.a(Boolean.valueOf(this.c), Boolean.valueOf(egeVar.c)) && r0f.a(this.d, egeVar.d) && Arrays.equals(this.a, egeVar.a)) {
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
        int r = x3f.r(parcel, 20293);
        x3f.o(parcel, 1, this.a, i);
        x3f.l(parcel, 2, this.b);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        x3f.k(parcel, 4, this.d, i);
        x3f.s(parcel, r);
    }
}
