package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u implements w4g {
    public final /* synthetic */ ThemeEditorView a;

    public u(ThemeEditorView themeEditorView) {
        this.a = themeEditorView;
    }

    @Override // w4g
    public final void e() {
        int i = 0;
        while (true) {
            ThemeEditorView themeEditorView = this.a;
            if (i >= themeEditorView.e.size()) {
                ThemeEditorView.EditorAlert editorAlert = themeEditorView.n;
                int i2 = ThemeEditorView.EditorAlert.F1;
                editorAlert.B0(true);
                return;
            } else {
                hwe hweVar = (hwe) themeEditorView.e.get(i);
                int v0 = eve.v0(hweVar.i, hweVar.e, false);
                hweVar.h = v0;
                if (i == 0) {
                    themeEditorView.n.k1.c(v0);
                }
                i++;
            }
        }
    }

    @Override // w4g
    public final void g(File file, Bitmap bitmap, boolean z) {
        dve dveVar = this.a.o;
        eve.dm.delete(eve.ye);
        eve.dm.delete(eve.ze);
        eve.dm.delete(eve.Ae);
        eve.dm.delete(eve.Be);
        eve.dm.delete(eve.Ce);
        eve.e0 = null;
        dveVar.v(null);
        if (bitmap == null) {
            eve.c0 = null;
            eve.b0 = null;
            eve.w1(dveVar, false, false, false);
            eve.t1(true);
            return;
        }
        eve.c0 = new BitmapDrawable(bitmap);
        eve.w1(dveVar, false, false, false);
        int[] q = pm.q(eve.c0);
        int i = q[0];
        eve.Z = i;
        eve.W = i;
        int i2 = q[1];
        eve.a0 = i2;
        eve.Y = i2;
        eve.h();
        eve.g(eve.b0);
        jq7.e().k(jq7.I4, new Object[0]);
    }
}
