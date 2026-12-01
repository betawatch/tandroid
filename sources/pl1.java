// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class pl1 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public cm h;
    public final /* synthetic */ rl1 i;

    public pl1(rl1 rl1Var) {
        this.i = rl1Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        rl1 rl1Var = this.i;
        z77 z77Var = rl1Var.Q0;
        ArrayList arrayList = this.f;
        if (z77Var == null || !z77Var.N0) {
            mua.b(rl1Var, staticLayout, -1, i, null, arrayList);
        } else {
            arrayList.clear();
        }
        this.h = gm.update(0, (View) rl1Var, false, this.h, this.d);
    }
}
