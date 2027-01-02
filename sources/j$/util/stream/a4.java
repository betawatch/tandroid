package j$.util.stream;

import java.util.function.BinaryOperator;
import java.util.function.DoubleBinaryOperator;
import java.util.function.IntBinaryOperator;
import java.util.function.LongBinaryOperator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class a4 extends x3 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    public /* synthetic */ a4(f7 f7Var, Object obj, byte b) {
        this.h = b;
        this.i = obj;
    }

    @Override // j$.util.stream.x3
    public final s4 R() {
        switch (this.h) {
            case 0:
                return new r4((LongBinaryOperator) this.i);
            case 1:
                return new d4((DoubleBinaryOperator) this.i);
            case 2:
                return new i4((BinaryOperator) this.i);
            default:
                return new o4((IntBinaryOperator) this.i);
        }
    }
}
