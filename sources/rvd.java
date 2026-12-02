// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class rvd extends mad {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rvd(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // mad
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) bsd.a(parcel, Status.CREATOR);
                    Location location = (Location) bsd.a(parcel, Location.CREATOR);
                    bsd.b(parcel);
                    q6f.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    qh6 qh6Var = (qh6) bsd.a(parcel, qh6.CREATOR);
                    bsd.b(parcel);
                    Status status2 = qh6Var.a;
                    ph6 ph6Var = new ph6();
                    ph6Var.a = qh6Var;
                    q6f.a(status2, ph6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
