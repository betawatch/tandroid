// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class meg extends ieg {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ ieg n;
    public final /* synthetic */ xcg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public meg(xcg xcgVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, ieg iegVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = iegVar;
        this.r = xcgVar;
    }

    @Override // ieg
    public final void b() {
        synchronized (this.r.f) {
            xcg xcgVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            xcgVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new lq8(xcgVar, taskCompletionSource, (byte) 25));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            xcg.b(this.r, this.n);
        }
    }
}
