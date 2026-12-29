// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qbg extends h5g {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qbg(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // h5g
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                o3i.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // h5g
    public final void R(Status status, fc8 fc8Var) {
        switch (this.b) {
            case 0:
                int i = p90.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(rsg.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(fc8Var);
                    break;
                }
        }
    }

    @Override // h5g
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                o3i.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
