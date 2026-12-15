package org.telegram.ui.Components;

import android.content.Context;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class v extends dg9 {
    public final /* synthetic */ ThemeEditorView.EditorAlert g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context, null);
        this.g3 = editorAlert;
    }

    @Override // dg9
    public final boolean K0(float f) {
        return f >= ((float) ((bm.M(48.0f) + this.g3.u1) + bm.m));
    }
}
