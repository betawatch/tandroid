// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import j$.util.Objects;
import java.util.regex.Pattern;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class no2 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final Object b;
    public Object c;
    public final /* synthetic */ ViewGroup d;

    public no2(oo2 oo2Var) {
        this.a = (byte) 0;
        this.d = oo2Var;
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
                oo2 oo2Var = (oo2) viewGroup;
                po2 po2Var = oo2Var.f;
                EditTextBoldCursor editTextBoldCursor = oo2Var.d;
                if (!oo2Var.e && ((String) this.c) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.c).toString(), editable.toString())) {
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
                                i = po2Var.o1;
                            } else {
                                parseLong = Long.parseLong(obj2, 16);
                            }
                            if (i == po2Var.o1) {
                                po2Var.A0(i, 5);
                                break;
                            }
                        } else {
                            parseLong = Long.parseLong("FF" + obj2.charAt(0) + obj2.charAt(0) + obj2.charAt(1) + obj2.charAt(1) + obj2.charAt(2) + obj2.charAt(2), 16);
                        }
                        i = (int) parseLong;
                        if (i == po2Var.o1) {
                        }
                    }
                }
                break;
            default:
                ((ImageView) obj).setVisibility(editable.length() > 0 ? 0 : 8);
                ((uw6) this.c).run();
                ((bm3) viewGroup).scrollTo(0, 0);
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

    public no2(ImageView imageView, uw6 uw6Var, bm3 bm3Var) {
        this.a = (byte) 1;
        this.b = imageView;
        this.c = uw6Var;
        this.d = bm3Var;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }
}
