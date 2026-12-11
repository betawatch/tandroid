// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class led extends hed {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ hed n;
    public final /* synthetic */ wcd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public led(wcd wcdVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, hed hedVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = hedVar;
        this.r = wcdVar;
    }

    @Override // hed
    public final void b() {
        synchronized (this.r.f) {
            wcd wcdVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            wcdVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new sxa(wcdVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            wcd.b(this.r, this.n);
        }
    }
}
