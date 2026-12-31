// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k68 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x68 b;

    public /* synthetic */ k68(x68 x68Var, byte b) {
        this.a = b;
        this.b = x68Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        x68 x68Var = this.b;
        switch (b) {
            case 0:
                if (!x68Var.d1 && x68Var.X0 != 0 && x68Var.c0[0].length() == x68Var.X0) {
                    x68Var.P.callOnClick();
                    break;
                }
                break;
            default:
                ArrayList arrayList = x68Var.Y0;
                HashMap hashMap = x68Var.a1;
                if (!x68Var.d1) {
                    x68Var.d1 = true;
                    String i = oc8.i(x68Var.c0[1].getText().toString(), false);
                    x68Var.c0[1].setText(i);
                    rj5 rj5Var = (rj5) x68Var.c0[2];
                    if (i.length() == 0) {
                        rj5Var.setHintText((String) null);
                        rj5Var.setHint(rf6.M0(2131746904, null));
                        x68Var.c0[0].setText(rf6.M0(2131752057, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str2 = i.substring(i2) + x68Var.c0[2].getText().toString();
                                        x68Var.c0[1].setText(substring);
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
                                str = i.substring(1) + x68Var.c0[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = x68Var.c0[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(i);
                        if (str3 == null || (indexOf = arrayList.indexOf(str3)) == -1) {
                            rj5Var.setHintText((String) null);
                            rj5Var.setHint(rf6.M0(2131746904, null));
                            x68Var.c0[0].setText(rf6.M0(2131742168, null));
                        } else {
                            x68Var.c0[0].setText((CharSequence) arrayList.get(indexOf));
                            String str4 = (String) x68Var.b1.get(i);
                            if (str4 != null) {
                                rj5Var.setHintText(str4.replace('X', (char) 8211));
                                rj5Var.setHint((CharSequence) null);
                            }
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = x68Var.c0[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            rj5Var.requestFocus();
                            rj5Var.setText(str);
                            rj5Var.setSelection(rj5Var.length());
                        }
                    }
                    x68Var.d1 = false;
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
