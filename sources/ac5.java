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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ac5 extends cf5 {
    public final /* synthetic */ fc5 n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac5(fc5 fc5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        this.n1 = fc5Var;
        byte b = 0;
        int i = xtb.Wg;
        int w0 = xtb.w0(null, i, false);
        vub.x(this.b, this.q0, i, null, PorterDuff.Mode.MULTIPLY);
        ye5 ye5Var = new ye5(this, context);
        this.b = ye5Var;
        ye5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.q0);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        TextView textView = new TextView(getContext());
        if (ne2.W(chat)) {
            textView.setText(pf6.M0(2131743104, null));
        } else {
            textView.setText(pf6.M0(2131742886, null));
        }
        textView.setTextColor(-1);
        byte b2 = 1;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity((pf6.a0 ? 5 : 3) | 48);
        this.b.addView(textView, tye.d(-2, -2.0f, (pf6.a0 ? 5 : 3) | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(pf6.M0(2131742885, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity((pf6.a0 ? 5 : 3) | 48);
        this.b.addView(textView2, tye.d(-2, -2.0f, (pf6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.k1 = new TextView[3];
        goc gocVar = new goc(context);
        this.h1 = gocVar;
        gocVar.setClipChildren(false);
        gocVar.setOffscreenPageLimit(4);
        gocVar.setClipToPadding(false);
        ol.x3(gocVar, 2130706432);
        gocVar.setAdapter(new bf5(this, b));
        gocVar.setPageMargin(0);
        this.b.addView(gocVar, tye.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        gocVar.b(new ze5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        this.b.addView(view, tye.d(es7.E1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, w0}));
        this.b.addView(view2, tye.d(es7.E1, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        af5 af5Var = new af5(this, getContext());
        this.i1 = af5Var;
        af5Var.setMinWidth(ol.M(64.0f));
        af5Var.setTag(-1);
        af5Var.setTextSize(1, 14.0f);
        int i3 = xtb.eh;
        vub.X(af5Var, i3, null);
        af5Var.setGravity(17);
        af5Var.setTypeface(ol.o());
        af5Var.setText(pf6.M0(2131742887, null));
        int M = ol.M(6.0f);
        int o = lo2.o(xtb.w0(null, i3, false), 76);
        af5Var.setForeground(xtb.i0(M, M, M, M, 0, o, o));
        af5Var.setPadding(0, ol.M(12.0f), 0, ol.M(12.0f));
        af5Var.setOnClickListener(new ne5(this, b2));
        this.b.addView(af5Var, tye.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.j1 = linearLayout;
        this.b.addView(linearLayout, tye.e(-2, 64, 80));
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.k1;
            if (i4 >= textViewArr.length) {
                break;
            }
            textViewArr[i4] = new TextView(context);
            this.k1[i4].setTextSize(1, 12.0f);
            this.k1[i4].setTextColor(-1);
            this.k1[i4].setTypeface(ol.o());
            this.k1[i4].setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
            this.k1[i4].setGravity(16);
            this.k1[i4].setSingleLine(true);
            this.j1.addView(this.k1[i4], tye.o(-2, -1));
            TextView[] textViewArr2 = this.k1;
            if (i4 == 0) {
                textViewArr2[i4].setText(pf6.M0(2131742890, null));
            } else if (i4 == 1) {
                textViewArr2[i4].setText(pf6.M0(2131742888, null));
            } else {
                textViewArr2[i4].setText(pf6.M0(2131742889, null));
            }
            this.k1[i4].setOnClickListener(new w0(this, i4, (byte) 8));
            i4++;
        }
        if (z) {
            this.h1.setCurrentItem(1);
        }
    }

    public final void z0(int i) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i2 = xtb.gh;
        pd pdVar = alertDialog$Builder.a;
        pdVar.J = i2;
        ed5 ed5Var = this.n1.b;
        ed5Var.m2 = false;
        pdVar.S = pf6.M0(2131742964, null);
        if (i == 0) {
            pdVar.U = pf6.M0(ed5Var.P2.b.rtmp_stream ? 2131742967 : 2131742965, null);
        } else {
            if (ne2.W(ed5Var.O2)) {
                pdVar.U = pf6.M0(ed5Var.P2.b.rtmp_stream ? 2131742966 : 2131743095, null);
            } else {
                pdVar.U = pf6.M0(ed5Var.P2.b.rtmp_stream ? 2131742966 : 2131742963, null);
            }
        }
        pdVar.z0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(xtb.U(getContext(), xtb.w0(null, xtb.ei, false), xtb.w0(null, xtb.fi, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i3 = xtb.eh;
        vub.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(pf6.M0(2131742981, null));
        editTextBoldCursor.setImeOptions(6);
        vub.D(editTextBoldCursor, xtb.fh, null);
        vub.l(editTextBoldCursor, 30, i3, null);
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, ol.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, tye.t(-1, 36, 51, 24, 0, 24, 12));
        byte b = 2;
        editTextBoldCursor.setOnEditorActionListener(new xg4(alertDialog$Builder, b));
        pdVar.j(xtb.w0(null, xtb.Wg, false));
        pdVar.setOnShowListener(new zb5(this, pdVar, editTextBoldCursor, (byte) 1));
        pdVar.setOnDismissListener(new zg4(editTextBoldCursor, b));
        alertDialog$Builder.j(pf6.M0(2131744558, null), new jf((Object) this, (Object) editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(pf6.M0(2131752562, null), new wg4(editTextBoldCursor, b));
        pdVar.j(xtb.w0(null, xtb.lh, false));
        pdVar.show();
        pdVar.o(xtb.w0(null, i3, false));
        editTextBoldCursor.requestFocus();
    }
}
