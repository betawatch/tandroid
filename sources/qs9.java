// default package

import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;
import java.util.ArrayDeque;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qs9 extends aj0 {
    public final bh0 h;
    public final rcc[] i;
    public int j;

    public qs9(Context context, boolean z) {
        super(2, z);
        try {
            bh0 bh0Var = new bh0(context, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_transformation_es2);
            this.h = bh0Var;
            float[] g = q2e.g();
            bh0Var.h("uTexTransformationMatrix", g);
            bh0Var.h("uTransformationMatrix", g);
            bh0Var.h("uRgbMatrix", g);
            bh0Var.f("aFramePosition", q2e.r());
            this.i = new rcc[2];
        } catch (IOException | w95 e) {
            throw v0d.a(e, -9223372036854775807L);
        }
    }

    @Override // aj0, t95
    public final void c(n95 n95Var, u95 u95Var, long j) {
        alf.q(this.j < 2);
        super.c(n95Var, u95Var, j);
        int i = this.j;
        this.j = i + 1;
        ArrayDeque arrayDeque = this.a.b;
        u95 u95Var2 = arrayDeque.isEmpty() ? null : (u95) arrayDeque.getLast();
        u95Var2.getClass();
        this.i[i] = new rcc(u95Var2, j);
    }

    @Override // aj0, t95
    public final void flush() {
        this.j = 0;
        super.flush();
    }

    @Override // aj0
    public final void h(int i, long j) {
        bh0 bh0Var = this.h;
        try {
            GLES20.glUseProgram(bh0Var.a);
            q2e.d();
            bh0Var.j(i, 0, "uTexSampler");
            bh0Var.b();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (w95 e) {
            throw v0d.a(e, -9223372036854775807L);
        }
    }

    public final void j(long j) {
        int i = this.j;
        if (i >= 2) {
            rcc[] rccVarArr = this.i;
            rcc rccVar = rccVarArr[1];
            if (j >= rccVar.b) {
                rcc rccVar2 = rccVarArr[0];
                rccVarArr[0] = rccVar;
                this.j = i - 1;
                super.d(rccVar2.a);
            }
        }
    }

    public final void k() {
        for (int i = 0; i < this.j; i++) {
            super.d(this.i[i].a);
        }
        this.j = 0;
    }

    @Override // t95
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
            } catch (w95 e) {
                throw new v0d(e);
            }
        } catch (w95 e2) {
            throw new v0d(e2);
        }
    }

    @Override // aj0, t95
    public final void d(u95 u95Var) {
    }
}
