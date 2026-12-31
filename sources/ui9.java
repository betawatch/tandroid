// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ui9 implements Parcelable {
    public static final Parcelable.Creator<ui9> CREATOR = new a17(18);
    public lo5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            lo5 lo5Var = this.a;
            if (lo5Var == null) {
                lo5Var = new ti9(this);
                this.a = lo5Var;
            }
            parcel.writeStrongBinder(lo5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
