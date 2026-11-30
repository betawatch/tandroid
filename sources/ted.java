// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ted extends j8d {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ted(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // j8d
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                n4f.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // j8d
    public final void R(Status status, z48 z48Var) {
        switch (this.b) {
            case 0:
                int i = n70.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(nvd.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(z48Var);
                    break;
                }
        }
    }

    @Override // j8d
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                n4f.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
