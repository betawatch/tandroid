// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class e98 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s98 b;

    public /* synthetic */ e98(s98 s98Var, byte b) {
        this.a = b;
        this.b = s98Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        s98 s98Var = this.b;
        switch (b) {
            case 0:
                if (!s98Var.a1 && s98Var.U0 != 0 && s98Var.Z[0].length() == s98Var.U0) {
                    s98Var.M.callOnClick();
                    break;
                }
                break;
            default:
                ArrayList arrayList = s98Var.V0;
                HashMap hashMap = s98Var.X0;
                if (!s98Var.a1) {
                    s98Var.a1 = true;
                    String i = wf8.i(s98Var.Z[1].getText().toString(), false);
                    s98Var.Z[1].setText(i);
                    qm5 qm5Var = (qm5) s98Var.Z[2];
                    if (i.length() == 0) {
                        qm5Var.setHintText((String) null);
                        qm5Var.setHint(ii6.M0(2131747014, null));
                        s98Var.Z[0].setText(ii6.M0(2131752093, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str2 = i.substring(i2) + s98Var.Z[2].getText().toString();
                                        s98Var.Z[1].setText(substring);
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
                                str = i.substring(1) + s98Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = s98Var.Z[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(i);
                        if (str3 == null || (indexOf = arrayList.indexOf(str3)) == -1) {
                            qm5Var.setHintText((String) null);
                            qm5Var.setHint(ii6.M0(2131747014, null));
                            s98Var.Z[0].setText(ii6.M0(2131742316, null));
                        } else {
                            s98Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str4 = (String) s98Var.Y0.get(i);
                            if (str4 != null) {
                                qm5Var.setHintText(str4.replace('X', (char) 8211));
                                qm5Var.setHint((CharSequence) null);
                            }
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = s98Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            qm5Var.requestFocus();
                            qm5Var.setText(str);
                            qm5Var.setSelection(qm5Var.length());
                        }
                    }
                    s98Var.a1 = false;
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
