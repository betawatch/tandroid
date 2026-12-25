// default package

import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;
import java.util.ArrayDeque;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qr9 extends aj0 {
    public final bh0 h;
    public final gbc[] i;
    public int j;

    public qr9(Context context, boolean z) {
        super(2, z);
        try {
            bh0 bh0Var = new bh0(context, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_transformation_es2);
            this.h = bh0Var;
            float[] g = i1e.g();
            bh0Var.h("uTexTransformationMatrix", g);
            bh0Var.h("uTransformationMatrix", g);
            bh0Var.h("uRgbMatrix", g);
            bh0Var.f("aFramePosition", i1e.r());
            this.i = new gbc[2];
        } catch (IOException | u95 e) {
            throw jzc.a(e, -9223372036854775807L);
        }
    }

    @Override // aj0, r95
    public final void c(l95 l95Var, s95 s95Var, long j) {
        tjf.q(this.j < 2);
        super.c(l95Var, s95Var, j);
        int i = this.j;
        this.j = i + 1;
        ArrayDeque arrayDeque = this.a.b;
        s95 s95Var2 = arrayDeque.isEmpty() ? null : (s95) arrayDeque.getLast();
        s95Var2.getClass();
        this.i[i] = new gbc(s95Var2, j);
    }

    @Override // aj0, r95
    public final void flush() {
        this.j = 0;
        super.flush();
    }

    @Override // aj0
    public final void h(int i, long j) {
        bh0 bh0Var = this.h;
        try {
            GLES20.glUseProgram(bh0Var.a);
            i1e.d();
            bh0Var.j(i, 0, "uTexSampler");
            bh0Var.b();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (u95 e) {
            throw jzc.a(e, -9223372036854775807L);
        }
    }

    public final void j(long j) {
        int i = this.j;
        if (i >= 2) {
            gbc[] gbcVarArr = this.i;
            gbc gbcVar = gbcVarArr[1];
            if (j >= gbcVar.b) {
                gbc gbcVar2 = gbcVarArr[0];
                gbcVarArr[0] = gbcVar;
                this.j = i - 1;
                super.d(gbcVar2.a);
            }
        }
    }

    public final void k() {
        for (int i = 0; i < this.j; i++) {
            super.d(this.i[i].a);
        }
        this.j = 0;
    }

    @Override // r95
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
            } catch (u95 e) {
                throw new jzc(e);
            }
        } catch (u95 e2) {
            throw new jzc(e2);
        }
    }

    @Override // aj0, r95
    public final void d(s95 s95Var) {
    }
}
