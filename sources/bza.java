// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bza implements TextWatcher {
    public boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ EditTextBoldCursor c;
    public final /* synthetic */ c28 d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ TextView f;

    public bza(int i, EditTextBoldCursor editTextBoldCursor, c28 c28Var, int[] iArr, TextView textView) {
        this.b = i;
        this.c = editTextBoldCursor;
        this.d = c28Var;
        this.e = iArr;
        this.f = textView;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0107  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void afterTextChanged(Editable editable) {
        double d;
        if (this.a) {
            return;
        }
        try {
            d = TextUtils.isEmpty(editable) ? 0.0d : Double.parseDouble(editable.toString());
            try {
                if (d > xi7.s1(this.b).n4.Y2.f() / 1.0E9d) {
                    this.a = true;
                    d = xi7.s1(this.b).n4.Y2.f() / 1.0E9d;
                    this.c.setText(Double.toString(d));
                    EditTextBoldCursor editTextBoldCursor = this.c;
                    editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                    c28 c28Var = this.d;
                    int[] iArr = this.e;
                    int i = -iArr[0];
                    iArr[0] = i;
                    bm.D3(i, c28Var, null);
                } else if (d > 0.0d && d < xi7.s1(this.b).n4.X2.f() / 1.0E9d) {
                    this.a = true;
                    d = xi7.s1(this.b).n4.X2.f() / 1.0E9d;
                    this.c.setText(Double.toString(d));
                    EditTextBoldCursor editTextBoldCursor2 = this.c;
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                    c28 c28Var2 = this.d;
                    int[] iArr2 = this.e;
                    int i2 = -iArr2[0];
                    iArr2[0] = i2;
                    bm.D3(i2, c28Var2, null);
                }
            } catch (Exception unused) {
                this.a = true;
                this.c.setText(d <= 0.0d ? "" : Double.toString(d));
                EditTextBoldCursor editTextBoldCursor3 = this.c;
                editTextBoldCursor3.setSelection(editTextBoldCursor3.getText().length());
                this.a = false;
                this.d.c(this.c.isFocused(), !TextUtils.isEmpty(this.c.getText()));
                TextView textView = this.f;
                if (d != 0.0d) {
                }
            }
        } catch (Exception unused2) {
            d = 0.0d;
        }
        this.a = false;
        this.d.c(this.c.isFocused(), !TextUtils.isEmpty(this.c.getText()));
        TextView textView2 = this.f;
        if (d != 0.0d) {
            textView2.animate().alpha(0.0f).start();
            this.f.setText("");
            return;
        }
        textView2.animate().alpha(1.0f).start();
        TextView textView3 = this.f;
        StringBuilder sb = new StringBuilder("≈");
        lj0.h();
        sb.append(lj0.f("USD", 2, (long) (d * xi7.s1(this.b).n4.k.i * 100.0d), false));
        textView3.setText(sb.toString());
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
