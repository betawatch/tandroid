// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class dl9 implements Parcelable {
    public static final Parcelable.Creator<dl9> CREATOR = new u17(18);
    public fp5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            fp5 fp5Var = this.a;
            if (fp5Var == null) {
                fp5Var = new cl9(this);
                this.a = fp5Var;
            }
            parcel.writeStrongBinder(fp5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
