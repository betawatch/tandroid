// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class eyd extends zcd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eyd(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // zcd
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) nud.a(parcel, Status.CREATOR);
                    Location location = (Location) nud.a(parcel, Location.CREATOR);
                    nud.b(parcel);
                    i9f.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    lj6 lj6Var = (lj6) nud.a(parcel, lj6.CREATOR);
                    nud.b(parcel);
                    Status status2 = lj6Var.a;
                    kj6 kj6Var = new kj6();
                    kj6Var.a = lj6Var;
                    i9f.a(status2, kj6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
