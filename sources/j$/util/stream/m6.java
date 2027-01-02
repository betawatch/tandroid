package j$.util.stream;

import j$.util.Collection;
import j$.util.List;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class m6 extends e6 {
    public ArrayList d;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        this.d.add(obj);
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final void end() {
        List.-EL.sort(this.d, this.b);
        long size = this.d.size();
        p5 p5Var = this.a;
        p5Var.n(size);
        boolean z = this.c;
        ArrayList arrayList = this.d;
        if (z) {
            int size2 = arrayList.size();
            int i = 0;
            while (i < size2) {
                Object obj = arrayList.get(i);
                i++;
                if (p5Var.q()) {
                    break;
                } else {
                    p5Var.x((p5) obj);
                }
            }
        } else {
            Objects.requireNonNull(p5Var);
            Collection.-EL.a(arrayList, new j$.time.v((byte) 8, p5Var));
        }
        p5Var.end();
        this.d = null;
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final void n(long j) {
        if (j < 2147483639) {
            this.d = j >= 0 ? new ArrayList((int) j) : new ArrayList();
        } else {
            j$.time.g.c("Stream size exceeds max array size");
        }
    }
}
