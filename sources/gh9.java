// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class gh9 implements Parcelable {
    public static final Parcelable.Creator<gh9> CREATOR = new jz6(18);
    public wm5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            wm5 wm5Var = this.a;
            if (wm5Var == null) {
                wm5Var = new fh9(this);
                this.a = wm5Var;
            }
            parcel.writeStrongBinder(wm5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
