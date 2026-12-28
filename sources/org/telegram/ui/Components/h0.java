package org.telegram.ui.Components;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h0 implements TextWatcher {
    public final /* synthetic */ i0 a;

    public h0(i0 i0Var) {
        this.a = i0Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z = this.a.b.length() > 0;
        if (z != (this.a.a.getAlpha() != 0.0f)) {
            this.a.a.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).start();
        }
        String obj = this.a.b.getText().toString();
        int length = obj.length();
        ThemeEditorView.EditorAlert editorAlert = this.a.c;
        if (length != 0) {
            g64 g64Var = editorAlert.n1;
            if (g64Var != null) {
                g64Var.setText(ki6.M0(2131747736, null));
            }
        } else {
            of9 adapter = editorAlert.l1.getAdapter();
            ThemeEditorView.EditorAlert editorAlert2 = this.a.c;
            if (adapter != editorAlert2.q1) {
                int z0 = editorAlert2.z0();
                this.a.c.n1.setText(ki6.M0(2131747799, null));
                this.a.c.n1.c();
                ThemeEditorView.EditorAlert editorAlert3 = this.a.c;
                editorAlert3.l1.setAdapter(editorAlert3.q1);
                this.a.c.q1.f();
                if (z0 > 0) {
                    this.a.c.p1.g1(0, -z0);
                }
            }
        }
        e0 e0Var = this.a.c.r1;
        if (e0Var == null || obj.equals(e0Var.n)) {
            return;
        }
        e0Var.n = obj;
        if (e0Var.h != null) {
            Utilities.g.a(e0Var.h);
            e0Var.h = null;
        }
        if (obj.length() != 0) {
            int i = e0Var.d + 1;
            e0Var.d = i;
            e0Var.h = new wz8((Object) e0Var, (Object) obj, i, (byte) 29);
            Utilities.g.c(e0Var.h, 300L);
            return;
        }
        e0Var.e.clear();
        ThemeEditorView.EditorAlert editorAlert4 = e0Var.r;
        int i2 = ThemeEditorView.EditorAlert.F1;
        editorAlert4.y1 = editorAlert4.z0();
        e0Var.d = -1;
        e0Var.f();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
