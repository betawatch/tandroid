// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ecd extends acd {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ acd n;
    public final /* synthetic */ pad r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ecd(pad padVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, acd acdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = acdVar;
        this.r = padVar;
    }

    @Override // acd
    public final void b() {
        synchronized (this.r.f) {
            pad padVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            padVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new ipb(padVar, taskCompletionSource, false, (byte) 6));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            pad.b(this.r, this.n);
        }
    }
}
