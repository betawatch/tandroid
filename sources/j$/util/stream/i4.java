package j$.util.stream;

import j$.util.Optional;
import j$.util.function.Consumer$-CC;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class i4 implements s4 {
    public boolean a;
    public Object b;
    public final /* synthetic */ BinaryOperator c;

    public i4(BinaryOperator binaryOperator) {
        this.c = binaryOperator;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        if (!this.a) {
            this.b = this.c.apply(this.b, obj);
        } else {
            this.a = false;
            this.b = obj;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.a ? Optional.empty() : Optional.of(this.b);
    }

    @Override // j$.util.stream.p5
    public final void n(long j) {
        this.a = true;
        this.b = null;
    }

    @Override // j$.util.stream.p5
    public final boolean q() {
        return false;
    }

    @Override // j$.util.stream.s4
    public final void w(s4 s4Var) {
        i4 i4Var = (i4) s4Var;
        if (i4Var.a) {
            return;
        }
        x(i4Var.b);
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(int i) {
        x3.k();
        throw null;
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(long j) {
        x3.l();
        throw null;
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(double d) {
        x3.d();
        throw null;
    }

    @Override // j$.util.stream.p5
    public final void end() {
    }
}
