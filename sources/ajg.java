// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ajg extends tcg {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ajg(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // tcg
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                tdi.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // tcg
    public final void R(Status status, a58 a58Var) {
        switch (this.b) {
            case 0:
                int i = j90.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(c0h.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(a58Var);
                    break;
                }
        }
    }

    @Override // tcg
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                tdi.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
