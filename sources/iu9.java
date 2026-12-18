// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class iu9 implements Parcelable {
    public static final Parcelable.Creator<iu9> CREATOR = new k97(18);
    public gw5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            gw5 gw5Var = this.a;
            if (gw5Var == null) {
                gw5Var = new hu9(this);
                this.a = gw5Var;
            }
            parcel.writeStrongBinder(gw5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
