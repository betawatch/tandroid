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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e95 extends fc5 {
    public final /* synthetic */ j95 r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e95(j95 j95Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        this.r1 = j95Var;
        byte b = 0;
        int i = pqb.Wg;
        int w0 = pqb.w0(null, i, false);
        nrb.x(this.b, this.s0, i, null, PorterDuff.Mode.MULTIPLY);
        bc5 bc5Var = new bc5(this, context);
        this.b = bc5Var;
        bc5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.s0);
        ViewGroup viewGroup = this.b;
        int i2 = this.u0;
        viewGroup.setPadding(i2, 0, i2, 0);
        TextView textView = new TextView(getContext());
        if (fd2.W(chat)) {
            textView.setText(sc6.M0(2131743110, null));
        } else {
            textView.setText(sc6.M0(2131742892, null));
        }
        textView.setTextColor(-1);
        byte b2 = 1;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity((sc6.a0 ? 5 : 3) | 48);
        this.b.addView(textView, que.d(-2, -2.0f, (sc6.a0 ? 5 : 3) | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(sc6.M0(2131742891, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity((sc6.a0 ? 5 : 3) | 48);
        this.b.addView(textView2, que.d(-2, -2.0f, (sc6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.o1 = new TextView[3];
        wkc wkcVar = new wkc(context);
        this.l1 = wkcVar;
        wkcVar.setClipChildren(false);
        wkcVar.setOffscreenPageLimit(4);
        wkcVar.setClipToPadding(false);
        gl.x3(wkcVar, 2130706432);
        wkcVar.setAdapter(new ec5(this, b));
        wkcVar.setPageMargin(0);
        this.b.addView(wkcVar, que.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        wkcVar.b(new cc5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        this.b.addView(view, que.d(ep7.E1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, w0}));
        this.b.addView(view2, que.d(ep7.E1, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        dc5 dc5Var = new dc5(this, getContext());
        this.m1 = dc5Var;
        dc5Var.setMinWidth(gl.M(64.0f));
        dc5Var.setTag(-1);
        dc5Var.setTextSize(1, 14.0f);
        int i3 = pqb.eh;
        nrb.X(dc5Var, i3, null);
        dc5Var.setGravity(17);
        dc5Var.setTypeface(gl.o());
        dc5Var.setText(sc6.M0(2131742893, null));
        int M = gl.M(6.0f);
        int o = en2.o(pqb.w0(null, i3, false), 76);
        dc5Var.setForeground(pqb.i0(M, M, M, M, 0, o, o));
        dc5Var.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
        dc5Var.setOnClickListener(new qb5(this, b2));
        this.b.addView(dc5Var, que.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n1 = linearLayout;
        this.b.addView(linearLayout, que.e(-2, 64, 80));
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.o1;
            if (i4 >= textViewArr.length) {
                break;
            }
            textViewArr[i4] = new TextView(context);
            this.o1[i4].setTextSize(1, 12.0f);
            this.o1[i4].setTextColor(-1);
            this.o1[i4].setTypeface(gl.o());
            this.o1[i4].setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            this.o1[i4].setGravity(16);
            this.o1[i4].setSingleLine(true);
            this.n1.addView(this.o1[i4], que.o(-2, -1));
            TextView[] textViewArr2 = this.o1;
            if (i4 == 0) {
                textViewArr2[i4].setText(sc6.M0(2131742896, null));
            } else if (i4 == 1) {
                textViewArr2[i4].setText(sc6.M0(2131742894, null));
            } else {
                textViewArr2[i4].setText(sc6.M0(2131742895, null));
            }
            this.o1[i4].setOnClickListener(new w0(this, i4, (byte) 8));
            i4++;
        }
        if (z) {
            this.l1.setCurrentItem(1);
        }
    }

    public final void F0(int i) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i2 = pqb.gh;
        hd hdVar = alertDialog$Builder.a;
        hdVar.J = i2;
        ha5 ha5Var = this.r1.b;
        ha5Var.q2 = false;
        hdVar.S = sc6.M0(2131742970, null);
        if (i == 0) {
            hdVar.U = sc6.M0(ha5Var.T2.b.rtmp_stream ? 2131742973 : 2131742971, null);
        } else {
            if (fd2.W(ha5Var.S2)) {
                hdVar.U = sc6.M0(ha5Var.T2.b.rtmp_stream ? 2131742972 : 2131743101, null);
            } else {
                hdVar.U = sc6.M0(ha5Var.T2.b.rtmp_stream ? 2131742972 : 2131742969, null);
            }
        }
        hdVar.z0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(pqb.U(getContext(), pqb.w0(null, pqb.ei, false), pqb.w0(null, pqb.fi, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i3 = pqb.eh;
        nrb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(sc6.M0(2131742987, null));
        editTextBoldCursor.setImeOptions(6);
        nrb.D(editTextBoldCursor, pqb.fh, null);
        nrb.l(editTextBoldCursor, 30, i3, null);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, que.t(-1, 36, 51, 24, 0, 24, 12));
        byte b = 2;
        editTextBoldCursor.setOnEditorActionListener(new af4(alertDialog$Builder, b));
        hdVar.j(pqb.w0(null, pqb.Wg, false));
        hdVar.setOnShowListener(new d95(this, hdVar, editTextBoldCursor, (byte) 1));
        hdVar.setOnDismissListener(new cf4(editTextBoldCursor, b));
        alertDialog$Builder.j(sc6.M0(2131744564, null), new af((Object) this, (Object) editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new ze4(editTextBoldCursor, b));
        hdVar.j(pqb.w0(null, pqb.lh, false));
        hdVar.show();
        hdVar.o(pqb.w0(null, i3, false));
        editTextBoldCursor.requestFocus();
    }
}
