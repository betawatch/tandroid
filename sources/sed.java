// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sed extends oed {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ oed n;
    public final /* synthetic */ ddd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sed(ddd dddVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, oed oedVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = oedVar;
        this.r = dddVar;
    }

    @Override // oed
    public final void b() {
        synchronized (this.r.f) {
            ddd dddVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            dddVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new yxa(dddVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            ddd.b(this.r, this.n);
        }
    }
}
