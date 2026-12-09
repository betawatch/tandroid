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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cza extends wz0 {
    public static final /* synthetic */ int U1 = 0;
    public final qf0 O1;
    public final LinearLayout P1;
    public final LinearLayout Q1;
    public boolean R1;
    public boolean S1;
    public bic T1;

    public cza(final Context context, final int i, final iwb iwbVar, final y0 y0Var) {
        super(1, iwbVar, context, true);
        this.a = i;
        this.q1 = 0.2f;
        this.O0 = true;
        this.P0 = true;
        qf0 qf0Var = new qf0(context, i, jk.b, iwbVar);
        this.O1 = qf0Var;
        qf0Var.setScaleX(0.6f);
        qf0Var.setScaleY(0.6f);
        qf0Var.setAlpha(0.0f);
        this.c.addView(qf0Var, 0, k1f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        w7f.a(qf0Var);
        qf0Var.setOnClickListener(new vz(context, iwbVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = xi7.s1(i).q5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.dice6);
        linearLayout.addView(imageView, k1f.t(80, 80, 1, 0, 0, 0, 8));
        int i2 = nwb.j5;
        TextView b = n9f.b(context, 20.0f, i2, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131744828, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) kh6.M0(2131744827, null));
        spannableStringBuilder.setSpan(new af6(iwbVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, k1f.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = n9f.b(context, 14.0f, i2, false, null);
        op9.q(b2, 17, null, 2131744829);
        linearLayout.addView(b2, k1f.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = n9f.b(context, 14.0f, nwb.L6, true, null);
        b3.setText(kh6.M0(2131744831, null));
        linearLayout2.addView(b3, k1f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        urb urbVar = new urb(context, iwbVar);
        linearLayout2.addView(urbVar, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        urbVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        urbVar.addView(tableRow2);
        lu luVar = new lu((Object) context, (Object) new int[]{R.drawable.dice1, R.drawable.dice2, R.drawable.dice3, R.drawable.dice4, R.drawable.dice5, R.drawable.dice6, R.drawable.dice6}, (Object) iwbVar, (Object) urbVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) luVar.g(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) luVar.g(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) luVar.g(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) luVar.g(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) luVar.g(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) luVar.g(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) luVar.g(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = n9f.b(context, 14.0f, nwb.y6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        wo2 wo2Var = new wo2(R.drawable.dice6, 0);
        wo2Var.d = false;
        wo2Var.I = 0.8f;
        wo2Var.J = 0.8f;
        spannableStringBuilder2.setSpan(wo2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(bm.L2(kh6.M0(2131744830, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, k1f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, k1f.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.Q1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(bm.M(42.0f), bm.M(0.0f), bm.M(42.0f), bm.M(7.0f));
        linearLayout3.setClipToPadding(false);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        final c28 c28Var = new c28(context, iwbVar);
        c28Var.setForceForceUseCenter(true);
        c28Var.setText(kh6.M0(2131744832, null));
        c28Var.setLeftPadding(bm.M(36.0f));
        lxb.X(editTextBoldCursor, nwb.G6, iwbVar);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = bm.M(16.0f);
        editTextBoldCursor.setPadding(bm.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        lxb.C(editTextBoldCursor, nwb.lg, iwbVar);
        lxb.l(editTextBoldCursor, 36, nwb.mg, iwbVar);
        editTextBoldCursor.setGravity(kh6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new av0(c28Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(R.drawable.diamond);
        linearLayout4.addView(imageView2, k1f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, k1f.p(-1, -2, 1.0f, dv7.D1));
        c28Var.e(editTextBoldCursor);
        c28Var.addView(linearLayout4, k1f.e(-1, -2, 48));
        linearLayout3.addView(c28Var, k1f.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        lxb.X(textView, nwb.A6, null);
        c28Var.addView(textView, k1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(y7b.K0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        lj0.h();
        sb.append(lj0.f("USD", 2, (long) ((j / 1.0E9d) * xi7.s1(i).n4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        final int[] iArr = {2};
        c28Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new bza(i, editTextBoldCursor, c28Var, iArr, textView));
        r rVar = new r(context, iwbVar, editTextBoldCursor);
        long[] jArr = xi7.s1(i).X3;
        int i3 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i4 = 3;
            if (i3 >= (length2 + 2) / 3) {
                l61 l61Var = new l61(iwbVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                wo2 wo2Var2 = new wo2(R.drawable.mini_roll, 0);
                wo2Var2.s = bm.M(f);
                spannableStringBuilder3.setSpan(wo2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) kh6.M0(2131744833, null));
                l61Var.i(spannableStringBuilder3, false, true);
                l61Var.setOnClickListener(new View.OnClickListener() { // from class: aza
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                        Editable text = editTextBoldCursor2.getText();
                        try {
                            double parseDouble = TextUtils.isEmpty(text) ? 0.0d : Double.parseDouble(text.toString());
                            int i5 = i;
                            double f2 = xi7.s1(i5).n4.Y2.f() / 1.0E9d;
                            c28 c28Var2 = c28Var;
                            int[] iArr2 = iArr;
                            if (parseDouble > f2) {
                                editTextBoldCursor2.setText(Double.toString(xi7.s1(i5).n4.Y2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i6 = -iArr2[0];
                                iArr2[0] = i6;
                                bm.D3(i6, c28Var2, null);
                                return;
                            }
                            if (TextUtils.isEmpty(text) || parseDouble >= xi7.s1(i5).n4.X2.f() / 1.0E9d) {
                                if (s5b.v(i5, true).f.toDouble() < parseDouble) {
                                    new fqb(context, iwbVar, ik.j((long) (parseDouble * 1.0E9d), jk.b), new vc((byte) 10));
                                    return;
                                } else {
                                    y0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                                    cza.this.dismiss();
                                    return;
                                }
                            }
                            editTextBoldCursor2.setText(Double.toString(xi7.s1(i5).n4.X2.f() / 1.0E9d));
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                            int i7 = -iArr2[0];
                            iArr2[0] = i7;
                            bm.D3(i7, c28Var2, null);
                        } catch (Exception unused) {
                        }
                    }
                });
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(l61Var, k1f.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i5 = this.s0;
                viewGroup.addView(frameLayout, k1f.f(-2.0f, -1, 87, i5, 0, i5, 0));
                hf9 hf9Var = this.j1;
                int i6 = this.s0;
                hf9Var.setPadding(i6, 0, i6, bm.M(68.0f));
                this.T1.O(false);
                return;
            }
            LinearLayout j2 = op9.j(context, 0);
            int i7 = 0;
            float f2 = f;
            while (true) {
                int i8 = i3 * 3;
                if (i7 < Math.min(i4, jArr.length - i8)) {
                    j2.addView((View) rVar.a(Long.valueOf(jArr[i8 + i7])), k1f.q(0, 26, 1.0f, dv7.w1, 0, 0, i7 == 2 ? 0 : 6, 0));
                    i7++;
                    i4 = 3;
                }
            }
            this.Q1.addView(j2, k1f.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
            i3++;
            f = f2;
        }
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, false, new mq8(this, (byte) 24), this.H0);
        this.T1 = bicVar;
        return bicVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return kh6.M0(2131744828, null);
    }

    @Override // vy0
    public final boolean R(float f, float f2) {
        qf0 qf0Var = this.O1;
        if (f < qf0Var.getX() || f > qf0Var.getX() + qf0Var.getWidth() || f2 < qf0Var.getY() || f2 > qf0Var.getY() + qf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    public final void T0() {
        boolean z = (!this.R1 || this.I || this.d) ? false : true;
        if (this.S1 != z) {
            this.S1 = z;
            qf0 qf0Var = this.O1;
            if (qf0Var != null) {
                qf0Var.setEnabled(z);
                qf0Var.setClickable(z);
                js8.s(qf0Var.animate().scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f), z ? 1.0f : 0.0f, 180L);
            }
        }
    }

    @Override // vy0
    public final void a0(float f) {
        super.a0(f);
        T0();
    }

    @Override // vy0
    public final void g0() {
        this.R1 = false;
        T0();
    }

    @Override // vy0
    public final void i0() {
        this.R1 = true;
        T0();
    }
}
