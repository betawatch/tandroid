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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pc5 extends qf5 {
    public final /* synthetic */ uc5 n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc5(uc5 uc5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        this.n1 = uc5Var;
        byte b = 0;
        int i = svb.Ug;
        int x0 = svb.x0(null, i, false);
        qwb.x(this.b, this.q0, i, null, PorterDuff.Mode.MULTIPLY);
        mf5 mf5Var = new mf5(this, context);
        this.b = mf5Var;
        mf5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.q0);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        TextView textView = new TextView(getContext());
        if (se2.W(chat)) {
            textView.setText(fg6.M0(2131743060, null));
        } else {
            textView.setText(fg6.M0(2131742842, null));
        }
        textView.setTextColor(-1);
        byte b2 = 1;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        textView.setGravity((fg6.a0 ? 5 : 3) | 48);
        this.b.addView(textView, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(fg6.M0(2131742841, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity((fg6.a0 ? 5 : 3) | 48);
        this.b.addView(textView2, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.k1 = new TextView[3];
        cqc cqcVar = new cqc(context);
        this.h1 = cqcVar;
        cqcVar.setClipChildren(false);
        cqcVar.setOffscreenPageLimit(4);
        cqcVar.setClipToPadding(false);
        ul.y3(cqcVar, 2130706432);
        cqcVar.setAdapter(new pf5(this, b));
        cqcVar.setPageMargin(0);
        this.b.addView(cqcVar, n0f.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        cqcVar.b(new nf5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{x0, 0}));
        this.b.addView(view, n0f.d(yt7.E1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, x0}));
        this.b.addView(view2, n0f.d(yt7.E1, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        of5 of5Var = new of5(this, getContext());
        this.i1 = of5Var;
        of5Var.setMinWidth(ul.M(64.0f));
        of5Var.setTag(-1);
        of5Var.setTextSize(1, 14.0f);
        int i3 = svb.ch;
        qwb.X(of5Var, i3, null);
        of5Var.setGravity(17);
        of5Var.setTypeface(ul.o());
        of5Var.setText(fg6.M0(2131742843, null));
        int M = ul.M(6.0f);
        int o = qo2.o(svb.x0(null, i3, false), 76);
        of5Var.setForeground(svb.i0(M, M, M, M, 0, o, o));
        of5Var.setPadding(0, ul.M(12.0f), 0, ul.M(12.0f));
        of5Var.setOnClickListener(new bf5(this, b2));
        this.b.addView(of5Var, n0f.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.j1 = linearLayout;
        this.b.addView(linearLayout, n0f.e(-2, 64, 80));
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.k1;
            if (i4 >= textViewArr.length) {
                break;
            }
            textViewArr[i4] = new TextView(context);
            this.k1[i4].setTextSize(1, 12.0f);
            this.k1[i4].setTextColor(-1);
            this.k1[i4].setTypeface(ul.o());
            this.k1[i4].setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
            this.k1[i4].setGravity(16);
            this.k1[i4].setSingleLine(true);
            this.j1.addView(this.k1[i4], n0f.o(-2, -1));
            TextView[] textViewArr2 = this.k1;
            if (i4 == 0) {
                textViewArr2[i4].setText(fg6.M0(2131742846, null));
            } else if (i4 == 1) {
                textViewArr2[i4].setText(fg6.M0(2131742844, null));
            } else {
                textViewArr2[i4].setText(fg6.M0(2131742845, null));
            }
            this.k1[i4].setOnClickListener(new w0(this, i4, (byte) 9));
            i4++;
        }
        if (z) {
            this.h1.setCurrentItem(1);
        }
    }

    public final void z0(int i) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i2 = svb.eh;
        wd wdVar = alertDialog$Builder.a;
        wdVar.J = i2;
        td5 td5Var = this.n1.b;
        td5Var.m2 = false;
        wdVar.S = fg6.M0(2131742920, null);
        if (i == 0) {
            wdVar.U = fg6.M0(td5Var.P2.b.rtmp_stream ? 2131742923 : 2131742921, null);
        } else {
            if (se2.W(td5Var.O2)) {
                wdVar.U = fg6.M0(td5Var.P2.b.rtmp_stream ? 2131742922 : 2131743051, null);
            } else {
                wdVar.U = fg6.M0(td5Var.P2.b.rtmp_stream ? 2131742922 : 2131742919, null);
            }
        }
        wdVar.z0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(svb.U(getContext(), svb.x0(null, svb.ci, false), svb.x0(null, svb.di, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i3 = svb.ch;
        qwb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(fg6.M0(2131742937, null));
        editTextBoldCursor.setImeOptions(6);
        qwb.D(editTextBoldCursor, svb.dh, null);
        qwb.l(editTextBoldCursor, 30, i3, null);
        editTextBoldCursor.setCursorSize(ul.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, ul.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, n0f.t(-1, 36, 51, 24, 0, 24, 12));
        byte b = 2;
        editTextBoldCursor.setOnEditorActionListener(new lh4(alertDialog$Builder, b));
        wdVar.m(svb.x0(null, svb.Ug, false));
        wdVar.setOnShowListener(new oc5(this, wdVar, editTextBoldCursor, (byte) 1));
        wdVar.setOnDismissListener(new nh4(editTextBoldCursor, b));
        alertDialog$Builder.j(fg6.M0(2131744514, null), new qf((Object) this, (Object) editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(fg6.M0(2131752563, null), new kh4(editTextBoldCursor, b));
        wdVar.m(svb.x0(null, svb.jh, false));
        wdVar.show();
        wdVar.r(svb.x0(null, i3, false));
        editTextBoldCursor.requestFocus();
    }
}
