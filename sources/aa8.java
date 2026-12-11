// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.p;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class aa8 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ aa8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        String str2;
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 0:
                if (pVar.d0 != 0 && editable.length() == pVar.d0) {
                    pVar.H0(false);
                    break;
                }
                break;
            default:
                HashMap hashMap = pVar.c;
                if (!pVar.n0) {
                    pVar.n0 = true;
                    String i = qe8.i(pVar.f[8].getText().toString(), false);
                    pVar.f[8].setText(i);
                    sl5 sl5Var = (sl5) pVar.f[9];
                    if (i.length() == 0) {
                        sl5Var.setHintText((String) null);
                        sl5Var.setHint(jh6.M0(2131747030, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str3 = i.substring(i2) + pVar.f[9].getText().toString();
                                        pVar.f[8].setText(substring);
                                        str = str3;
                                        i = substring;
                                        z = true;
                                    } else {
                                        i2--;
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = i.substring(1) + pVar.f[9].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = pVar.f[8];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str4 = (String) hashMap.get(i);
                        if (str4 == null || pVar.a.indexOf(str4) == -1 || (str2 = (String) pVar.d.get(i)) == null) {
                            sl5Var.setHintText((String) null);
                            sl5Var.setHint(jh6.M0(2131747030, null));
                        } else {
                            sl5Var.setHintText(str2.replace('X', (char) 8211));
                            sl5Var.setHint((CharSequence) null);
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = pVar.f[8];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            sl5Var.requestFocus();
                            sl5Var.setText(str);
                            sl5Var.setSelection(sl5Var.length());
                        }
                    }
                    pVar.n0 = false;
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
