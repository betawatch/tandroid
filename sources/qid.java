// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qid extends gcd {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qid(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // gcd
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                n8f.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // gcd
    public final void R(Status status, k88 k88Var) {
        switch (this.b) {
            case 0:
                int i = q80.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(kzd.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(k88Var);
                    break;
                }
        }
    }

    @Override // gcd
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                n8f.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
