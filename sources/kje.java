// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kje extends c4 {
    public static final Parcelable.Creator<kje> CREATOR = new fce(19);
    public final s5f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public kje(s5f[] s5fVarArr, String str, boolean z, Account account) {
        this.a = s5fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kje) {
            kje kjeVar = (kje) obj;
            if (d4f.a(this.b, kjeVar.b) && d4f.a(Boolean.valueOf(this.c), Boolean.valueOf(kjeVar.c)) && d4f.a(this.d, kjeVar.d) && Arrays.equals(this.a, kjeVar.a)) {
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
        int r = i7f.r(parcel, 20293);
        i7f.o(parcel, 1, this.a, i);
        i7f.l(parcel, 2, this.b);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        i7f.k(parcel, 4, this.d, i);
        i7f.s(parcel, r);
    }
}
