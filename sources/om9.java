// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class om9 implements Parcelable {
    public static final Parcelable.Creator<om9> CREATOR = new r37(18);
    public pr5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            pr5 pr5Var = this.a;
            if (pr5Var == null) {
                pr5Var = new nm9(this);
                this.a = pr5Var;
            }
            parcel.writeStrongBinder(pr5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
