package org.telegram.ui.Components;

import android.content.Context;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v extends hf9 {
    public final /* synthetic */ ThemeEditorView.EditorAlert g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context, null);
        this.g3 = editorAlert;
    }

    @Override // hf9
    public final boolean J0(float f) {
        return f >= ((float) ((bm.M(48.0f) + this.g3.u1) + bm.m));
    }
}
