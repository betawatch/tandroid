package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t implements d0d {
    public final /* synthetic */ ThemeEditorView a;

    public t(ThemeEditorView themeEditorView) {
        this.a = themeEditorView;
    }

    @Override // d0d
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
                xsb xsbVar = (xsb) themeEditorView.e.get(i);
                int w0 = xrb.w0(xsbVar.i, xsbVar.e, false);
                xsbVar.h = w0;
                if (i == 0) {
                    themeEditorView.n.l1.c(w0);
                }
                i++;
            }
        }
    }

    @Override // d0d
    public final void b(File file, Bitmap bitmap, boolean z) {
        wrb wrbVar = this.a.o;
        xrb.lm.delete(xrb.Ee);
        xrb.lm.delete(xrb.Fe);
        xrb.lm.delete(xrb.Ge);
        xrb.lm.delete(xrb.He);
        xrb.lm.delete(xrb.Ie);
        xrb.g0 = null;
        wrbVar.v(null);
        if (bitmap == null) {
            xrb.e0 = null;
            xrb.d0 = null;
            xrb.v1(wrbVar, false, false, false);
            xrb.s1(true);
            return;
        }
        xrb.e0 = new BitmapDrawable(bitmap);
        xrb.v1(wrbVar, false, false, false);
        int[] q = hl.q(xrb.e0);
        int i = q[0];
        xrb.b0 = i;
        xrb.W = i;
        int i2 = q[1];
        xrb.c0 = i2;
        xrb.a0 = i2;
        xrb.h();
        xrb.g(xrb.d0);
        lq7.e().k(lq7.C4, new Object[0]);
    }
}
