// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class l28 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z28 b;

    public /* synthetic */ l28(z28 z28Var, byte b) {
        this.a = b;
        this.b = z28Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        z28 z28Var = this.b;
        switch (b) {
            case 0:
                if (!z28Var.a1 && z28Var.U0 != 0 && z28Var.Z[0].length() == z28Var.U0) {
                    z28Var.M.callOnClick();
                    break;
                }
                break;
            default:
                ArrayList arrayList = z28Var.V0;
                HashMap hashMap = z28Var.X0;
                if (!z28Var.a1) {
                    z28Var.a1 = true;
                    String h = d98.h(z28Var.Z[1].getText().toString(), false);
                    z28Var.Z[1].setText(h);
                    eh5 eh5Var = (eh5) z28Var.Z[2];
                    if (h.length() == 0) {
                        eh5Var.setHintText((String) null);
                        eh5Var.setHint(sc6.M0(2131747091, null));
                        z28Var.Z[0].setText(sc6.M0(2131752091, null));
                    } else {
                        int i = 4;
                        if (h.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring = h.substring(0, i);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str2 = h.substring(i) + z28Var.Z[2].getText().toString();
                                        z28Var.Z[1].setText(substring);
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
                                str = h.substring(1) + z28Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = z28Var.Z[1];
                                h = h.substring(0, 1);
                                editTextBoldCursor.setText(h);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(h);
                        if (str3 == null || (indexOf = arrayList.indexOf(str3)) == -1) {
                            eh5Var.setHintText((String) null);
                            eh5Var.setHint(sc6.M0(2131747091, null));
                            z28Var.Z[0].setText(sc6.M0(2131742482, null));
                        } else {
                            z28Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str4 = (String) z28Var.Y0.get(h);
                            if (str4 != null) {
                                eh5Var.setHintText(str4.replace('X', (char) 8211));
                                eh5Var.setHint((CharSequence) null);
                            }
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = z28Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            eh5Var.requestFocus();
                            eh5Var.setText(str);
                            eh5Var.setSelection(eh5Var.length());
                        }
                    }
                    z28Var.a1 = false;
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
