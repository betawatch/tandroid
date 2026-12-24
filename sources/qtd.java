// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qtd extends mtd {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ mtd n;
    public final /* synthetic */ bsd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qtd(bsd bsdVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, mtd mtdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = mtdVar;
        this.r = bsdVar;
    }

    @Override // mtd
    public final void b() {
        synchronized (this.r.f) {
            bsd bsdVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            bsdVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new e6b(bsdVar, taskCompletionSource, (byte) 10));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            bsd.b(this.r, this.n);
        }
    }
}
