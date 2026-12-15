// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dgd extends zfd {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ zfd n;
    public final /* synthetic */ oed r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgd(oed oedVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, zfd zfdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = zfdVar;
        this.r = oedVar;
    }

    @Override // zfd
    public final void b() {
        synchronized (this.r.f) {
            oed oedVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            oedVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new jgc(oedVar, taskCompletionSource, (byte) 7));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            oed.b(this.r, this.n);
        }
    }
}
