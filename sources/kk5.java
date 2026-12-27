// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kk5 extends jn5 {
    public final /* synthetic */ pk5 q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk5(pk5 pk5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        this.q1 = pk5Var;
        byte b = 0;
        int i = fqd.Og;
        int v0 = fqd.v0(null, i, false);
        hrd.x(this.b, this.t0, i, null, PorterDuff.Mode.MULTIPLY);
        fn5 fn5Var = new fn5(this, context);
        this.b = fn5Var;
        fn5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.t0);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        TextView textView = new TextView(getContext());
        if (xg2.W(chat)) {
            textView.setText(oo6.M0(2131742911, null));
        } else {
            textView.setText(oo6.M0(2131742693, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity((oo6.a0 ? 5 : 3) | 48);
        this.b.addView(textView, hyg.d(-2, -2.0f, (oo6.a0 ? 5 : 3) | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(oo6.M0(2131742692, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity((oo6.a0 ? 5 : 3) | 48);
        this.b.addView(textView2, hyg.d(-2, -2.0f, (oo6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.n1 = new TextView[3];
        ane aneVar = new ane(context);
        this.k1 = aneVar;
        aneVar.setClipChildren(false);
        aneVar.setOffscreenPageLimit(4);
        aneVar.setClipToPadding(false);
        an.B3(aneVar, 2130706432);
        aneVar.setAdapter(new in5(this, b));
        aneVar.setPageMargin(0);
        this.b.addView(aneVar, hyg.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        aneVar.b(new gn5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        this.b.addView(view, hyg.d(q28.E1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, v0}));
        this.b.addView(view2, hyg.d(q28.E1, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        hn5 hn5Var = new hn5(this, getContext());
        this.l1 = hn5Var;
        hn5Var.setMinWidth(an.M(64.0f));
        hn5Var.setTag(-1);
        hn5Var.setTextSize(1, 14.0f);
        int i3 = fqd.Wg;
        hrd.X(hn5Var, i3, null);
        hn5Var.setGravity(17);
        hn5Var.setTypeface(an.o());
        hn5Var.setText(oo6.M0(2131742694, null));
        int M = an.M(6.0f);
        int p = fr2.p(fqd.v0(null, i3, false), 76);
        hn5Var.setForeground(fqd.h0(M, M, M, M, 0, p, p));
        hn5Var.setPadding(0, an.M(12.0f), 0, an.M(12.0f));
        hn5Var.setOnClickListener(new s75(this, (byte) 6));
        this.b.addView(hn5Var, hyg.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.m1 = linearLayout;
        this.b.addView(linearLayout, hyg.e(-2, 64, 80));
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.n1;
            if (i4 >= textViewArr.length) {
                break;
            }
            textViewArr[i4] = new TextView(context);
            this.n1[i4].setTextSize(1, 12.0f);
            this.n1[i4].setTextColor(-1);
            this.n1[i4].setTypeface(an.o());
            this.n1[i4].setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
            this.n1[i4].setGravity(16);
            this.n1[i4].setSingleLine(true);
            this.m1.addView(this.n1[i4], hyg.o(-2, -1));
            TextView[] textViewArr2 = this.n1;
            if (i4 == 0) {
                textViewArr2[i4].setText(oo6.M0(2131742697, null));
            } else if (i4 == 1) {
                textViewArr2[i4].setText(oo6.M0(2131742695, null));
            } else {
                textViewArr2[i4].setText(oo6.M0(2131742696, null));
            }
            this.n1[i4].setOnClickListener(new v0(this, i4, (byte) 9));
            i4++;
        }
        if (z) {
            this.k1.setCurrentItem(1);
        }
    }

    public final void A0(int i) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i2 = fqd.Yg;
        df dfVar = alertDialog$Builder.a;
        dfVar.M = i2;
        nl5 nl5Var = this.q1.b;
        nl5Var.p2 = false;
        dfVar.V = oo6.M0(2131742771, null);
        if (i == 0) {
            dfVar.X = oo6.M0(nl5Var.S2.b.rtmp_stream ? 2131742774 : 2131742772, null);
        } else {
            if (xg2.W(nl5Var.R2)) {
                dfVar.X = oo6.M0(nl5Var.S2.b.rtmp_stream ? 2131742773 : 2131742902, null);
            } else {
                dfVar.X = oo6.M0(nl5Var.S2.b.rtmp_stream ? 2131742773 : 2131742770, null);
            }
        }
        dfVar.B0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(fqd.S(getContext(), fqd.v0(null, fqd.Wh, false), fqd.v0(null, fqd.Xh, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i3 = fqd.Wg;
        hrd.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(oo6.M0(2131742788, null));
        editTextBoldCursor.setImeOptions(6);
        hrd.D(editTextBoldCursor, fqd.Xg, null);
        hrd.l(editTextBoldCursor, 30, i3, null);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, an.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, hyg.t(-1, 36, 51, 24, 0, 24, 12));
        byte b = 2;
        editTextBoldCursor.setOnEditorActionListener(new pm4(alertDialog$Builder, b));
        dfVar.k(fqd.v0(null, fqd.Og, false));
        dfVar.setOnShowListener(new ik5(this, dfVar, editTextBoldCursor, (byte) 1));
        dfVar.setOnDismissListener(new rm4(editTextBoldCursor, b));
        alertDialog$Builder.j(oo6.M0(2131744368, null), new wg((Object) this, (Object) editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(oo6.M0(2131752532, null), new om4(editTextBoldCursor, b));
        dfVar.k(fqd.v0(null, fqd.dh, false));
        dfVar.show();
        dfVar.p(fqd.v0(null, i3, false));
        editTextBoldCursor.requestFocus();
    }
}
