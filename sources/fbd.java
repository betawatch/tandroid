// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fbd extends bbd {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ bbd n;
    public final /* synthetic */ q9d r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fbd(q9d q9dVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, bbd bbdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = bbdVar;
        this.r = q9dVar;
    }

    @Override // bbd
    public final void b() {
        synchronized (this.r.f) {
            q9d q9dVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            q9dVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new whb(q9dVar, taskCompletionSource, false, (byte) 8));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            q9d.b(this.r, this.n);
        }
    }
}
