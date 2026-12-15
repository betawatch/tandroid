package org.telegram.ui.Components;

import android.content.Context;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class v extends ag9 {
    public final /* synthetic */ ThemeEditorView.EditorAlert g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context, null);
        this.g3 = editorAlert;
    }

    @Override // ag9
    public final boolean K0(float f) {
        return f >= ((float) ((bm.M(48.0f) + this.g3.u1) + bm.m));
    }
}
