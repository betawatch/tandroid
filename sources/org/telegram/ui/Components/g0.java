package org.telegram.ui.Components;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class g0 implements TextWatcher {
    public final /* synthetic */ h0 a;

    public g0(h0 h0Var) {
        this.a = h0Var;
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
            c64 c64Var = editorAlert.k1;
            if (c64Var != null) {
                c64Var.setText(ki6.M0(2131747813, null));
            }
        } else {
            lg9 adapter = editorAlert.i1.getAdapter();
            ThemeEditorView.EditorAlert editorAlert2 = this.a.c;
            if (adapter != editorAlert2.n1) {
                int y0 = editorAlert2.y0();
                this.a.c.k1.setText(ki6.M0(2131747876, null));
                this.a.c.k1.c();
                ThemeEditorView.EditorAlert editorAlert3 = this.a.c;
                editorAlert3.i1.setAdapter(editorAlert3.n1);
                this.a.c.n1.f();
                if (y0 > 0) {
                    this.a.c.m1.g1(0, -y0);
                }
            }
        }
        d0 d0Var = this.a.c.o1;
        if (d0Var == null || obj.equals(d0Var.n)) {
            return;
        }
        d0Var.n = obj;
        if (d0Var.h != null) {
            Utilities.g.a(d0Var.h);
            d0Var.h = null;
        }
        if (obj.length() != 0) {
            int i = d0Var.d + 1;
            d0Var.d = i;
            d0Var.h = new ly8(d0Var, obj, i, (byte) 28);
            Utilities.g.c(d0Var.h, 300L);
            return;
        }
        d0Var.e.clear();
        ThemeEditorView.EditorAlert editorAlert4 = d0Var.r;
        int i2 = ThemeEditorView.EditorAlert.C1;
        editorAlert4.v1 = editorAlert4.y0();
        d0Var.d = -1;
        d0Var.f();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
