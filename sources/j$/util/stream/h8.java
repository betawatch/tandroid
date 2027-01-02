package j$.util.stream;

import j$.util.function.Consumer$-CC;
import java.util.function.Consumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final /* synthetic */ class h8 implements p5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Consumer b;

    public /* synthetic */ h8(Consumer consumer, byte b) {
        this.a = b;
        this.b = consumer;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        byte b = this.a;
        Consumer consumer = this.b;
        switch (b) {
            case 0:
                ((b7) consumer).x(obj);
                break;
            default:
                consumer.x(obj);
                break;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.a) {
        }
        return Consumer$-CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.p5
    public final void end() {
        byte b = this.a;
    }

    @Override // j$.util.stream.p5
    public final void n(long j) {
        byte b = this.a;
    }

    @Override // j$.util.stream.p5
    public final boolean q() {
        byte b = this.a;
        return false;
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(int i) {
        switch (this.a) {
            case 0:
                x3.k();
                throw null;
            default:
                x3.k();
                throw null;
        }
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(long j) {
        switch (this.a) {
            case 0:
                x3.l();
                throw null;
            default:
                x3.l();
                throw null;
        }
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(double d) {
        switch (this.a) {
            case 0:
                x3.d();
                throw null;
            default:
                x3.d();
                throw null;
        }
    }

    private final void a(long j) {
    }

    private final void b(long j) {
    }

    private final void c() {
    }

    private final void d() {
    }
}
