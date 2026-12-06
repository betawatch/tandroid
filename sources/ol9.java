// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ol9 implements Parcelable {
    public static final Parcelable.Creator<ol9> CREATOR = new a27(18);
    public lp5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            lp5 lp5Var = this.a;
            if (lp5Var == null) {
                lp5Var = new nl9(this);
                this.a = lp5Var;
            }
            parcel.writeStrongBinder(lp5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
