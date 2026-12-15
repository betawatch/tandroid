// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b0e extends ved {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0e(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // ved
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) kwd.a(parcel, Status.CREATOR);
                    Location location = (Location) kwd.a(parcel, Location.CREATOR);
                    kwd.b(parcel);
                    fbf.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    jk6 jk6Var = (jk6) kwd.a(parcel, jk6.CREATOR);
                    kwd.b(parcel);
                    Status status2 = jk6Var.a;
                    ik6 ik6Var = new ik6();
                    ik6Var.a = jk6Var;
                    fbf.a(status2, ik6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
