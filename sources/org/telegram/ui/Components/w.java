package org.telegram.ui.Components;

import android.content.Context;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class w extends ch9 {
    public final /* synthetic */ ThemeEditorView.EditorAlert i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context, null);
        this.i3 = editorAlert;
    }

    @Override // ch9
    public final boolean L0(float f) {
        return f >= ((float) ((nm.M(48.0f) + this.i3.x1) + nm.m));
    }
}
