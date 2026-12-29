// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hqg extends h5g {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hqg(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // h5g
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) rmg.a(parcel, Status.CREATOR);
                    Location location = (Location) rmg.a(parcel, Location.CREATOR);
                    rmg.b(parcel);
                    o3i.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    gl6 gl6Var = (gl6) rmg.a(parcel, gl6.CREATOR);
                    rmg.b(parcel);
                    Status status2 = gl6Var.a;
                    fl6 fl6Var = new fl6();
                    fl6Var.a = gl6Var;
                    o3i.a(status2, fl6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
