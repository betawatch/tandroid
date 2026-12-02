// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class fcd extends bcd {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ bcd n;
    public final /* synthetic */ qad r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcd(qad qadVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, bcd bcdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = bcdVar;
        this.r = qadVar;
    }

    @Override // bcd
    public final void b() {
        synchronized (this.r.f) {
            qad qadVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            qadVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new jpb(qadVar, taskCompletionSource, false, (byte) 6));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            qad.b(this.r, this.n);
        }
    }
}
