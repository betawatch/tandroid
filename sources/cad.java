// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cad extends y9d {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ y9d n;
    public final /* synthetic */ n8d r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cad(n8d n8dVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, y9d y9dVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = y9dVar;
        this.r = n8dVar;
    }

    @Override // y9d
    public final void b() {
        synchronized (this.r.f) {
            n8d n8dVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            n8dVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new gbb(n8dVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            n8d.b(this.r, this.n);
        }
    }
}
