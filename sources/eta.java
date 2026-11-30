// default package

import android.content.Context;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class eta extends oy0 {
    public static final /* synthetic */ int Y1 = 0;
    public final ie0 S1;
    public final LinearLayout T1;
    public final LinearLayout U1;
    public boolean V1;
    public boolean W1;
    public ccc X1;

    public eta(final Context context, final int i, final kqb kqbVar, final y0 y0Var) {
        super(1, kqbVar, context, true);
        this.a = i;
        this.u1 = 0.2f;
        this.Q0 = true;
        this.R0 = true;
        ie0 ie0Var = new ie0(context, i, oj.b, kqbVar);
        this.S1 = ie0Var;
        ie0Var.setScaleX(0.6f);
        ie0Var.setScaleY(0.6f);
        ie0Var.setAlpha(0.0f);
        this.c.addView(ie0Var, 0, que.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        g1f.a(ie0Var);
        ie0Var.setOnClickListener(new ky(context, kqbVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = ce7.s1(i).m5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.dice6);
        linearLayout.addView(imageView, que.t(80, 80, 1, 0, 0, 0, 8));
        int i2 = pqb.j5;
        TextView b = y2f.b(context, 20.0f, i2, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131744887, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) sc6.M0(2131744886, null));
        spannableStringBuilder.setSpan(new ia6(kqbVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, que.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = y2f.b(context, 14.0f, i2, false, null);
        ck9.q(b2, 17, null, 2131744888);
        linearLayout.addView(b2, que.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = y2f.b(context, 14.0f, pqb.L6, true, null);
        b3.setText(sc6.M0(2131744890, null));
        linearLayout2.addView(b3, que.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        xlb xlbVar = new xlb(context, kqbVar);
        linearLayout2.addView(xlbVar, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        xlbVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        xlbVar.addView(tableRow2);
        ot otVar = new ot((Object) context, (Object) new int[]{R.drawable.dice1, R.drawable.dice2, R.drawable.dice3, R.drawable.dice4, R.drawable.dice5, R.drawable.dice6, R.drawable.dice6}, (Object) kqbVar, (Object) xlbVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) otVar.h(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) otVar.h(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) otVar.h(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) otVar.h(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) otVar.h(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) otVar.h(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) otVar.h(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = y2f.b(context, 14.0f, pqb.y6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        fn2 fn2Var = new fn2(R.drawable.dice6, 0);
        fn2Var.d = false;
        fn2Var.I = 0.8f;
        fn2Var.J = 0.8f;
        spannableStringBuilder2.setSpan(fn2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(gl.J2(sc6.M0(2131744889, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, que.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, que.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.U1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(gl.M(42.0f), gl.M(0.0f), gl.M(42.0f), gl.M(7.0f));
        linearLayout3.setClipToPadding(false);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        final hw7 hw7Var = new hw7(context, kqbVar);
        hw7Var.setForceForceUseCenter(true);
        hw7Var.setText(sc6.M0(2131744891, null));
        hw7Var.setLeftPadding(gl.M(36.0f));
        nrb.X(editTextBoldCursor, pqb.G6, kqbVar);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = gl.M(16.0f);
        editTextBoldCursor.setPadding(gl.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        nrb.C(editTextBoldCursor, pqb.lg, kqbVar);
        nrb.l(editTextBoldCursor, 36, pqb.mg, kqbVar);
        editTextBoldCursor.setGravity(sc6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new rt0(hw7Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(R.drawable.diamond);
        linearLayout4.addView(imageView2, que.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, que.p(-1, -2, 1.0f, ep7.D1));
        hw7Var.e(editTextBoldCursor);
        hw7Var.addView(linearLayout4, que.e(-1, -2, 48));
        linearLayout3.addView(hw7Var, que.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        nrb.X(textView, pqb.A6, null);
        hw7Var.addView(textView, que.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(b2b.J0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        di0.h();
        sb.append(di0.f("USD", 2, (long) ((j / 1.0E9d) * ce7.s1(i).l4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        final int[] iArr = {2};
        hw7Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new dta(i, editTextBoldCursor, hw7Var, iArr, textView));
        r rVar = new r(context, kqbVar, editTextBoldCursor);
        long[] jArr = ce7.s1(i).V3;
        int i3 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i4 = 3;
            if (i3 >= (length2 + 2) / 3) {
                d51 d51Var = new d51(kqbVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                fn2 fn2Var2 = new fn2(R.drawable.mini_roll, 0);
                fn2Var2.s = gl.M(f);
                spannableStringBuilder3.setSpan(fn2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) sc6.M0(2131744892, null));
                d51Var.i(spannableStringBuilder3, false, true);
                d51Var.setOnClickListener(new View.OnClickListener() { // from class: cta
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                        Editable text = editTextBoldCursor2.getText();
                        try {
                            double parseDouble = TextUtils.isEmpty(text) ? 0.0d : Double.parseDouble(text.toString());
                            int i5 = i;
                            double f2 = ce7.s1(i5).l4.V2.f() / 1.0E9d;
                            hw7 hw7Var2 = hw7Var;
                            int[] iArr2 = iArr;
                            if (parseDouble > f2) {
                                editTextBoldCursor2.setText(Double.toString(ce7.s1(i5).l4.V2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i6 = -iArr2[0];
                                iArr2[0] = i6;
                                gl.B3(i6, hw7Var2, null);
                                return;
                            }
                            if (TextUtils.isEmpty(text) || parseDouble >= ce7.s1(i5).l4.U2.f() / 1.0E9d) {
                                if (wza.v(i5, true).f.toDouble() < parseDouble) {
                                    new hkb(context, kqbVar, nj.j((long) (parseDouble * 1.0E9d), oj.b), new jc((byte) 10));
                                    return;
                                } else {
                                    y0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                                    eta.this.dismiss();
                                    return;
                                }
                            }
                            editTextBoldCursor2.setText(Double.toString(ce7.s1(i5).l4.U2.f() / 1.0E9d));
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                            int i7 = -iArr2[0];
                            iArr2[0] = i7;
                            gl.B3(i7, hw7Var2, null);
                        } catch (Exception unused) {
                        }
                    }
                });
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(d51Var, que.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i5 = this.u0;
                viewGroup.addView(frameLayout, que.f(-2.0f, -1, 87, i5, 0, i5, 0));
                l99 l99Var = this.n1;
                int i6 = this.u0;
                l99Var.setPadding(i6, 0, i6, gl.M(68.0f));
                this.X1.O(false);
                return;
            }
            LinearLayout j2 = ck9.j(context, 0);
            int i7 = 0;
            float f2 = f;
            while (true) {
                int i8 = i3 * 3;
                if (i7 < Math.min(i4, jArr.length - i8)) {
                    j2.addView((View) rVar.a(Long.valueOf(jArr[i8 + i7])), que.q(0, 26, 1.0f, ep7.w1, 0, 0, i7 == 2 ? 0 : 6, 0));
                    i7++;
                    i4 = 3;
                }
            }
            this.U1.addView(j2, que.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
            i3++;
            f = f2;
        }
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, false, new jl8(this, (byte) 22), this.J0);
        this.X1 = cccVar;
        return cccVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return sc6.M0(2131744887, null);
    }

    @Override // nx0
    public final boolean U(float f, float f2) {
        ie0 ie0Var = this.S1;
        if (f < ie0Var.getX() || f > ie0Var.getX() + ie0Var.getWidth() || f2 < ie0Var.getY() || f2 > ie0Var.getY() + ie0Var.getHeight()) {
            return super.U(f, f2);
        }
        return false;
    }

    public final void Z0() {
        boolean z = (!this.V1 || this.J || this.d) ? false : true;
        if (this.W1 != z) {
            this.W1 = z;
            ie0 ie0Var = this.S1;
            if (ie0Var != null) {
                ie0Var.setEnabled(z);
                ie0Var.setClickable(z);
                km8.s(ie0Var.animate().scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f), z ? 1.0f : 0.0f, 180L);
            }
        }
    }

    @Override // nx0
    public final void d0(float f) {
        super.d0(f);
        Z0();
    }

    @Override // nx0
    public final void k0() {
        this.V1 = false;
        Z0();
    }

    @Override // nx0
    public final void x() {
        this.V1 = true;
        Z0();
    }
}
