// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jyd extends xrd {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jyd(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // xrd
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                nof.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // xrd
    public final void R(Status status, qi8 qi8Var) {
        switch (this.b) {
            case 0:
                int i = ha0.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(efe.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(qi8Var);
                    break;
                }
        }
    }

    @Override // xrd
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                nof.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
