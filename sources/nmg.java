// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nmg extends n1g {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nmg(TaskCompletionSource taskCompletionSource, byte b) {
        super("com.google.android.gms.location.internal.ILocationStatusCallback", (byte) 8);
        this.b = b;
        switch (b) {
            case 1:
                this.c = taskCompletionSource;
                super("com.google.android.gms.location.internal.ISettingsCallbacks", (byte) 8);
                break;
            default:
                this.c = taskCompletionSource;
                break;
        }
    }

    @Override // n1g
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) xig.a(parcel, Status.CREATOR);
                    Location location = (Location) xig.a(parcel, Location.CREATOR);
                    xig.b(parcel);
                    wzh.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    lk6 lk6Var = (lk6) xig.a(parcel, lk6.CREATOR);
                    xig.b(parcel);
                    Status status2 = lk6Var.a;
                    kk6 kk6Var = new kk6();
                    kk6Var.a = lk6Var;
                    wzh.a(status2, kk6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
