package j$.util.stream;

import j$.util.Spliterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class m extends l5 {
    public final /* synthetic */ byte b = 2;
    public boolean c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o8 o8Var, p5 p5Var) {
        super(p5Var);
        this.d = o8Var;
        this.c = true;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        byte b = this.b;
        p5 p5Var = this.a;
        switch (b) {
            case 0:
                if (obj == null) {
                    if (this.c) {
                        return;
                    }
                    this.c = true;
                    this.d = null;
                    p5Var.x((p5) null);
                    return;
                }
                Object obj2 = this.d;
                if (obj2 == null || !obj.equals(obj2)) {
                    this.d = obj;
                    p5Var.x((p5) obj);
                    return;
                }
                return;
            case 1:
                Stream stream = (Stream) ((j$.time.v) ((s) this.d).m).apply((j$.time.v) obj);
                if (stream != null) {
                    try {
                        if (this.c) {
                            Spliterator spliterator = ((Stream) stream.sequential()).spliterator();
                            while (!p5Var.q() && spliterator.tryAdvance(p5Var)) {
                            }
                        } else {
                            ((Stream) stream.sequential()).forEach(p5Var);
                        }
                    } catch (Throwable th) {
                        try {
                            stream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (stream != null) {
                    stream.close();
                    return;
                }
                return;
            default:
                if (this.c) {
                    boolean test = ((o8) this.d).m.test(obj);
                    this.c = test;
                    if (test) {
                        p5Var.x((p5) obj);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final void end() {
        switch (this.b) {
            case 0:
                this.c = false;
                this.d = null;
                this.a.end();
                break;
            default:
                super.end();
                break;
        }
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final void n(long j) {
        switch (this.b) {
            case 0:
                this.c = false;
                this.d = null;
                this.a.n(-1L);
                break;
            case 1:
                this.a.n(-1L);
                break;
            default:
                this.a.n(-1L);
                break;
        }
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final boolean q() {
        switch (this.b) {
            case 1:
                this.c = true;
                return this.a.q();
            case 2:
                return !this.c || this.a.q();
            default:
                return super.q();
        }
    }

    public /* synthetic */ m(p5 p5Var) {
        super(p5Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(s sVar, p5 p5Var) {
        super(p5Var);
        this.d = sVar;
    }
}
