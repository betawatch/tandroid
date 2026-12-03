// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class m58 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b68 b;

    public /* synthetic */ m58(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                if (!b68Var.a1 && b68Var.U0 != 0 && b68Var.Z[0].length() == b68Var.U0) {
                    b68Var.M.callOnClick();
                    break;
                }
                break;
            default:
                ArrayList arrayList = b68Var.V0;
                HashMap hashMap = b68Var.X0;
                if (!b68Var.a1) {
                    b68Var.a1 = true;
                    String i = fc8.i(b68Var.Z[1].getText().toString(), false);
                    b68Var.Z[1].setText(i);
                    bk5 bk5Var = (bk5) b68Var.Z[2];
                    if (i.length() == 0) {
                        bk5Var.setHintText((String) null);
                        bk5Var.setHint(qf6.M0(2131747086, null));
                        b68Var.Z[0].setText(qf6.M0(2131752091, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str2 = i.substring(i2) + b68Var.Z[2].getText().toString();
                                        b68Var.Z[1].setText(substring);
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
                                str = i.substring(1) + b68Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = b68Var.Z[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(i);
                        if (str3 == null || (indexOf = arrayList.indexOf(str3)) == -1) {
                            bk5Var.setHintText((String) null);
                            bk5Var.setHint(qf6.M0(2131747086, null));
                            b68Var.Z[0].setText(qf6.M0(2131742400, null));
                        } else {
                            b68Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str4 = (String) b68Var.Y0.get(i);
                            if (str4 != null) {
                                bk5Var.setHintText(str4.replace('X', (char) 8211));
                                bk5Var.setHint((CharSequence) null);
                            }
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = b68Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            bk5Var.requestFocus();
                            bk5Var.setText(str);
                            bk5Var.setSelection(bk5Var.length());
                        }
                    }
                    b68Var.a1 = false;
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
