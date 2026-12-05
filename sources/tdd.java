// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tdd extends pdd {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ pdd n;
    public final /* synthetic */ ecd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tdd(ecd ecdVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, pdd pddVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = pddVar;
        this.r = ecdVar;
    }

    @Override // pdd
    public final void b() {
        synchronized (this.r.f) {
            ecd ecdVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            ecdVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new wqb(ecdVar, taskCompletionSource, false, (byte) 6));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            ecd.b(this.r, this.n);
        }
    }
}
