// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r71 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public wn h;
    public final /* synthetic */ s71 i;

    public r71(s71 s71Var) {
        this.i = s71Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        s71 s71Var = this.i;
        vh7 vh7Var = s71Var.i;
        ArrayList arrayList = this.f;
        if (vh7Var == null || !vh7Var.N0) {
            r8b.b(s71Var.a, staticLayout, -1, i, null, arrayList);
        } else {
            arrayList.clear();
        }
        this.h = ao.update(0, (View) s71Var.a, false, this.h, this.d);
    }
}
