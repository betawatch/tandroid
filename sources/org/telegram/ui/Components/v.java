package org.telegram.ui.Components;

import android.content.Context;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v extends ye9 {
    public final /* synthetic */ ThemeEditorView.EditorAlert g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context, null);
        this.g3 = editorAlert;
    }

    @Override // ye9
    public final boolean J0(float f) {
        return f >= ((float) ((am.M(48.0f) + this.g3.u1) + am.m));
    }
}
