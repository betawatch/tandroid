// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qle extends c4 {
    public static final Parcelable.Creator<qle> CREATOR = new lee(19);
    public final z7f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public qle(z7f[] z7fVarArr, String str, boolean z, Account account) {
        this.a = z7fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qle) {
            qle qleVar = (qle) obj;
            if (l6f.a(this.b, qleVar.b) && l6f.a(Boolean.valueOf(this.c), Boolean.valueOf(qleVar.c)) && l6f.a(this.d, qleVar.d) && Arrays.equals(this.a, qleVar.a)) {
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
        int r = q9f.r(parcel, 20293);
        q9f.o(parcel, 1, this.a, i);
        q9f.l(parcel, 2, this.b);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q9f.k(parcel, 4, this.d, i);
        q9f.s(parcel, r);
    }
}
