// default package

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class lb7 extends ai9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ an0 d;
    public final /* synthetic */ v10 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ c78 h;

    public lb7(c78 c78Var, Context context, an0 an0Var, v10 v10Var, boolean z) {
        this.h = c78Var;
        this.c = context;
        this.d = an0Var;
        this.e = v10Var;
        this.f = z;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override // gi9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // gi9
    public final int d(int i) {
        return ac2.c((fc7) this.h.u0.get((r1.size() - 1) - i)).ordinal();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        xb7 e;
        c78 c78Var = this.h;
        ArrayList arrayList = c78Var.u0;
        fc7 fc7Var = (fc7) arrayList.get((arrayList.size() - 1) - i);
        View view = cj9Var.a;
        if (!(view instanceof yd2)) {
            if (view instanceof im1) {
                ((im1) view).setMessageObject(fc7Var);
                return;
            }
            return;
        }
        yd2 yd2Var = (yd2) view;
        ac7 ac7Var = c78Var.v0;
        if (ac7Var == null || (e = ac7Var.e(fc7Var)) == null) {
            z = false;
        } else {
            z = e.c != 0;
        }
        ac7 ac7Var2 = c78Var.v0;
        yd2Var.K3(fc7Var, ac7Var2, ac7Var2 != null, z, false);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        nb7 nb7Var = this.h.F0;
        ac2 ac2Var = ac2.M[i];
        boolean b = ac2Var.b();
        Context context = this.c;
        if (!b) {
            kb7 kb7Var = new kb7(this, context, znc.t0, nb7Var);
            kb7Var.i6 = true;
            return new lh9(kb7Var);
        }
        im1 B = im1.B(context, ac2Var, false, nb7Var);
        en0 en0Var = new en0(this.d, B, 10, false);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(Math.max(16, hqa.T0) - 2));
        textPaint.setColor(-1);
        B.setPaintsOverride(new ue3((Object) this, (Object) textPaint, (Object) en0Var, (byte) 21, (byte) 0));
        return new lh9(B);
    }
}
