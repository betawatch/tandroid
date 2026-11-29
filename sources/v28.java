// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v28 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j38 b;

    public /* synthetic */ v28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                if (!j38Var.a1 && j38Var.U0 != 0 && j38Var.Z[0].length() == j38Var.U0) {
                    j38Var.M.callOnClick();
                    break;
                }
                break;
            default:
                ArrayList arrayList = j38Var.V0;
                HashMap hashMap = j38Var.X0;
                if (!j38Var.a1) {
                    j38Var.a1 = true;
                    String h = o98.h(j38Var.Z[1].getText().toString(), false);
                    j38Var.Z[1].setText(h);
                    zh5 zh5Var = (zh5) j38Var.Z[2];
                    if (h.length() == 0) {
                        zh5Var.setHintText((String) null);
                        zh5Var.setHint(nd6.M0(2131747067, null));
                        j38Var.Z[0].setText(nd6.M0(2131752067, null));
                    } else {
                        int i = 4;
                        if (h.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring = h.substring(0, i);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str2 = h.substring(i) + j38Var.Z[2].getText().toString();
                                        j38Var.Z[1].setText(substring);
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
                                str = h.substring(1) + j38Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = j38Var.Z[1];
                                h = h.substring(0, 1);
                                editTextBoldCursor.setText(h);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(h);
                        if (str3 == null || (indexOf = arrayList.indexOf(str3)) == -1) {
                            zh5Var.setHintText((String) null);
                            zh5Var.setHint(nd6.M0(2131747067, null));
                            j38Var.Z[0].setText(nd6.M0(2131742458, null));
                        } else {
                            j38Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str4 = (String) j38Var.Y0.get(h);
                            if (str4 != null) {
                                zh5Var.setHintText(str4.replace('X', (char) 8211));
                                zh5Var.setHint((CharSequence) null);
                            }
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = j38Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            zh5Var.requestFocus();
                            zh5Var.setText(str);
                            zh5Var.setSelection(zh5Var.length());
                        }
                    }
                    j38Var.a1 = false;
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
