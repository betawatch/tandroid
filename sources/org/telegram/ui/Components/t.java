package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class t implements h6d {
    public final /* synthetic */ ThemeEditorView a;

    public t(ThemeEditorView themeEditorView) {
        this.a = themeEditorView;
    }

    @Override // h6d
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
                zyb zybVar = (zyb) themeEditorView.e.get(i);
                int v0 = vxb.v0(zybVar.i, zybVar.e, false);
                zybVar.h = v0;
                if (i == 0) {
                    themeEditorView.n.h1.c(v0);
                }
                i++;
            }
        }
    }

    @Override // h6d
    public final void b(File file, Bitmap bitmap, boolean z) {
        uxb uxbVar = this.a.o;
        vxb.dm.delete(vxb.ye);
        vxb.dm.delete(vxb.ze);
        vxb.dm.delete(vxb.Ae);
        vxb.dm.delete(vxb.Be);
        vxb.dm.delete(vxb.Ce);
        vxb.e0 = null;
        uxbVar.v(null);
        if (bitmap == null) {
            vxb.c0 = null;
            vxb.b0 = null;
            vxb.v1(uxbVar, false, false, false);
            vxb.s1(true);
            return;
        }
        vxb.c0 = new BitmapDrawable(bitmap);
        vxb.v1(uxbVar, false, false, false);
        int[] q = bm.q(vxb.c0);
        int i = q[0];
        vxb.Z = i;
        vxb.W = i;
        int i2 = q[1];
        vxb.a0 = i2;
        vxb.Y = i2;
        vxb.h();
        vxb.g(vxb.b0);
        ov7.e().k(ov7.E4, new Object[0]);
    }
}
