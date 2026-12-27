// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gwf extends dbf {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gwf(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // dbf
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) psf.a(parcel, Status.CREATOR);
                    Location location = (Location) psf.a(parcel, Location.CREATOR);
                    psf.b(parcel);
                    t8h.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    sq6 sq6Var = (sq6) psf.a(parcel, sq6.CREATOR);
                    psf.b(parcel);
                    Status status2 = sq6Var.a;
                    rq6 rq6Var = new rq6();
                    rq6Var.a = sq6Var;
                    t8h.a(status2, rq6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
