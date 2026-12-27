// default package

import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;
import java.util.ArrayDeque;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lr9 extends xi0 {
    public final yg0 h;
    public final iud[] i;
    public int j;

    public lr9(Context context, boolean z) {
        super(2, z);
        try {
            yg0 yg0Var = new yg0(context, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_transformation_es2);
            this.h = yg0Var;
            float[] g = qkf.g();
            yg0Var.h("uTexTransformationMatrix", g);
            yg0Var.h("uTransformationMatrix", g);
            yg0Var.h("uRgbMatrix", g);
            yg0Var.f("aFramePosition", qkf.r());
            this.i = new iud[2];
        } catch (IOException | p95 e) {
            throw lie.a(e, -9223372036854775807L);
        }
    }

    @Override // xi0, m95
    public final void c(g95 g95Var, n95 n95Var, long j) {
        v2h.q(this.j < 2);
        super.c(g95Var, n95Var, j);
        int i = this.j;
        this.j = i + 1;
        ArrayDeque arrayDeque = this.a.b;
        n95 n95Var2 = arrayDeque.isEmpty() ? null : (n95) arrayDeque.getLast();
        n95Var2.getClass();
        this.i[i] = new iud(n95Var2, j);
    }

    @Override // xi0, m95
    public final void flush() {
        this.j = 0;
        super.flush();
    }

    @Override // xi0
    public final void h(int i, long j) {
        yg0 yg0Var = this.h;
        try {
            GLES20.glUseProgram(yg0Var.a);
            qkf.d();
            yg0Var.j(i, 0, "uTexSampler");
            yg0Var.b();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (p95 e) {
            throw lie.a(e, -9223372036854775807L);
        }
    }

    public final void j(long j) {
        int i = this.j;
        if (i >= 2) {
            iud[] iudVarArr = this.i;
            iud iudVar = iudVarArr[1];
            if (j >= iudVar.b) {
                iud iudVar2 = iudVarArr[0];
                iudVarArr[0] = iudVar;
                this.j = i - 1;
                super.d(iudVar2.a);
            }
        }
    }

    public final void k() {
        for (int i = 0; i < this.j; i++) {
            super.d(this.i[i].a);
        }
        this.j = 0;
    }

    @Override // m95
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
            } catch (p95 e) {
                throw new lie(e);
            }
        } catch (p95 e2) {
            throw new lie(e2);
        }
    }

    @Override // xi0, m95
    public final void d(n95 n95Var) {
    }
}
