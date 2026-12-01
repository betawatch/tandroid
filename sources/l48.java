// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import j$.util.Objects;
import java.util.regex.Pattern;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l48 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final Object b;
    public String c;
    public final /* synthetic */ Object d;

    public l48(un2 un2Var) {
        this.a = (byte) 3;
        this.d = un2Var;
        this.b = Pattern.compile("^[0-9a-fA-F]*$");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b7  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        int i;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((j58) obj2).O0((EditTextBoldCursor) obj, this.c, editable, false);
                break;
            case 1:
                j58 j58Var = (j58) obj2;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                int intValue = ((Integer) editTextBoldCursor.getTag()).intValue();
                int i2 = 0;
                while (true) {
                    if (i2 < editable.length()) {
                        char charAt = editable.charAt(i2);
                        if ((charAt >= '0' && charAt <= '9') || ((charAt >= 'a' && charAt <= 'z') || ((charAt >= 'A' && charAt <= 'Z') || charAt == ' ' || charAt == '\'' || charAt == ',' || charAt == '.' || charAt == '&' || charAt == '-' || charAt == '/'))) {
                            i2++;
                        }
                    } else {
                        z = false;
                    }
                }
                if (z && !j58Var.v0) {
                    editTextBoldCursor.setErrorText(ve6.M0(2131747168, null));
                    break;
                } else {
                    j58Var.u0[intValue] = z;
                    j58Var.O0(editTextBoldCursor, this.c, editable, false);
                    break;
                }
                break;
            case 2:
                ((j58) obj2).O0((EditTextBoldCursor) obj, this.c, editable, false);
                break;
            default:
                un2 un2Var = (un2) obj2;
                vn2 vn2Var = un2Var.f;
                EditTextBoldCursor editTextBoldCursor2 = un2Var.d;
                if (!un2Var.e && this.c != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(this.c.toString(), editable.toString())) {
                    String obj3 = editable.toString();
                    if (obj3.length() > 8) {
                        editTextBoldCursor2.setText(obj3.substring(2, 8).toUpperCase());
                        editTextBoldCursor2.setSelection(8);
                        break;
                    } else if (((Pattern) obj).matcher(editable).find()) {
                        int length = obj3.length();
                        if (length != 3) {
                            if (length == 6) {
                                i = ((int) Long.parseLong(obj3, 16)) - 16777216;
                            } else if (length != 8) {
                                i = vn2Var.l1;
                            } else {
                                parseLong = Long.parseLong(obj3, 16);
                            }
                            if (i == vn2Var.l1) {
                                vn2Var.z0(i, 5);
                                break;
                            }
                        } else {
                            parseLong = Long.parseLong("FF" + obj3.charAt(0) + obj3.charAt(0) + obj3.charAt(1) + obj3.charAt(1) + obj3.charAt(2) + obj3.charAt(2), 16);
                        }
                        i = (int) parseLong;
                        if (i == vn2Var.l1) {
                        }
                    }
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                break;
            default:
                this.c = charSequence.toString();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    public /* synthetic */ l48(j58 j58Var, EditTextBoldCursor editTextBoldCursor, String str, byte b) {
        this.a = b;
        this.d = j58Var;
        this.b = editTextBoldCursor;
        this.c = str;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }
}
