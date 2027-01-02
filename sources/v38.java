// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v38 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i48 b;

    public /* synthetic */ v38(i48 i48Var, byte b) {
        this.a = b;
        this.b = i48Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        i48 i48Var = this.b;
        switch (b) {
            case 0:
                if (!i48Var.d1 && i48Var.X0 != 0 && i48Var.c0[0].length() == i48Var.X0) {
                    i48Var.P.callOnClick();
                    break;
                }
                break;
            default:
                ArrayList arrayList = i48Var.Y0;
                HashMap hashMap = i48Var.a1;
                if (!i48Var.d1) {
                    i48Var.d1 = true;
                    String i = x98.i(i48Var.c0[1].getText().toString(), false);
                    i48Var.c0[1].setText(i);
                    th5 th5Var = (th5) i48Var.c0[2];
                    if (i.length() == 0) {
                        th5Var.setHintText((String) null);
                        th5Var.setHint(md6.M0(2131746904, null));
                        i48Var.c0[0].setText(md6.M0(2131752057, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str2 = i.substring(i2) + i48Var.c0[2].getText().toString();
                                        i48Var.c0[1].setText(substring);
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
                                str = i.substring(1) + i48Var.c0[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = i48Var.c0[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(i);
                        if (str3 == null || (indexOf = arrayList.indexOf(str3)) == -1) {
                            th5Var.setHintText((String) null);
                            th5Var.setHint(md6.M0(2131746904, null));
                            i48Var.c0[0].setText(md6.M0(2131742106, null));
                        } else {
                            i48Var.c0[0].setText((CharSequence) arrayList.get(indexOf));
                            String str4 = (String) i48Var.b1.get(i);
                            if (str4 != null) {
                                th5Var.setHintText(str4.replace('X', (char) 8211));
                                th5Var.setHint((CharSequence) null);
                            }
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = i48Var.c0[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            th5Var.requestFocus();
                            th5Var.setText(str);
                            th5Var.setSelection(th5Var.length());
                        }
                    }
                    i48Var.d1 = false;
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
