// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class m5e extends c4 {
    public static final Parcelable.Creator<m5e> CREATOR = new d2e((byte) 24);
    public final f7e a;
    public final int b;
    public final int c;
    public final int d;

    public m5e(f7e f7eVar, int i, int i2, int i3) {
        this.a = f7eVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(sj1 sj1Var) {
        f7e f7eVar = this.a;
        int i = this.b;
        if (i == 1) {
            sj1Var.a(f7eVar);
            return;
        }
        if (i == 2) {
            sj1Var.b(f7eVar);
            return;
        }
        if (i == 3) {
            sj1Var.c(f7eVar);
        } else {
            if (i == 4) {
                sj1Var.d(f7eVar);
                return;
            }
            Log.w("ChannelEventParcelable", "Unknown type: " + i);
        }
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        int i = this.b;
        String num = i != 1 ? i != 2 ? i != 3 ? i != 4 ? Integer.toString(i) : "OUTPUT_CLOSED" : "INPUT_CLOSED" : "CHANNEL_CLOSED" : "CHANNEL_OPENED";
        int i2 = this.c;
        String num2 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? Integer.toString(i2) : "CLOSE_REASON_LOCAL_CLOSE" : "CLOSE_REASON_REMOTE_CLOSE" : "CLOSE_REASON_DISCONNECTED" : "CLOSE_REASON_NORMAL";
        StringBuilder l = xyb.l("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        l.append(num2);
        l.append(", appErrorCode=");
        l.append(this.d);
        l.append("]");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        umf.s(parcel, r);
    }
}
