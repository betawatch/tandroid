// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class d4e extends c4 {
    public static final Parcelable.Creator<d4e> CREATOR = new u0e((byte) 24);
    public final w5e a;
    public final int b;
    public final int c;
    public final int d;

    public d4e(w5e w5eVar, int i, int i2, int i3) {
        this.a = w5eVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(qj1 qj1Var) {
        w5e w5eVar = this.a;
        int i = this.b;
        if (i == 1) {
            qj1Var.a(w5eVar);
            return;
        }
        if (i == 2) {
            qj1Var.b(w5eVar);
            return;
        }
        if (i == 3) {
            qj1Var.c(w5eVar);
        } else {
            if (i == 4) {
                qj1Var.d(w5eVar);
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
        StringBuilder m = bxb.m("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        m.append(num2);
        m.append(", appErrorCode=");
        m.append(this.d);
        m.append("]");
        return m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 2, this.a, i);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        nlf.s(parcel, r);
    }
}
