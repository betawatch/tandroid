// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jae extends jpd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jae(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // jpd
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) t6e.a(parcel, Status.CREATOR);
                    Location location = (Location) t6e.a(parcel, Location.CREATOR);
                    t6e.b(parcel);
                    amf.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    qp6 qp6Var = (qp6) t6e.a(parcel, qp6.CREATOR);
                    t6e.b(parcel);
                    Status status2 = qp6Var.a;
                    pp6 pp6Var = new pp6();
                    pp6Var.a = qp6Var;
                    amf.a(status2, pp6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
