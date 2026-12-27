package org.telegram.ui.Components;

import android.content.Context;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w extends pn9 {
    public final /* synthetic */ ThemeEditorView.EditorAlert i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context, null);
        this.i3 = editorAlert;
    }

    @Override // pn9
    public final boolean L0(float f) {
        return f >= ((float) ((an.M(48.0f) + this.i3.x1) + an.m));
    }
}
