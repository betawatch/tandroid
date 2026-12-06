// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lxd extends gcd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lxd(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // gcd
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) vtd.a(parcel, Status.CREATOR);
                    Location location = (Location) vtd.a(parcel, Location.CREATOR);
                    vtd.b(parcel);
                    n8f.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    gi6 gi6Var = (gi6) vtd.a(parcel, gi6.CREATOR);
                    vtd.b(parcel);
                    Status status2 = gi6Var.a;
                    fi6 fi6Var = new fi6();
                    fi6Var.a = gi6Var;
                    n8f.a(status2, fi6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
