// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l58 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a68 b;

    public /* synthetic */ l58(a68 a68Var, byte b) {
        this.a = b;
        this.b = a68Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        a68 a68Var = this.b;
        switch (b) {
            case 0:
                if (!a68Var.a1 && a68Var.U0 != 0 && a68Var.Z[0].length() == a68Var.U0) {
                    a68Var.M.callOnClick();
                    break;
                }
                break;
            default:
                ArrayList arrayList = a68Var.V0;
                HashMap hashMap = a68Var.X0;
                if (!a68Var.a1) {
                    a68Var.a1 = true;
                    String i = ec8.i(a68Var.Z[1].getText().toString(), false);
                    a68Var.Z[1].setText(i);
                    zj5 zj5Var = (zj5) a68Var.Z[2];
                    if (i.length() == 0) {
                        zj5Var.setHintText((String) null);
                        zj5Var.setHint(of6.M0(2131747086, null));
                        a68Var.Z[0].setText(of6.M0(2131752091, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str2 = i.substring(i2) + a68Var.Z[2].getText().toString();
                                        a68Var.Z[1].setText(substring);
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
                                str = i.substring(1) + a68Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = a68Var.Z[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(i);
                        if (str3 == null || (indexOf = arrayList.indexOf(str3)) == -1) {
                            zj5Var.setHintText((String) null);
                            zj5Var.setHint(of6.M0(2131747086, null));
                            a68Var.Z[0].setText(of6.M0(2131742403, null));
                        } else {
                            a68Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str4 = (String) a68Var.Y0.get(i);
                            if (str4 != null) {
                                zj5Var.setHintText(str4.replace('X', (char) 8211));
                                zj5Var.setHint((CharSequence) null);
                            }
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = a68Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            zj5Var.requestFocus();
                            zj5Var.setText(str);
                            zj5Var.setSelection(zj5Var.length());
                        }
                    }
                    a68Var.a1 = false;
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
