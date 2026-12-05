// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gxd extends acd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gxd(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // acd
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) qtd.a(parcel, Status.CREATOR);
                    Location location = (Location) qtd.a(parcel, Location.CREATOR);
                    qtd.b(parcel);
                    i8f.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    bi6 bi6Var = (bi6) qtd.a(parcel, bi6.CREATOR);
                    qtd.b(parcel);
                    Status status2 = bi6Var.a;
                    ai6 ai6Var = new ai6();
                    ai6Var.a = bi6Var;
                    i8f.a(status2, ai6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
