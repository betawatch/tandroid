// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qeg extends meg {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ meg n;
    public final /* synthetic */ bdg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qeg(bdg bdgVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, meg megVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = megVar;
        this.r = bdgVar;
    }

    @Override // meg
    public final void b() {
        synchronized (this.r.f) {
            bdg bdgVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            bdgVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new xc9(bdgVar, taskCompletionSource, (byte) 23));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            bdg.b(this.r, this.n);
        }
    }
}
