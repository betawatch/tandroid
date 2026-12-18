package org.telegram.ui.Components;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b0 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ c0 b;

    public b0(c0 c0Var, int i) {
        this.b = c0Var;
        this.a = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007f A[LOOP:0: B:13:0x0075->B:15:0x007f, LOOP_END] */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void afterTextChanged(Editable editable) {
        int i;
        int i2;
        int i3;
        c0 c0Var = this.b;
        EditTextBoldCursor[] editTextBoldCursorArr = c0Var.n;
        ThemeEditorView.EditorAlert editorAlert = c0Var.M;
        if (editorAlert.D1) {
            return;
        }
        editorAlert.D1 = true;
        int intValue = Utilities.z(editable.toString()).intValue();
        int i4 = this.a;
        if (intValue < 0) {
            editTextBoldCursorArr[i4].setText("0");
            EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i4];
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            intValue = 0;
        } else if (intValue > 255) {
            editTextBoldCursorArr[i4].setText("255");
            EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursorArr[i4];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            intValue = 255;
        }
        int b = c0Var.b();
        if (i4 == 2) {
            i = b & (-256);
            i2 = intValue & v18.d4;
        } else if (i4 == 1) {
            i = b & (-65281);
            i2 = (intValue & v18.d4) << 8;
        } else {
            if (i4 != 0) {
                if (i4 == 3) {
                    i = b & 16777215;
                    i2 = (intValue & v18.d4) << 24;
                }
                c0Var.c(b);
                for (i3 = 0; i3 < ThemeEditorView.this.e.size(); i3++) {
                    ((o7c) ThemeEditorView.this.e.get(i3)).e(c0Var.b(), false, true);
                }
                ThemeEditorView.this.c();
                editorAlert.D1 = false;
            }
            i = b & (-16711681);
            i2 = (intValue & v18.d4) << 16;
        }
        b = i | i2;
        c0Var.c(b);
        while (i3 < ThemeEditorView.this.e.size()) {
        }
        ThemeEditorView.this.c();
        editorAlert.D1 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
