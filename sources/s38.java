// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s38 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g48 b;

    public /* synthetic */ s38(g48 g48Var, byte b) {
        this.a = b;
        this.b = g48Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        g48 g48Var = this.b;
        switch (b) {
            case 0:
                if (!g48Var.a1 && g48Var.U0 != 0 && g48Var.Z[0].length() == g48Var.U0) {
                    g48Var.M.callOnClick();
                    break;
                }
                break;
            default:
                ArrayList arrayList = g48Var.V0;
                HashMap hashMap = g48Var.X0;
                if (!g48Var.a1) {
                    g48Var.a1 = true;
                    String h = ka8.h(g48Var.Z[1].getText().toString(), false);
                    g48Var.Z[1].setText(h);
                    ii5 ii5Var = (ii5) g48Var.Z[2];
                    if (h.length() == 0) {
                        ii5Var.setHintText((String) null);
                        ii5Var.setHint(xd6.M0(2131747091, null));
                        g48Var.Z[0].setText(xd6.M0(2131752091, null));
                    } else {
                        int i = 4;
                        if (h.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring = h.substring(0, i);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str2 = h.substring(i) + g48Var.Z[2].getText().toString();
                                        g48Var.Z[1].setText(substring);
                                        str = str2;
                                        h = substring;
                                        z = true;
                                    } else {
                                        i--;
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = h.substring(1) + g48Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = g48Var.Z[1];
                                h = h.substring(0, 1);
                                editTextBoldCursor.setText(h);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(h);
                        if (str3 == null || (indexOf = arrayList.indexOf(str3)) == -1) {
                            ii5Var.setHintText((String) null);
                            ii5Var.setHint(xd6.M0(2131747091, null));
                            g48Var.Z[0].setText(xd6.M0(2131742409, null));
                        } else {
                            g48Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str4 = (String) g48Var.Y0.get(h);
                            if (str4 != null) {
                                ii5Var.setHintText(str4.replace('X', (char) 8211));
                                ii5Var.setHint((CharSequence) null);
                            }
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = g48Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            ii5Var.requestFocus();
                            ii5Var.setText(str);
                            ii5Var.setSelection(ii5Var.length());
                        }
                    }
                    g48Var.a1 = false;
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
