// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qod extends hid {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qod(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // hid
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                oef.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // hid
    public final void R(Status status, cc8 cc8Var) {
        switch (this.b) {
            case 0:
                int i = w80.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(l5e.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(cc8Var);
                    break;
                }
        }
    }

    @Override // hid
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                oef.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
