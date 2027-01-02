// default package

import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;
import java.util.ArrayDeque;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ub9 extends xh0 {
    public final yf0 h;
    public final yye[] i;
    public int j;

    public ub9(Context context, boolean z) {
        super(2, z);
        try {
            yf0 yf0Var = new yf0(context, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_transformation_es2);
            this.h = yf0Var;
            float[] g = kng.g();
            yf0Var.h("uTexTransformationMatrix", g);
            yf0Var.h("uTransformationMatrix", g);
            yf0Var.h("uRgbMatrix", g);
            yf0Var.f("aFramePosition", kng.r());
            this.i = new yye[2];
        } catch (IOException | z05 e) {
            throw kmf.a(e, -9223372036854775807L);
        }
    }

    @Override // xh0, w05
    public final void c(q05 q05Var, x05 x05Var, long j) {
        d7i.q(this.j < 2);
        super.c(q05Var, x05Var, j);
        int i = this.j;
        this.j = i + 1;
        ArrayDeque arrayDeque = this.a.b;
        x05 x05Var2 = arrayDeque.isEmpty() ? null : (x05) arrayDeque.getLast();
        x05Var2.getClass();
        this.i[i] = new yye(x05Var2, j);
    }

    @Override // xh0, w05
    public final void flush() {
        this.j = 0;
        super.flush();
    }

    @Override // xh0
    public final void h(int i, long j) {
        yf0 yf0Var = this.h;
        try {
            GLES20.glUseProgram(yf0Var.a);
            kng.d();
            yf0Var.j(i, 0, "uTexSampler");
            yf0Var.b();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (z05 e) {
            throw kmf.a(e, -9223372036854775807L);
        }
    }

    public final void j(long j) {
        int i = this.j;
        if (i >= 2) {
            yye[] yyeVarArr = this.i;
            yye yyeVar = yyeVarArr[1];
            if (j >= yyeVar.b) {
                yye yyeVar2 = yyeVarArr[0];
                yyeVarArr[0] = yyeVar;
                this.j = i - 1;
                super.d(yyeVar2.a);
            }
        }
    }

    public final void k() {
        for (int i = 0; i < this.j; i++) {
            super.d(this.i[i].a);
        }
        this.j = 0;
    }

    @Override // w05
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
            } catch (z05 e) {
                throw new kmf(e);
            }
        } catch (z05 e2) {
            throw new kmf(e2);
        }
    }

    @Override // xh0, w05
    public final void d(x05 x05Var) {
    }
}
