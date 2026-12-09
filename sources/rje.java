// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rje extends c4 {
    public static final Parcelable.Creator<rje> CREATOR = new mce(19);
    public final b6f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public rje(b6f[] b6fVarArr, String str, boolean z, Account account) {
        this.a = b6fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rje) {
            rje rjeVar = (rje) obj;
            if (m4f.a(this.b, rjeVar.b) && m4f.a(Boolean.valueOf(this.c), Boolean.valueOf(rjeVar.c)) && m4f.a(this.d, rjeVar.d) && Arrays.equals(this.a, rjeVar.a)) {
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
        int r = r7f.r(parcel, 20293);
        r7f.o(parcel, 1, this.a, i);
        r7f.l(parcel, 2, this.b);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        r7f.k(parcel, 4, this.d, i);
        r7f.s(parcel, r);
    }
}
