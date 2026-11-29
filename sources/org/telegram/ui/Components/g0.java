package org.telegram.ui.Components;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
            g44 g44Var = editorAlert.o1;
            if (g44Var != null) {
                g44Var.setText(nd6.M0(2131747866, null));
            }
        } else {
            aa9 adapter = editorAlert.m1.getAdapter();
            ThemeEditorView.EditorAlert editorAlert2 = this.a.c;
            if (adapter != editorAlert2.r1) {
                int E0 = editorAlert2.E0();
                this.a.c.o1.setText(nd6.M0(2131747929, null));
                this.a.c.o1.c();
                ThemeEditorView.EditorAlert editorAlert3 = this.a.c;
                editorAlert3.m1.setAdapter(editorAlert3.r1);
                this.a.c.r1.f();
                if (E0 > 0) {
                    this.a.c.q1.g1(0, -E0);
                }
            }
        }
        d0 d0Var = this.a.c.s1;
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
            d0Var.h = new p59(d0Var, obj, i, (byte) 24);
            Utilities.g.d(d0Var.h, 300L);
            return;
        }
        d0Var.e.clear();
        ThemeEditorView.EditorAlert editorAlert4 = d0Var.r;
        int i2 = ThemeEditorView.EditorAlert.G1;
        editorAlert4.z1 = editorAlert4.E0();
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
