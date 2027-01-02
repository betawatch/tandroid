// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fm2 extends LinearLayout {
    public final dm2 a;
    public final dm2 b;
    public final dm2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final /* synthetic */ gm2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm2(gm2 gm2Var, Context context) {
        super(context);
        this.f = gm2Var;
        setOrientation(1);
        setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        dm2 dm2Var = new dm2(gm2Var, context);
        this.a = dm2Var;
        dm2Var.a(0);
        addView(dm2Var, f2i.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        dm2 dm2Var2 = new dm2(gm2Var, context);
        this.b = dm2Var2;
        dm2Var2.a(1);
        addView(dm2Var2, f2i.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        dm2 dm2Var3 = new dm2(gm2Var, context);
        this.c = dm2Var3;
        dm2Var3.a(2);
        addView(dm2Var3, f2i.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, f2i.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(md6.M0(2131747197, null).toUpperCase());
        textView.setTypeface(pm.o());
        linearLayout.addView(textView, f2i.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(eve.Z(pm.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(md6.M0(2131751277, null), 6);
        editTextBoldCursor.setTypeface(pm.o());
        editTextBoldCursor.addTextChangedListener(new em2(this));
        byte b = 3;
        editTextBoldCursor.setOnFocusChangeListener(new xt0(this, b));
        editTextBoldCursor.setOnEditorActionListener(new zi(b));
        linearLayout.addView(editTextBoldCursor, f2i.o(72, 36));
    }
}
