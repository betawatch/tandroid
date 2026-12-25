package org.telegram.ui.Components;

import android.content.Context;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w extends un9 {
    public final /* synthetic */ ThemeEditorView.EditorAlert i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context, null);
        this.i3 = editorAlert;
    }

    @Override // un9
    public final boolean L0(float f) {
        return f >= ((float) ((cn.M(48.0f) + this.i3.x1) + cn.m));
    }
}
