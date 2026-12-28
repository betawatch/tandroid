package org.telegram.ui.Components;

import android.content.Context;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class w extends kf9 {
    public final /* synthetic */ ThemeEditorView.EditorAlert i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context, null);
        this.i3 = editorAlert;
    }

    @Override // kf9
    public final boolean L0(float f) {
        return f >= ((float) ((nm.M(48.0f) + this.i3.x1) + nm.m));
    }
}
