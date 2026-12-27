// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dg8 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg8 b;

    public /* synthetic */ dg8(rg8 rg8Var, byte b) {
        this.a = b;
        this.b = rg8Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        rg8 rg8Var = this.b;
        switch (b) {
            case 0:
                if (!rg8Var.d1 && rg8Var.X0 != 0 && rg8Var.c0[0].length() == rg8Var.X0) {
                    rg8Var.P.callOnClick();
                    break;
                }
                break;
            default:
                ArrayList arrayList = rg8Var.Y0;
                HashMap hashMap = rg8Var.a1;
                if (!rg8Var.d1) {
                    rg8Var.d1 = true;
                    String i = wm8.i(rg8Var.c0[1].getText().toString(), false);
                    rg8Var.c0[1].setText(i);
                    gs5 gs5Var = (gs5) rg8Var.c0[2];
                    if (i.length() == 0) {
                        gs5Var.setHintText((String) null);
                        gs5Var.setHint(oo6.M0(2131746937, null));
                        rg8Var.c0[0].setText(oo6.M0(2131752057, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str2 = i.substring(i2) + rg8Var.c0[2].getText().toString();
                                        rg8Var.c0[1].setText(substring);
                                        str = str2;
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
                                str = i.substring(1) + rg8Var.c0[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = rg8Var.c0[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(i);
                        if (str3 == null || (indexOf = arrayList.indexOf(str3)) == -1) {
                            gs5Var.setHintText((String) null);
                            gs5Var.setHint(oo6.M0(2131746937, null));
                            rg8Var.c0[0].setText(oo6.M0(2131742205, null));
                        } else {
                            rg8Var.c0[0].setText((CharSequence) arrayList.get(indexOf));
                            String str4 = (String) rg8Var.b1.get(i);
                            if (str4 != null) {
                                gs5Var.setHintText(str4.replace('X', (char) 8211));
                                gs5Var.setHint((CharSequence) null);
                            }
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = rg8Var.c0[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            gs5Var.requestFocus();
                            gs5Var.setText(str);
                            gs5Var.setSelection(gs5Var.length());
                        }
                    }
                    rg8Var.d1 = false;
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
