// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ogd extends kgd {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ kgd n;
    public final /* synthetic */ zed r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ogd(zed zedVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, kgd kgdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = kgdVar;
        this.r = zedVar;
    }

    @Override // kgd
    public final void b() {
        synchronized (this.r.f) {
            zed zedVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            zedVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new fza(zedVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            zed.b(this.r, this.n);
        }
    }
}
