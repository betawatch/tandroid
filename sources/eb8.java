// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eb8 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ eb8(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        String str2;
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 0:
                if (mVar.g0 != 0 && editable.length() == mVar.g0) {
                    mVar.O0(false);
                    break;
                }
                break;
            default:
                HashMap hashMap = mVar.c;
                if (!mVar.q0) {
                    mVar.q0 = true;
                    String i = sf8.i(mVar.f[8].getText().toString(), false);
                    mVar.f[8].setText(i);
                    tm5 tm5Var = (tm5) mVar.f[9];
                    if (i.length() == 0) {
                        tm5Var.setHintText((String) null);
                        tm5Var.setHint(ki6.M0(2131746937, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str3 = i.substring(i2) + mVar.f[9].getText().toString();
                                        mVar.f[8].setText(substring);
                                        str = str3;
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
                                str = i.substring(1) + mVar.f[9].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = mVar.f[8];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str4 = (String) hashMap.get(i);
                        if (str4 == null || mVar.a.indexOf(str4) == -1 || (str2 = (String) mVar.d.get(i)) == null) {
                            tm5Var.setHintText((String) null);
                            tm5Var.setHint(ki6.M0(2131746937, null));
                        } else {
                            tm5Var.setHintText(str2.replace('X', (char) 8211));
                            tm5Var.setHint((CharSequence) null);
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = mVar.f[8];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            tm5Var.requestFocus();
                            tm5Var.setText(str);
                            tm5Var.setSelection(tm5Var.length());
                        }
                    }
                    mVar.q0 = false;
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
