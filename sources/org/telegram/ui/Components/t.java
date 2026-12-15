package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t implements r6d {
    public final /* synthetic */ ThemeEditorView a;

    public t(ThemeEditorView themeEditorView) {
        this.a = themeEditorView;
    }

    @Override // r6d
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
                gzb gzbVar = (gzb) themeEditorView.e.get(i);
                int v0 = cyb.v0(gzbVar.i, gzbVar.e, false);
                gzbVar.h = v0;
                if (i == 0) {
                    themeEditorView.n.h1.c(v0);
                }
                i++;
            }
        }
    }

    @Override // r6d
    public final void b(File file, Bitmap bitmap, boolean z) {
        byb bybVar = this.a.o;
        cyb.dm.delete(cyb.ye);
        cyb.dm.delete(cyb.ze);
        cyb.dm.delete(cyb.Ae);
        cyb.dm.delete(cyb.Be);
        cyb.dm.delete(cyb.Ce);
        cyb.e0 = null;
        bybVar.v(null);
        if (bitmap == null) {
            cyb.c0 = null;
            cyb.b0 = null;
            cyb.v1(bybVar, false, false, false);
            cyb.s1(true);
            return;
        }
        cyb.c0 = new BitmapDrawable(bitmap);
        cyb.v1(bybVar, false, false, false);
        int[] q = bm.q(cyb.c0);
        int i = q[0];
        cyb.Z = i;
        cyb.W = i;
        int i2 = q[1];
        cyb.a0 = i2;
        cyb.Y = i2;
        cyb.h();
        cyb.g(cyb.b0);
        rv7.e().k(rv7.E4, new Object[0]);
    }
}
