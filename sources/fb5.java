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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class fb5 extends he5 {
    public final /* synthetic */ kb5 n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb5(kb5 kb5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        this.n1 = kb5Var;
        byte b = 0;
        int i = etb.Wg;
        int w0 = etb.w0(null, i, false);
        cub.x(this.b, this.q0, i, null, PorterDuff.Mode.MULTIPLY);
        de5 de5Var = new de5(this, context);
        this.b = de5Var;
        de5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.q0);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        TextView textView = new TextView(getContext());
        if (ae2.W(chat)) {
            textView.setText(ue6.M0(2131743105, null));
        } else {
            textView.setText(ue6.M0(2131742887, null));
        }
        textView.setTextColor(-1);
        byte b2 = 1;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity((ue6.a0 ? 5 : 3) | 48);
        this.b.addView(textView, vxe.d(-2, -2.0f, (ue6.a0 ? 5 : 3) | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(ue6.M0(2131742886, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity((ue6.a0 ? 5 : 3) | 48);
        this.b.addView(textView2, vxe.d(-2, -2.0f, (ue6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.k1 = new TextView[3];
        lnc lncVar = new lnc(context);
        this.h1 = lncVar;
        lncVar.setClipChildren(false);
        lncVar.setOffscreenPageLimit(4);
        lncVar.setClipToPadding(false);
        gl.x3(lncVar, 2130706432);
        lncVar.setAdapter(new ge5(this, b));
        lncVar.setPageMargin(0);
        this.b.addView(lncVar, vxe.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        lncVar.b(new ee5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        this.b.addView(view, vxe.d(or7.E1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, w0}));
        this.b.addView(view2, vxe.d(or7.E1, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        fe5 fe5Var = new fe5(this, getContext());
        this.i1 = fe5Var;
        fe5Var.setMinWidth(gl.M(64.0f));
        fe5Var.setTag(-1);
        fe5Var.setTextSize(1, 14.0f);
        int i3 = etb.eh;
        cub.X(fe5Var, i3, null);
        fe5Var.setGravity(17);
        fe5Var.setTypeface(gl.o());
        fe5Var.setText(ue6.M0(2131742888, null));
        int M = gl.M(6.0f);
        int o = yn2.o(etb.w0(null, i3, false), 76);
        fe5Var.setForeground(etb.i0(M, M, M, M, 0, o, o));
        fe5Var.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
        fe5Var.setOnClickListener(new sd5(this, b2));
        this.b.addView(fe5Var, vxe.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.j1 = linearLayout;
        this.b.addView(linearLayout, vxe.e(-2, 64, 80));
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.k1;
            if (i4 >= textViewArr.length) {
                break;
            }
            textViewArr[i4] = new TextView(context);
            this.k1[i4].setTextSize(1, 12.0f);
            this.k1[i4].setTextColor(-1);
            this.k1[i4].setTypeface(gl.o());
            this.k1[i4].setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            this.k1[i4].setGravity(16);
            this.k1[i4].setSingleLine(true);
            this.j1.addView(this.k1[i4], vxe.o(-2, -1));
            TextView[] textViewArr2 = this.k1;
            if (i4 == 0) {
                textViewArr2[i4].setText(ue6.M0(2131742891, null));
            } else if (i4 == 1) {
                textViewArr2[i4].setText(ue6.M0(2131742889, null));
            } else {
                textViewArr2[i4].setText(ue6.M0(2131742890, null));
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
        int i2 = etb.gh;
        hd hdVar = alertDialog$Builder.a;
        hdVar.J = i2;
        jc5 jc5Var = this.n1.b;
        jc5Var.m2 = false;
        hdVar.S = ue6.M0(2131742965, null);
        if (i == 0) {
            hdVar.U = ue6.M0(jc5Var.P2.b.rtmp_stream ? 2131742968 : 2131742966, null);
        } else {
            if (ae2.W(jc5Var.O2)) {
                hdVar.U = ue6.M0(jc5Var.P2.b.rtmp_stream ? 2131742967 : 2131743096, null);
            } else {
                hdVar.U = ue6.M0(jc5Var.P2.b.rtmp_stream ? 2131742967 : 2131742964, null);
            }
        }
        hdVar.z0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(etb.U(getContext(), etb.w0(null, etb.ei, false), etb.w0(null, etb.fi, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i3 = etb.eh;
        cub.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(ue6.M0(2131742982, null));
        editTextBoldCursor.setImeOptions(6);
        cub.D(editTextBoldCursor, etb.fh, null);
        cub.l(editTextBoldCursor, 30, i3, null);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, vxe.t(-1, 36, 51, 24, 0, 24, 12));
        byte b = 2;
        editTextBoldCursor.setOnEditorActionListener(new bg4(alertDialog$Builder, b));
        hdVar.j(etb.w0(null, etb.Wg, false));
        hdVar.setOnShowListener(new eb5(this, hdVar, editTextBoldCursor, (byte) 1));
        hdVar.setOnDismissListener(new dg4(editTextBoldCursor, b));
        alertDialog$Builder.j(ue6.M0(2131744559, null), new af((Object) this, (Object) editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new ag4(editTextBoldCursor, b));
        hdVar.j(etb.w0(null, etb.lh, false));
        hdVar.show();
        hdVar.o(etb.w0(null, i3, false));
        editTextBoldCursor.requestFocus();
    }
}
