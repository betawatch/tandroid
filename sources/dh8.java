// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dh8 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh8 b;

    public /* synthetic */ dh8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                if (!rh8Var.d1 && rh8Var.X0 != 0 && rh8Var.c0[0].length() == rh8Var.X0) {
                    rh8Var.P.callOnClick();
                    break;
                }
                break;
            default:
                ArrayList arrayList = rh8Var.Y0;
                HashMap hashMap = rh8Var.a1;
                if (!rh8Var.d1) {
                    rh8Var.d1 = true;
                    String i = wn8.i(rh8Var.c0[1].getText().toString(), false);
                    rh8Var.c0[1].setText(i);
                    is5 is5Var = (is5) rh8Var.c0[2];
                    if (i.length() == 0) {
                        is5Var.setHintText((String) null);
                        is5Var.setHint(qo6.M0(2131746937, null));
                        rh8Var.c0[0].setText(qo6.M0(2131752057, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str2 = i.substring(i2) + rh8Var.c0[2].getText().toString();
                                        rh8Var.c0[1].setText(substring);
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
                                str = i.substring(1) + rh8Var.c0[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = rh8Var.c0[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(i);
                        if (str3 == null || (indexOf = arrayList.indexOf(str3)) == -1) {
                            is5Var.setHintText((String) null);
                            is5Var.setHint(qo6.M0(2131746937, null));
                            rh8Var.c0[0].setText(qo6.M0(2131742205, null));
                        } else {
                            rh8Var.c0[0].setText((CharSequence) arrayList.get(indexOf));
                            String str4 = (String) rh8Var.b1.get(i);
                            if (str4 != null) {
                                is5Var.setHintText(str4.replace('X', (char) 8211));
                                is5Var.setHint((CharSequence) null);
                            }
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = rh8Var.c0[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            is5Var.requestFocus();
                            is5Var.setText(str);
                            is5Var.setSelection(is5Var.length());
                        }
                    }
                    rh8Var.d1 = false;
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
