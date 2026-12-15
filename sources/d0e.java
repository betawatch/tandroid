// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class d0e extends xed {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0e(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // xed
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) mwd.a(parcel, Status.CREATOR);
                    Location location = (Location) mwd.a(parcel, Location.CREATOR);
                    mwd.b(parcel);
                    hbf.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    lk6 lk6Var = (lk6) mwd.a(parcel, lk6.CREATOR);
                    mwd.b(parcel);
                    Status status2 = lk6Var.a;
                    kk6 kk6Var = new kk6();
                    kk6Var.a = lk6Var;
                    hbf.a(status2, kk6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
