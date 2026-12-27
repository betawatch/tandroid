// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hbf extends dbf {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ dbf n;
    public final /* synthetic */ s9f r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hbf(s9f s9fVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, dbf dbfVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = dbfVar;
        this.r = s9fVar;
    }

    @Override // dbf
    public final void b() {
        synchronized (this.r.f) {
            s9f s9fVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            s9fVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new y4b(s9fVar, taskCompletionSource, (byte) 10));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            s9f.b(this.r, this.n);
        }
    }
}
