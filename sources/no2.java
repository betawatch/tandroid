// default package

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class no2 extends FrameLayout {
    public final TextView a;
    public final ko2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final /* synthetic */ qo2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no2(qo2 qo2Var, Context context) {
        super(context);
        this.f = qo2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        addView(textView, euh.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        ko2 ko2Var = new ko2(qo2Var, context);
        this.b = ko2Var;
        addView(ko2Var, euh.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(yle.Z(nm.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(fj6.M0(2131751277, null), 6);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(nm.o());
        editTextBoldCursor.addTextChangedListener(new q00(this));
        editTextBoldCursor.setOnFocusChangeListener(new lu0(this, b));
        editTextBoldCursor.setOnEditorActionListener(new xi(b));
        addView(editTextBoldCursor, euh.e(72, 36, 85));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i == 0) {
            textView.setText(fj6.M0(2131747196, null).toUpperCase());
        } else if (i == 1) {
            textView.setText(fj6.M0(2131747198, null).toUpperCase());
        } else if (i == 2) {
            textView.setText(fj6.M0(2131747199, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        ko2 ko2Var = this.b;
        ko2Var.d = so2.p(ko2Var.e.o1, ex7.d4);
        ko2Var.a();
        ko2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        qo2 qo2Var = this.f;
        if (b == 0) {
            editTextBoldCursor.setText(String.valueOf(Color.red(qo2Var.o1)));
        } else if (b == 1) {
            editTextBoldCursor.setText(String.valueOf(Color.green(qo2Var.o1)));
        } else if (b == 2) {
            editTextBoldCursor.setText(String.valueOf(Color.blue(qo2Var.o1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(52.0f), TLObject.FLAG_30));
    }
}
