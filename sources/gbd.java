// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class gbd extends cbd {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ cbd n;
    public final /* synthetic */ r9d r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gbd(r9d r9dVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, cbd cbdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = cbdVar;
        this.r = r9dVar;
    }

    @Override // cbd
    public final void b() {
        synchronized (this.r.f) {
            r9d r9dVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            r9dVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new xhb(r9dVar, taskCompletionSource, false, (byte) 8));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            r9d.b(this.r, this.n);
        }
    }
}
