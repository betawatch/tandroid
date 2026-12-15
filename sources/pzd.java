// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pzd extends ked {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pzd(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // ked
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) yvd.a(parcel, Status.CREATOR);
                    Location location = (Location) yvd.a(parcel, Location.CREATOR);
                    yvd.b(parcel);
                    taf.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    gk6 gk6Var = (gk6) yvd.a(parcel, gk6.CREATOR);
                    yvd.b(parcel);
                    Status status2 = gk6Var.a;
                    fk6 fk6Var = new fk6();
                    fk6Var.a = gk6Var;
                    taf.a(status2, fk6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
