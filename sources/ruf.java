// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ruf extends o9f {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ruf(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // o9f
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) arf.a(parcel, Status.CREATOR);
                    Location location = (Location) arf.a(parcel, Location.CREATOR);
                    arf.b(parcel);
                    h7h.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    qq6 qq6Var = (qq6) arf.a(parcel, qq6.CREATOR);
                    arf.b(parcel);
                    Status status2 = qq6Var.a;
                    pq6 pq6Var = new pq6();
                    pq6Var.a = qq6Var;
                    h7h.a(status2, pq6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
