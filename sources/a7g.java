// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class a7g extends w6g {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ w6g n;
    public final /* synthetic */ l5g r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7g(l5g l5gVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, w6g w6gVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = w6gVar;
        this.r = l5gVar;
    }

    @Override // w6g
    public final void b() {
        synchronized (this.r.f) {
            l5g l5gVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            l5gVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new ul9(l5gVar, taskCompletionSource, false, (byte) 16));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            l5g.b(this.r, this.n);
        }
    }
}
