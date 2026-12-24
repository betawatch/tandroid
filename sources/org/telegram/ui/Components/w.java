package org.telegram.ui.Components;

import android.content.Context;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w extends uo9 {
    public final /* synthetic */ ThemeEditorView.EditorAlert i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context, null);
        this.i3 = editorAlert;
    }

    @Override // uo9
    public final boolean L0(float f) {
        return f >= ((float) ((cn.M(48.0f) + this.i3.x1) + cn.m));
    }
}
