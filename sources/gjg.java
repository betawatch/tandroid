// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gjg extends xcg {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gjg(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // xcg
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                jci.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // xcg
    public final void R(Status status, p78 p78Var) {
        switch (this.b) {
            case 0:
                int i = k90.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(j0h.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(p78Var);
                    break;
                }
        }
    }

    @Override // xcg
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                jci.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
