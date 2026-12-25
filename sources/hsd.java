// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hsd extends dsd {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ dsd n;
    public final /* synthetic */ sqd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hsd(sqd sqdVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, dsd dsdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = dsdVar;
        this.r = sqdVar;
    }

    @Override // dsd
    public final void b() {
        synchronized (this.r.f) {
            sqd sqdVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            sqdVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new f5b(sqdVar, taskCompletionSource, (byte) 10));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            sqd.b(this.r, this.n);
        }
    }
}
