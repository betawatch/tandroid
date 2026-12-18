// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class crd extends yqd {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ yqd n;
    public final /* synthetic */ npd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crd(npd npdVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, yqd yqdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = yqdVar;
        this.r = npdVar;
    }

    @Override // yqd
    public final void b() {
        synchronized (this.r.f) {
            npd npdVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            npdVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new hsa(npdVar, taskCompletionSource, (byte) 11));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            npd.b(this.r, this.n);
        }
    }
}
