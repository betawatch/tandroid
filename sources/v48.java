// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v48 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j58 b;

    public /* synthetic */ v48(j58 j58Var, byte b) {
        this.a = b;
        this.b = j58Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        j58 j58Var = this.b;
        switch (b) {
            case 0:
                if (!j58Var.a1 && j58Var.U0 != 0 && j58Var.Z[0].length() == j58Var.U0) {
                    j58Var.M.callOnClick();
                    break;
                }
                break;
            default:
                ArrayList arrayList = j58Var.V0;
                HashMap hashMap = j58Var.X0;
                if (!j58Var.a1) {
                    j58Var.a1 = true;
                    String h = ob8.h(j58Var.Z[1].getText().toString(), false);
                    j58Var.Z[1].setText(h);
                    gj5 gj5Var = (gj5) j58Var.Z[2];
                    if (h.length() == 0) {
                        gj5Var.setHintText((String) null);
                        gj5Var.setHint(ve6.M0(2131747091, null));
                        j58Var.Z[0].setText(ve6.M0(2131752091, null));
                    } else {
                        int i = 4;
                        if (h.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring = h.substring(0, i);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str2 = h.substring(i) + j58Var.Z[2].getText().toString();
                                        j58Var.Z[1].setText(substring);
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
                                str = h.substring(1) + j58Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = j58Var.Z[1];
                                h = h.substring(0, 1);
                                editTextBoldCursor.setText(h);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(h);
                        if (str3 == null || (indexOf = arrayList.indexOf(str3)) == -1) {
                            gj5Var.setHintText((String) null);
                            gj5Var.setHint(ve6.M0(2131747091, null));
                            j58Var.Z[0].setText(ve6.M0(2131742409, null));
                        } else {
                            j58Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str4 = (String) j58Var.Y0.get(h);
                            if (str4 != null) {
                                gj5Var.setHintText(str4.replace('X', (char) 8211));
                                gj5Var.setHint((CharSequence) null);
                            }
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = j58Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            gj5Var.requestFocus();
                            gj5Var.setText(str);
                            gj5Var.setSelection(gj5Var.length());
                        }
                    }
                    j58Var.a1 = false;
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
