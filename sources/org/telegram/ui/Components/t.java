package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class t implements g2d {
    public final /* synthetic */ ThemeEditorView a;

    public t(ThemeEditorView themeEditorView) {
        this.a = themeEditorView;
    }

    @Override // g2d
    public final void a() {
        int i = 0;
        while (true) {
            ThemeEditorView themeEditorView = this.a;
            if (i >= themeEditorView.e.size()) {
                ThemeEditorView.EditorAlert editorAlert = themeEditorView.n;
                int i2 = ThemeEditorView.EditorAlert.C1;
                editorAlert.A0(true);
                return;
            } else {
                wub wubVar = (wub) themeEditorView.e.get(i);
                int w0 = wtb.w0(wubVar.i, wubVar.e, false);
                wubVar.h = w0;
                if (i == 0) {
                    themeEditorView.n.h1.c(w0);
                }
                i++;
            }
        }
    }

    @Override // g2d
    public final void b(File file, Bitmap bitmap, boolean z) {
        vtb vtbVar = this.a.o;
        wtb.lm.delete(wtb.Ee);
        wtb.lm.delete(wtb.Fe);
        wtb.lm.delete(wtb.Ge);
        wtb.lm.delete(wtb.He);
        wtb.lm.delete(wtb.Ie);
        wtb.g0 = null;
        vtbVar.v(null);
        if (bitmap == null) {
            wtb.e0 = null;
            wtb.d0 = null;
            wtb.v1(vtbVar, false, false, false);
            wtb.s1(true);
            return;
        }
        wtb.e0 = new BitmapDrawable(bitmap);
        wtb.v1(vtbVar, false, false, false);
        int[] q = pl.q(wtb.e0);
        int i = q[0];
        wtb.b0 = i;
        wtb.W = i;
        int i2 = q[1];
        wtb.c0 = i2;
        wtb.a0 = i2;
        wtb.h();
        wtb.g(wtb.d0);
        es7.e().k(es7.C4, new Object[0]);
    }
}
