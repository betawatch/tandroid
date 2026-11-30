// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cfe extends c4 {
    public static final Parcelable.Creator<cfe> CREATOR = new w7e(19);
    public final m1f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public cfe(m1f[] m1fVarArr, String str, boolean z, Account account) {
        this.a = m1fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cfe) {
            cfe cfeVar = (cfe) obj;
            if (nze.a(this.b, cfeVar.b) && nze.a(Boolean.valueOf(this.c), Boolean.valueOf(cfeVar.c)) && nze.a(this.d, cfeVar.d) && Arrays.equals(this.a, cfeVar.a)) {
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
        int r = u2f.r(parcel, 20293);
        u2f.o(parcel, 1, this.a, i);
        u2f.l(parcel, 2, this.b);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u2f.k(parcel, 4, this.d, i);
        u2f.s(parcel, r);
    }
}
