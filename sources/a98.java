// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class a98 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o98 b;

    public /* synthetic */ a98(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                if (!o98Var.a1 && o98Var.U0 != 0 && o98Var.Z[0].length() == o98Var.U0) {
                    o98Var.M.callOnClick();
                    break;
                }
                break;
            default:
                ArrayList arrayList = o98Var.V0;
                HashMap hashMap = o98Var.X0;
                if (!o98Var.a1) {
                    o98Var.a1 = true;
                    String i = sf8.i(o98Var.Z[1].getText().toString(), false);
                    o98Var.Z[1].setText(i);
                    nm5 nm5Var = (nm5) o98Var.Z[2];
                    if (i.length() == 0) {
                        nm5Var.setHintText((String) null);
                        nm5Var.setHint(fi6.M0(2131747014, null));
                        o98Var.Z[0].setText(fi6.M0(2131752093, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str2 = i.substring(i2) + o98Var.Z[2].getText().toString();
                                        o98Var.Z[1].setText(substring);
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
                                str = i.substring(1) + o98Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = o98Var.Z[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(i);
                        if (str3 == null || (indexOf = arrayList.indexOf(str3)) == -1) {
                            nm5Var.setHintText((String) null);
                            nm5Var.setHint(fi6.M0(2131747014, null));
                            o98Var.Z[0].setText(fi6.M0(2131742316, null));
                        } else {
                            o98Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str4 = (String) o98Var.Y0.get(i);
                            if (str4 != null) {
                                nm5Var.setHintText(str4.replace('X', (char) 8211));
                                nm5Var.setHint((CharSequence) null);
                            }
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = o98Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            nm5Var.requestFocus();
                            nm5Var.setText(str);
                            nm5Var.setSelection(nm5Var.length());
                        }
                    }
                    o98Var.a1 = false;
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
