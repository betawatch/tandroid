// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mgd extends igd {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ igd n;
    public final /* synthetic */ xed r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mgd(xed xedVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, igd igdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = igdVar;
        this.r = xedVar;
    }

    @Override // igd
    public final void b() {
        synchronized (this.r.f) {
            xed xedVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            xedVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new eza(xedVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            xed.b(this.r, this.n);
        }
    }
}
