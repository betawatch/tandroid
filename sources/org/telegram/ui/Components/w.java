package org.telegram.ui.Components;

import android.content.Context;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w extends bn9 {
    public final /* synthetic */ ThemeEditorView.EditorAlert j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context, null);
        this.j3 = editorAlert;
    }

    @Override // bn9
    public final boolean K0(float f) {
        return f >= ((float) ((cm.M(48.0f) + this.j3.x1) + cm.m));
    }
}
