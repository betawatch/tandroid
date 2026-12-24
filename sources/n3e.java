// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class n3e extends hid {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3e(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // hid
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) wzd.a(parcel, Status.CREATOR);
                    Location location = (Location) wzd.a(parcel, Location.CREATOR);
                    wzd.b(parcel);
                    nef.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    xk6 xk6Var = (xk6) wzd.a(parcel, xk6.CREATOR);
                    wzd.b(parcel);
                    Status status2 = xk6Var.a;
                    wk6 wk6Var = new wk6();
                    wk6Var.a = xk6Var;
                    nef.a(status2, wk6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
