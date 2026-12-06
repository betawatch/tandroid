package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class t implements d4d {
    public final /* synthetic */ ThemeEditorView a;

    public t(ThemeEditorView themeEditorView) {
        this.a = themeEditorView;
    }

    @Override // d4d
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
                swb swbVar = (swb) themeEditorView.e.get(i);
                int x0 = svb.x0(swbVar.i, swbVar.e, false);
                swbVar.h = x0;
                if (i == 0) {
                    themeEditorView.n.h1.c(x0);
                }
                i++;
            }
        }
    }

    @Override // d4d
    public final void b(File file, Bitmap bitmap, boolean z) {
        rvb rvbVar = this.a.o;
        svb.jm.delete(svb.Ee);
        svb.jm.delete(svb.Fe);
        svb.jm.delete(svb.Ge);
        svb.jm.delete(svb.He);
        svb.jm.delete(svb.Ie);
        svb.g0 = null;
        rvbVar.v(null);
        if (bitmap == null) {
            svb.e0 = null;
            svb.d0 = null;
            svb.x1(rvbVar, false, false, false);
            svb.u1(true);
            return;
        }
        svb.e0 = new BitmapDrawable(bitmap);
        svb.x1(rvbVar, false, false, false);
        int[] q = ul.q(svb.e0);
        int i = q[0];
        svb.b0 = i;
        svb.W = i;
        int i2 = q[1];
        svb.c0 = i2;
        svb.a0 = i2;
        svb.h();
        svb.g(svb.d0);
        yt7.e().k(yt7.E4, new Object[0]);
    }
}
