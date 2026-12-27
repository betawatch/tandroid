// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import j$.util.Objects;
import java.util.regex.Pattern;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cr2 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final Object b;
    public Object c;
    public final /* synthetic */ ViewGroup d;

    public cr2(dr2 dr2Var) {
        this.a = (byte) 0;
        this.d = dr2Var;
        this.b = Pattern.compile("^[0-9a-fA-F]*$");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d4  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        int i;
        byte b = this.a;
        ViewGroup viewGroup = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                dr2 dr2Var = (dr2) viewGroup;
                er2 er2Var = dr2Var.f;
                EditTextBoldCursor editTextBoldCursor = dr2Var.d;
                if (!dr2Var.e && ((String) this.c) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.c).toString(), editable.toString())) {
                    String obj2 = editable.toString();
                    if (obj2.length() > 8) {
                        editTextBoldCursor.setText(obj2.substring(2, 8).toUpperCase());
                        editTextBoldCursor.setSelection(8);
                        break;
                    } else if (((Pattern) obj).matcher(editable).find()) {
                        int length = obj2.length();
                        if (length != 3) {
                            if (length == 6) {
                                i = ((int) Long.parseLong(obj2, 16)) - 16777216;
                            } else if (length != 8) {
                                i = er2Var.o1;
                            } else {
                                parseLong = Long.parseLong(obj2, 16);
                            }
                            if (i == er2Var.o1) {
                                er2Var.A0(i, 5);
                                break;
                            }
                        } else {
                            parseLong = Long.parseLong("FF" + obj2.charAt(0) + obj2.charAt(0) + obj2.charAt(1) + obj2.charAt(1) + obj2.charAt(2) + obj2.charAt(2), 16);
                        }
                        i = (int) parseLong;
                        if (i == er2Var.o1) {
                        }
                    }
                }
                break;
            default:
                ((ImageView) obj).setVisibility(editable.length() > 0 ? 0 : 8);
                ((q37) this.c).run();
                ((zo3) viewGroup).scrollTo(0, 0);
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                this.c = charSequence.toString();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    public cr2(ImageView imageView, q37 q37Var, zo3 zo3Var) {
        this.a = (byte) 1;
        this.b = imageView;
        this.c = q37Var;
        this.d = zo3Var;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }
}
