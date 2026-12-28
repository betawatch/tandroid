// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g3g extends c3g {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ c3g n;
    public final /* synthetic */ r1g r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3g(r1g r1gVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, c3g c3gVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = c3gVar;
        this.r = r1gVar;
    }

    @Override // c3g
    public final void b() {
        synchronized (this.r.f) {
            r1g r1gVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            r1gVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new ck9(r1gVar, taskCompletionSource, false, (byte) 16));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            r1g.b(this.r, this.n);
        }
    }
}
