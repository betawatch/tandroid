package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t implements lyc {
    public final /* synthetic */ ThemeEditorView a;

    public t(ThemeEditorView themeEditorView) {
        this.a = themeEditorView;
    }

    @Override // lyc
    public final void a() {
        int i = 0;
        while (true) {
            ThemeEditorView themeEditorView = this.a;
            if (i >= themeEditorView.e.size()) {
                ThemeEditorView.EditorAlert editorAlert = themeEditorView.n;
                int i2 = ThemeEditorView.EditorAlert.G1;
                editorAlert.G0(true);
                return;
            } else {
                prb prbVar = (prb) themeEditorView.e.get(i);
                int w0 = pqb.w0(prbVar.i, prbVar.e, false);
                prbVar.h = w0;
                if (i == 0) {
                    themeEditorView.n.l1.c(w0);
                }
                i++;
            }
        }
    }

    @Override // lyc
    public final void b(File file, Bitmap bitmap, boolean z) {
        oqb oqbVar = this.a.o;
        pqb.lm.delete(pqb.Ee);
        pqb.lm.delete(pqb.Fe);
        pqb.lm.delete(pqb.Ge);
        pqb.lm.delete(pqb.He);
        pqb.lm.delete(pqb.Ie);
        pqb.g0 = null;
        oqbVar.v(null);
        if (bitmap == null) {
            pqb.e0 = null;
            pqb.d0 = null;
            pqb.v1(oqbVar, false, false, false);
            pqb.s1(true);
            return;
        }
        pqb.e0 = new BitmapDrawable(bitmap);
        pqb.v1(oqbVar, false, false, false);
        int[] q = gl.q(pqb.e0);
        int i = q[0];
        pqb.b0 = i;
        pqb.W = i;
        int i2 = q[1];
        pqb.c0 = i2;
        pqb.a0 = i2;
        pqb.h();
        pqb.g(pqb.d0);
        ep7.e().k(ep7.C4, new Object[0]);
    }
}
