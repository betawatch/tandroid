// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class qob extends pc3 implements job {
    public job a;
    public long b;

    @Override // job
    public final int b(long j) {
        job jobVar = this.a;
        jobVar.getClass();
        return jobVar.b(j - this.b);
    }

    @Override // pc3, f21
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // job
    public final long d(int i) {
        job jobVar = this.a;
        jobVar.getClass();
        return jobVar.d(i) + this.b;
    }

    @Override // job
    public final List g(long j) {
        job jobVar = this.a;
        jobVar.getClass();
        return jobVar.g(j - this.b);
    }

    @Override // job
    public final int h() {
        job jobVar = this.a;
        jobVar.getClass();
        return jobVar.h();
    }
}
