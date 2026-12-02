// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class hj9 implements Parcelable {
    public static final Parcelable.Creator<hj9> CREATOR = new p07(18);
    public co5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            co5 co5Var = this.a;
            if (co5Var == null) {
                co5Var = new gj9(this);
                this.a = co5Var;
            }
            parcel.writeStrongBinder(co5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
