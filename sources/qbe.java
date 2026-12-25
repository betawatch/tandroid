// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qbe extends oqd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qbe(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // oqd
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) z7e.a(parcel, Status.CREATOR);
                    Location location = (Location) z7e.a(parcel, Location.CREATOR);
                    z7e.b(parcel);
                    fnf.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    wq6 wq6Var = (wq6) z7e.a(parcel, wq6.CREATOR);
                    z7e.b(parcel);
                    Status status2 = wq6Var.a;
                    vq6 vq6Var = new vq6();
                    vq6Var.a = wq6Var;
                    fnf.a(status2, vq6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
