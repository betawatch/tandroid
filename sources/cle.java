// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cle extends c4 {
    public static final Parcelable.Creator<cle> CREATOR = new xde(19);
    public final l7f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public cle(l7f[] l7fVarArr, String str, boolean z, Account account) {
        this.a = l7fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cle) {
            cle cleVar = (cle) obj;
            if (x5f.a(this.b, cleVar.b) && x5f.a(Boolean.valueOf(this.c), Boolean.valueOf(cleVar.c)) && x5f.a(this.d, cleVar.d) && Arrays.equals(this.a, cleVar.a)) {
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
        int r = c9f.r(parcel, 20293);
        c9f.o(parcel, 1, this.a, i);
        c9f.l(parcel, 2, this.b);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9f.k(parcel, 4, this.d, i);
        c9f.s(parcel, r);
    }
}
