// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qgd extends mgd {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ mgd n;
    public final /* synthetic */ bfd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qgd(bfd bfdVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, mgd mgdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = mgdVar;
        this.r = bfdVar;
    }

    @Override // mgd
    public final void b() {
        synchronized (this.r.f) {
            bfd bfdVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            bfdVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new hza(bfdVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            bfd.b(this.r, this.n);
        }
    }
}
