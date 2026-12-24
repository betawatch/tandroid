// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class akd extends wjd {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ wjd n;
    public final /* synthetic */ lid r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akd(lid lidVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, wjd wjdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = wjdVar;
        this.r = lidVar;
    }

    @Override // wjd
    public final void b() {
        synchronized (this.r.f) {
            lid lidVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            lidVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new awb(lidVar, taskCompletionSource, false, (byte) 6));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            lid.b(this.r, this.n);
        }
    }
}
