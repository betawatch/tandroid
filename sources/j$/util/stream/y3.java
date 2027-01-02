package j$.util.stream;

import java.util.function.LongBinaryOperator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class y3 extends x3 {
    public final /* synthetic */ LongBinaryOperator h;
    public final /* synthetic */ long i;

    public y3(f7 f7Var, LongBinaryOperator longBinaryOperator, long j) {
        this.h = longBinaryOperator;
        this.i = j;
    }

    @Override // j$.util.stream.x3
    public final s4 R() {
        return new q4(this.i, this.h);
    }
}
