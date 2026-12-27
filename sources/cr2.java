// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cr2 extends LinearLayout {
    public final ar2 a;
    public final ar2 b;
    public final ar2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final /* synthetic */ dr2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr2(dr2 dr2Var, Context context) {
        super(context);
        this.f = dr2Var;
        setOrientation(1);
        setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        ar2 ar2Var = new ar2(dr2Var, context);
        this.a = ar2Var;
        ar2Var.a(0);
        addView(ar2Var, hyg.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        ar2 ar2Var2 = new ar2(dr2Var, context);
        this.b = ar2Var2;
        ar2Var2.a(1);
        addView(ar2Var2, hyg.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        ar2 ar2Var3 = new ar2(dr2Var, context);
        this.c = ar2Var3;
        ar2Var3.a(2);
        addView(ar2Var3, hyg.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, hyg.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(oo6.M0(2131747230, null).toUpperCase());
        textView.setTypeface(an.o());
        linearLayout.addView(textView, hyg.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(fqd.Z(an.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(oo6.M0(2131751277, null), 6);
        editTextBoldCursor.setTypeface(an.o());
        editTextBoldCursor.addTextChangedListener(new br2(this));
        byte b = 3;
        editTextBoldCursor.setOnFocusChangeListener(new lv0(this, b));
        editTextBoldCursor.setOnEditorActionListener(new gj(b));
        linearLayout.addView(editTextBoldCursor, hyg.o(72, 36));
    }
}
