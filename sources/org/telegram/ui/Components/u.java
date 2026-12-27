package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u implements k1f {
    public final /* synthetic */ ThemeEditorView a;

    public u(ThemeEditorView themeEditorView) {
        this.a = themeEditorView;
    }

    @Override // k1f
    public final void a() {
        int i = 0;
        while (true) {
            ThemeEditorView themeEditorView = this.a;
            if (i >= themeEditorView.e.size()) {
                ThemeEditorView.EditorAlert editorAlert = themeEditorView.n;
                int i2 = ThemeEditorView.EditorAlert.F1;
                editorAlert.B0(true);
                return;
            } else {
                jrd jrdVar = (jrd) themeEditorView.e.get(i);
                int v0 = fqd.v0(jrdVar.i, jrdVar.e, false);
                jrdVar.h = v0;
                if (i == 0) {
                    themeEditorView.n.k1.c(v0);
                }
                i++;
            }
        }
    }

    @Override // k1f
    public final void b(File file, Bitmap bitmap, boolean z) {
        eqd eqdVar = this.a.o;
        fqd.dm.delete(fqd.ye);
        fqd.dm.delete(fqd.ze);
        fqd.dm.delete(fqd.Ae);
        fqd.dm.delete(fqd.Be);
        fqd.dm.delete(fqd.Ce);
        fqd.e0 = null;
        eqdVar.v(null);
        if (bitmap == null) {
            fqd.c0 = null;
            fqd.b0 = null;
            fqd.w1(eqdVar, false, false, false);
            fqd.t1(true);
            return;
        }
        fqd.c0 = new BitmapDrawable(bitmap);
        fqd.w1(eqdVar, false, false, false);
        int[] q = an.q(fqd.c0);
        int i = q[0];
        fqd.Z = i;
        fqd.W = i;
        int i2 = q[1];
        fqd.a0 = i2;
        fqd.Y = i2;
        fqd.h();
        fqd.g(fqd.b0);
        q28.e().k(q28.I4, new Object[0]);
    }
}
