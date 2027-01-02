// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oxg extends tcg {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oxg(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // tcg
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) ztg.a(parcel, Status.CREATOR);
                    Location location = (Location) ztg.a(parcel, Location.CREATOR);
                    ztg.b(parcel);
                    tdi.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    kf6 kf6Var = (kf6) ztg.a(parcel, kf6.CREATOR);
                    ztg.b(parcel);
                    Status status2 = kf6Var.a;
                    jf6 jf6Var = new jf6();
                    jf6Var.a = kf6Var;
                    tdi.a(status2, jf6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
