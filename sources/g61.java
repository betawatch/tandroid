// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g61 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public xm h;
    public final /* synthetic */ h61 i;

    public g61(h61 h61Var) {
        this.i = h61Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        h61 h61Var = this.i;
        ab7 ab7Var = h61Var.i;
        ArrayList arrayList = this.f;
        if (ab7Var == null || !ab7Var.N0) {
            cza.b(h61Var.a, staticLayout, -1, i, null, arrayList);
        } else {
            arrayList.clear();
        }
        this.h = bn.update(0, (View) h61Var.a, false, this.h, this.d);
    }
}
