// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fjd extends c4 {
    public static final Parcelable.Creator<fjd> CREATOR = new vgd((byte) 14);
    public final int a;
    public final Account b;
    public final int c;
    public final GoogleSignInAccount d;

    public fjd(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.a = i;
        this.b = account;
        this.c = i2;
        this.d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.k(parcel, 2, this.b, i);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q9f.k(parcel, 4, this.d, i);
        q9f.s(parcel, r);
    }
}
