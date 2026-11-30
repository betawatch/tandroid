// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bdd extends r6d {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bdd(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // r6d
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                u2f.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // r6d
    public final void R(Status status, s38 s38Var) {
        switch (this.b) {
            case 0:
                int i = n70.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(ptd.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(s38Var);
                    break;
                }
        }
    }

    @Override // r6d
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                u2f.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
