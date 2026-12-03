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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class bc5 extends df5 {
    public final /* synthetic */ gc5 n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc5(gc5 gc5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        this.n1 = gc5Var;
        byte b = 0;
        int i = wtb.Wg;
        int w0 = wtb.w0(null, i, false);
        uub.x(this.b, this.q0, i, null, PorterDuff.Mode.MULTIPLY);
        ze5 ze5Var = new ze5(this, context);
        this.b = ze5Var;
        ze5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.q0);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        TextView textView = new TextView(getContext());
        if (oe2.W(chat)) {
            textView.setText(qf6.M0(2131743102, null));
        } else {
            textView.setText(qf6.M0(2131742884, null));
        }
        textView.setTextColor(-1);
        byte b2 = 1;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setGravity((qf6.a0 ? 5 : 3) | 48);
        this.b.addView(textView, sye.d(-2, -2.0f, (qf6.a0 ? 5 : 3) | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(qf6.M0(2131742883, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity((qf6.a0 ? 5 : 3) | 48);
        this.b.addView(textView2, sye.d(-2, -2.0f, (qf6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.k1 = new TextView[3];
        goc gocVar = new goc(context);
        this.h1 = gocVar;
        gocVar.setClipChildren(false);
        gocVar.setOffscreenPageLimit(4);
        gocVar.setClipToPadding(false);
        pl.y3(gocVar, 2130706432);
        gocVar.setAdapter(new cf5(this, b));
        gocVar.setPageMargin(0);
        this.b.addView(gocVar, sye.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        gocVar.b(new af5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        this.b.addView(view, sye.d(es7.E1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, w0}));
        this.b.addView(view2, sye.d(es7.E1, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        bf5 bf5Var = new bf5(this, getContext());
        this.i1 = bf5Var;
        bf5Var.setMinWidth(pl.M(64.0f));
        bf5Var.setTag(-1);
        bf5Var.setTextSize(1, 14.0f);
        int i3 = wtb.eh;
        uub.X(bf5Var, i3, null);
        bf5Var.setGravity(17);
        bf5Var.setTypeface(pl.o());
        bf5Var.setText(qf6.M0(2131742885, null));
        int M = pl.M(6.0f);
        int o = mo2.o(wtb.w0(null, i3, false), 76);
        bf5Var.setForeground(wtb.i0(M, M, M, M, 0, o, o));
        bf5Var.setPadding(0, pl.M(12.0f), 0, pl.M(12.0f));
        bf5Var.setOnClickListener(new oe5(this, b2));
        this.b.addView(bf5Var, sye.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.j1 = linearLayout;
        this.b.addView(linearLayout, sye.e(-2, 64, 80));
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.k1;
            if (i4 >= textViewArr.length) {
                break;
            }
            textViewArr[i4] = new TextView(context);
            this.k1[i4].setTextSize(1, 12.0f);
            this.k1[i4].setTextColor(-1);
            this.k1[i4].setTypeface(pl.o());
            this.k1[i4].setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
            this.k1[i4].setGravity(16);
            this.k1[i4].setSingleLine(true);
            this.j1.addView(this.k1[i4], sye.o(-2, -1));
            TextView[] textViewArr2 = this.k1;
            if (i4 == 0) {
                textViewArr2[i4].setText(qf6.M0(2131742888, null));
            } else if (i4 == 1) {
                textViewArr2[i4].setText(qf6.M0(2131742886, null));
            } else {
                textViewArr2[i4].setText(qf6.M0(2131742887, null));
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
        int i2 = wtb.gh;
        qd qdVar = alertDialog$Builder.a;
        qdVar.J = i2;
        fd5 fd5Var = this.n1.b;
        fd5Var.m2 = false;
        qdVar.S = qf6.M0(2131742962, null);
        if (i == 0) {
            qdVar.U = qf6.M0(fd5Var.P2.b.rtmp_stream ? 2131742965 : 2131742963, null);
        } else {
            if (oe2.W(fd5Var.O2)) {
                qdVar.U = qf6.M0(fd5Var.P2.b.rtmp_stream ? 2131742964 : 2131743093, null);
            } else {
                qdVar.U = qf6.M0(fd5Var.P2.b.rtmp_stream ? 2131742964 : 2131742961, null);
            }
        }
        qdVar.z0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(wtb.U(getContext(), wtb.w0(null, wtb.ei, false), wtb.w0(null, wtb.fi, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i3 = wtb.eh;
        uub.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(qf6.M0(2131742979, null));
        editTextBoldCursor.setImeOptions(6);
        uub.D(editTextBoldCursor, wtb.fh, null);
        uub.l(editTextBoldCursor, 30, i3, null);
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, pl.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, sye.t(-1, 36, 51, 24, 0, 24, 12));
        byte b = 2;
        editTextBoldCursor.setOnEditorActionListener(new xg4(alertDialog$Builder, b));
        qdVar.j(wtb.w0(null, wtb.Wg, false));
        qdVar.setOnShowListener(new ac5(this, qdVar, editTextBoldCursor, (byte) 1));
        qdVar.setOnDismissListener(new zg4(editTextBoldCursor, b));
        alertDialog$Builder.j(qf6.M0(2131744556, null), new kf((Object) this, (Object) editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new wg4(editTextBoldCursor, b));
        qdVar.j(wtb.w0(null, wtb.lh, false));
        qdVar.show();
        qdVar.o(wtb.w0(null, i3, false));
        editTextBoldCursor.requestFocus();
    }
}
