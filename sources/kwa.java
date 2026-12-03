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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kwa extends mz0 {
    public static final /* synthetic */ int U1 = 0;
    public final gf0 O1;
    public final LinearLayout P1;
    public final LinearLayout Q1;
    public boolean R1;
    public boolean S1;
    public lfc T1;

    public kwa(final Context context, final int i, final stb stbVar, final y0 y0Var) {
        super(1, stbVar, context, true);
        this.a = i;
        this.q1 = 0.2f;
        this.O0 = true;
        this.P0 = true;
        gf0 gf0Var = new gf0(context, i, xj.b, stbVar);
        this.O1 = gf0Var;
        gf0Var.setScaleX(0.6f);
        gf0Var.setScaleY(0.6f);
        gf0Var.setAlpha(0.0f);
        this.c.addView(gf0Var, 0, sye.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        d5f.a(gf0Var);
        gf0Var.setOnClickListener(new kz(context, stbVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = ah7.s1(i).o5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.dice6);
        linearLayout.addView(imageView, sye.t(80, 80, 1, 0, 0, 0, 8));
        int i2 = wtb.j5;
        TextView b = t6f.b(context, 20.0f, i2, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131744878, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) qf6.M0(2131744877, null));
        spannableStringBuilder.setSpan(new gd6(stbVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, sye.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = t6f.b(context, 14.0f, i2, false, null);
        ep9.p(b2, 17, null, 2131744879);
        linearLayout.addView(b2, sye.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = t6f.b(context, 14.0f, wtb.L6, true, null);
        b3.setText(qf6.M0(2131744881, null));
        linearLayout2.addView(b3, sye.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        epb epbVar = new epb(context, stbVar);
        linearLayout2.addView(epbVar, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        epbVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        epbVar.addView(tableRow2);
        bu buVar = new bu((Object) context, (Object) new int[]{R.drawable.dice1, R.drawable.dice2, R.drawable.dice3, R.drawable.dice4, R.drawable.dice5, R.drawable.dice6, R.drawable.dice6}, (Object) stbVar, (Object) epbVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) buVar.g(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) buVar.g(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) buVar.g(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) buVar.g(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) buVar.g(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) buVar.g(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) buVar.g(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = t6f.b(context, 14.0f, wtb.y6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        no2 no2Var = new no2(R.drawable.dice6, 0);
        no2Var.d = false;
        no2Var.I = 0.8f;
        no2Var.J = 0.8f;
        spannableStringBuilder2.setSpan(no2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(pl.K2(qf6.M0(2131744880, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, sye.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, sye.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.Q1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(pl.M(42.0f), pl.M(0.0f), pl.M(42.0f), pl.M(7.0f));
        linearLayout3.setClipToPadding(false);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        final iz7 iz7Var = new iz7(context, stbVar);
        iz7Var.setForceForceUseCenter(true);
        iz7Var.setText(qf6.M0(2131744882, null));
        iz7Var.setLeftPadding(pl.M(36.0f));
        uub.X(editTextBoldCursor, wtb.G6, stbVar);
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = pl.M(16.0f);
        editTextBoldCursor.setPadding(pl.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        uub.C(editTextBoldCursor, wtb.lg, stbVar);
        uub.l(editTextBoldCursor, 36, wtb.mg, stbVar);
        editTextBoldCursor.setGravity(qf6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new qu0(iz7Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(R.drawable.diamond);
        linearLayout4.addView(imageView2, sye.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, sye.p(-1, -2, 1.0f, es7.D1));
        iz7Var.e(editTextBoldCursor);
        iz7Var.addView(linearLayout4, sye.e(-1, -2, 48));
        linearLayout3.addView(iz7Var, sye.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.A6, null);
        iz7Var.addView(textView, sye.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(f5b.K0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        bj0.h();
        sb.append(bj0.f("USD", 2, (long) ((j / 1.0E9d) * ah7.s1(i).n4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        final int[] iArr = {2};
        iz7Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new jwa(i, editTextBoldCursor, iz7Var, iArr, textView));
        r rVar = new r(context, stbVar, editTextBoldCursor);
        long[] jArr = ah7.s1(i).X3;
        int i3 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i4 = 3;
            if (i3 >= (length2 + 2) / 3) {
                b61 b61Var = new b61(stbVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                no2 no2Var2 = new no2(R.drawable.mini_roll, 0);
                no2Var2.s = pl.M(f);
                spannableStringBuilder3.setSpan(no2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) qf6.M0(2131744883, null));
                b61Var.i(spannableStringBuilder3, false, true);
                b61Var.setOnClickListener(new View.OnClickListener() { // from class: iwa
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                        Editable text = editTextBoldCursor2.getText();
                        try {
                            double parseDouble = TextUtils.isEmpty(text) ? 0.0d : Double.parseDouble(text.toString());
                            int i5 = i;
                            double f2 = ah7.s1(i5).n4.X2.f() / 1.0E9d;
                            iz7 iz7Var2 = iz7Var;
                            int[] iArr2 = iArr;
                            if (parseDouble > f2) {
                                editTextBoldCursor2.setText(Double.toString(ah7.s1(i5).n4.X2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i6 = -iArr2[0];
                                iArr2[0] = i6;
                                pl.C3(i6, iz7Var2, null);
                                return;
                            }
                            if (TextUtils.isEmpty(text) || parseDouble >= ah7.s1(i5).n4.W2.f() / 1.0E9d) {
                                if (c3b.v(i5, true).f.toDouble() < parseDouble) {
                                    new onb(context, stbVar, wj.j((long) (parseDouble * 1.0E9d), xj.b), new sc((byte) 10));
                                    return;
                                } else {
                                    y0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                                    kwa.this.dismiss();
                                    return;
                                }
                            }
                            editTextBoldCursor2.setText(Double.toString(ah7.s1(i5).n4.W2.f() / 1.0E9d));
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                            int i7 = -iArr2[0];
                            iArr2[0] = i7;
                            pl.C3(i7, iz7Var2, null);
                        } catch (Exception unused) {
                        }
                    }
                });
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(b61Var, sye.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i5 = this.s0;
                viewGroup.addView(frameLayout, sye.f(-2.0f, -1, 87, i5, 0, i5, 0));
                mc9 mc9Var = this.j1;
                int i6 = this.s0;
                mc9Var.setPadding(i6, 0, i6, pl.M(68.0f));
                this.T1.O(false);
                return;
            }
            LinearLayout i7 = ep9.i(context, 0);
            int i8 = 0;
            float f2 = f;
            while (true) {
                int i9 = i3 * 3;
                if (i8 < Math.min(i4, jArr.length - i9)) {
                    i7.addView((View) rVar.a(Long.valueOf(jArr[i9 + i8])), sye.q(0, 26, 1.0f, es7.w1, 0, 0, i8 == 2 ? 0 : 6, 0));
                    i8++;
                    i4 = 3;
                }
            }
            this.Q1.addView(i7, sye.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
            i3++;
            f = f2;
        }
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, false, new rn8(this, (byte) 23), this.H0);
        this.T1 = lfcVar;
        return lfcVar;
    }

    @Override // mz0
    public final CharSequence E0() {
        return qf6.M0(2131744878, null);
    }

    @Override // ly0
    public final boolean R(float f, float f2) {
        gf0 gf0Var = this.O1;
        if (f < gf0Var.getX() || f > gf0Var.getX() + gf0Var.getWidth() || f2 < gf0Var.getY() || f2 > gf0Var.getY() + gf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    public final void T0() {
        boolean z = (!this.R1 || this.I || this.d) ? false : true;
        if (this.S1 != z) {
            this.S1 = z;
            gf0 gf0Var = this.O1;
            if (gf0Var != null) {
                gf0Var.setEnabled(z);
                gf0Var.setClickable(z);
                op8.s(gf0Var.animate().scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f), z ? 1.0f : 0.0f, 180L);
            }
        }
    }

    @Override // ly0
    public final void a0(float f) {
        super.a0(f);
        T0();
    }

    @Override // ly0
    public final void g0() {
        this.R1 = false;
        T0();
    }

    @Override // ly0
    public final void i0() {
        this.R1 = true;
        T0();
    }
}
