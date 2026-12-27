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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mk5 extends ln5 {
    public final /* synthetic */ rk5 q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk5(rk5 rk5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        this.q1 = rk5Var;
        byte b = 0;
        int i = ord.Og;
        int v0 = ord.v0(null, i, false);
        qsd.x(this.b, this.t0, i, null, PorterDuff.Mode.MULTIPLY);
        hn5 hn5Var = new hn5(this, context);
        this.b = hn5Var;
        hn5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.t0);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        TextView textView = new TextView(getContext());
        if (yg2.W(chat)) {
            textView.setText(qo6.M0(2131742911, null));
        } else {
            textView.setText(qo6.M0(2131742693, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity((qo6.a0 ? 5 : 3) | 48);
        this.b.addView(textView, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(qo6.M0(2131742692, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity((qo6.a0 ? 5 : 3) | 48);
        this.b.addView(textView2, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.n1 = new TextView[3];
        poe poeVar = new poe(context);
        this.k1 = poeVar;
        poeVar.setClipChildren(false);
        poeVar.setOffscreenPageLimit(4);
        poeVar.setClipToPadding(false);
        an.B3(poeVar, 2130706432);
        poeVar.setAdapter(new kn5(this, b));
        poeVar.setPageMargin(0);
        this.b.addView(poeVar, tzg.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        poeVar.b(new in5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        this.b.addView(view, tzg.d(e38.E1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, v0}));
        this.b.addView(view2, tzg.d(e38.E1, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        jn5 jn5Var = new jn5(this, getContext());
        this.l1 = jn5Var;
        jn5Var.setMinWidth(an.M(64.0f));
        jn5Var.setTag(-1);
        jn5Var.setTextSize(1, 14.0f);
        int i3 = ord.Wg;
        qsd.X(jn5Var, i3, null);
        jn5Var.setGravity(17);
        jn5Var.setTypeface(an.o());
        jn5Var.setText(qo6.M0(2131742694, null));
        int M = an.M(6.0f);
        int p = gr2.p(ord.v0(null, i3, false), 76);
        jn5Var.setForeground(ord.h0(M, M, M, M, 0, p, p));
        jn5Var.setPadding(0, an.M(12.0f), 0, an.M(12.0f));
        jn5Var.setOnClickListener(new t75(this, (byte) 6));
        this.b.addView(jn5Var, tzg.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.m1 = linearLayout;
        this.b.addView(linearLayout, tzg.e(-2, 64, 80));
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
            this.m1.addView(this.n1[i4], tzg.o(-2, -1));
            TextView[] textViewArr2 = this.n1;
            if (i4 == 0) {
                textViewArr2[i4].setText(qo6.M0(2131742697, null));
            } else if (i4 == 1) {
                textViewArr2[i4].setText(qo6.M0(2131742695, null));
            } else {
                textViewArr2[i4].setText(qo6.M0(2131742696, null));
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
        int i2 = ord.Yg;
        df dfVar = alertDialog$Builder.a;
        dfVar.M = i2;
        pl5 pl5Var = this.q1.b;
        pl5Var.p2 = false;
        dfVar.V = qo6.M0(2131742771, null);
        if (i == 0) {
            dfVar.X = qo6.M0(pl5Var.S2.b.rtmp_stream ? 2131742774 : 2131742772, null);
        } else {
            if (yg2.W(pl5Var.R2)) {
                dfVar.X = qo6.M0(pl5Var.S2.b.rtmp_stream ? 2131742773 : 2131742902, null);
            } else {
                dfVar.X = qo6.M0(pl5Var.S2.b.rtmp_stream ? 2131742773 : 2131742770, null);
            }
        }
        dfVar.B0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(ord.S(getContext(), ord.v0(null, ord.Wh, false), ord.v0(null, ord.Xh, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i3 = ord.Wg;
        qsd.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(qo6.M0(2131742788, null));
        editTextBoldCursor.setImeOptions(6);
        qsd.D(editTextBoldCursor, ord.Xg, null);
        qsd.l(editTextBoldCursor, 30, i3, null);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, an.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, tzg.t(-1, 36, 51, 24, 0, 24, 12));
        byte b = 2;
        editTextBoldCursor.setOnEditorActionListener(new qm4(alertDialog$Builder, b));
        dfVar.k(ord.v0(null, ord.Og, false));
        dfVar.setOnShowListener(new kk5(this, dfVar, editTextBoldCursor, (byte) 1));
        dfVar.setOnDismissListener(new sm4(editTextBoldCursor, b));
        alertDialog$Builder.j(qo6.M0(2131744368, null), new wg((Object) this, (Object) editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(qo6.M0(2131752532, null), new pm4(editTextBoldCursor, b));
        dfVar.k(ord.v0(null, ord.dh, false));
        dfVar.show();
        dfVar.p(ord.v0(null, i3, false));
        editTextBoldCursor.requestFocus();
    }
}
