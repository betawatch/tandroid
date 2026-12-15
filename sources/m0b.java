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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class m0b extends wz0 {
    public static final /* synthetic */ int U1 = 0;
    public final rf0 O1;
    public final LinearLayout P1;
    public final LinearLayout Q1;
    public boolean R1;
    public boolean S1;
    public vjc T1;

    public m0b(final Context context, final int i, final cyb cybVar, final y0 y0Var) {
        super(1, cybVar, context, true);
        this.a = i;
        this.q1 = 0.2f;
        this.O0 = true;
        this.P0 = true;
        rf0 rf0Var = new rf0(context, i, jk.b, cybVar);
        this.O1 = rf0Var;
        rf0Var.setScaleX(0.6f);
        rf0Var.setScaleY(0.6f);
        rf0Var.setAlpha(0.0f);
        this.c.addView(rf0Var, 0, l3f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        v9f.a(rf0Var);
        rf0Var.setOnClickListener(new vz(context, cybVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = oj7.s1(i).q5;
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
        linearLayout.addView(imageView, l3f.t(80, 80, 1, 0, 0, 0, 8));
        int i2 = gyb.d5;
        TextView b = obf.b(context, 20.0f, i2, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131744798, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ki6.M0(2131744797, null));
        spannableStringBuilder.setSpan(new ag6(cybVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, l3f.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = obf.b(context, 14.0f, i2, false, null);
        ss9.p(b2, 17, null, 2131744799);
        linearLayout.addView(b2, l3f.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = obf.b(context, 14.0f, gyb.F6, true, null);
        b3.setText(ki6.M0(2131744801, null));
        linearLayout2.addView(b3, l3f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        ptb ptbVar = new ptb(context, cybVar);
        linearLayout2.addView(ptbVar, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        ptbVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        ptbVar.addView(tableRow2);
        mu muVar = new mu((Object) context, (Object) new int[]{R.drawable.dice1, R.drawable.dice2, R.drawable.dice3, R.drawable.dice4, R.drawable.dice5, R.drawable.dice6, R.drawable.dice6}, (Object) cybVar, (Object) ptbVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) muVar.f(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) muVar.f(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) muVar.f(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) muVar.f(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) muVar.f(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) muVar.f(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) muVar.f(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = obf.b(context, 14.0f, gyb.s6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        ip2 ip2Var = new ip2(R.drawable.dice6, 0);
        ip2Var.d = false;
        ip2Var.I = 0.8f;
        ip2Var.J = 0.8f;
        spannableStringBuilder2.setSpan(ip2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(bm.L2(ki6.M0(2131744800, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, l3f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, l3f.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.Q1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(bm.M(42.0f), bm.M(0.0f), bm.M(42.0f), bm.M(7.0f));
        linearLayout3.setClipToPadding(false);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        final b38 b38Var = new b38(context, cybVar);
        b38Var.setForceForceUseCenter(true);
        b38Var.setText(ki6.M0(2131744802, null));
        b38Var.setLeftPadding(bm.M(36.0f));
        izb.X(editTextBoldCursor, gyb.A6, cybVar);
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
        izb.C(editTextBoldCursor, gyb.fg, cybVar);
        izb.l(editTextBoldCursor, 36, gyb.gg, cybVar);
        editTextBoldCursor.setGravity(ki6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new av0(b38Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(R.drawable.diamond);
        linearLayout4.addView(imageView2, l3f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, l3f.p(-1, -2, 1.0f, uv7.D1));
        b38Var.e(editTextBoldCursor);
        b38Var.addView(linearLayout4, l3f.e(-1, -2, 48));
        linearLayout3.addView(b38Var, l3f.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        izb.X(textView, gyb.u6, null);
        b38Var.addView(textView, l3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(m9b.L0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        mj0.h();
        sb.append(mj0.f("USD", 2, (long) ((j / 1.0E9d) * oj7.s1(i).n4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        final int[] iArr = {2};
        b38Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new l0b(i, editTextBoldCursor, b38Var, iArr, textView));
        r rVar = new r(context, cybVar, editTextBoldCursor);
        long[] jArr = oj7.s1(i).X3;
        int i3 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i4 = 3;
            if (i3 >= (length2 + 2) / 3) {
                o61 o61Var = new o61(cybVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                ip2 ip2Var2 = new ip2(R.drawable.mini_roll, 0);
                ip2Var2.s = bm.M(f);
                spannableStringBuilder3.setSpan(ip2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) ki6.M0(2131744803, null));
                o61Var.i(spannableStringBuilder3, false, true);
                o61Var.setOnClickListener(new View.OnClickListener() { // from class: k0b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                        Editable text = editTextBoldCursor2.getText();
                        try {
                            double parseDouble = TextUtils.isEmpty(text) ? 0.0d : Double.parseDouble(text.toString());
                            int i5 = i;
                            double f2 = oj7.s1(i5).n4.W2.f() / 1.0E9d;
                            b38 b38Var2 = b38Var;
                            int[] iArr2 = iArr;
                            if (parseDouble > f2) {
                                editTextBoldCursor2.setText(Double.toString(oj7.s1(i5).n4.W2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i6 = -iArr2[0];
                                iArr2[0] = i6;
                                bm.D3(i6, b38Var2, null);
                                return;
                            }
                            if (TextUtils.isEmpty(text) || parseDouble >= oj7.s1(i5).n4.V2.f() / 1.0E9d) {
                                if (g7b.v(i5, true).f.toDouble() < parseDouble) {
                                    new asb(context, cybVar, ik.j((long) (parseDouble * 1.0E9d), jk.b), new vc((byte) 10));
                                    return;
                                } else {
                                    y0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                                    m0b.this.dismiss();
                                    return;
                                }
                            }
                            editTextBoldCursor2.setText(Double.toString(oj7.s1(i5).n4.V2.f() / 1.0E9d));
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                            int i7 = -iArr2[0];
                            iArr2[0] = i7;
                            bm.D3(i7, b38Var2, null);
                        } catch (Exception unused) {
                        }
                    }
                });
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(o61Var, l3f.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i5 = this.s0;
                viewGroup.addView(frameLayout, l3f.f(-2.0f, -1, 87, i5, 0, i5, 0));
                gg9 gg9Var = this.j1;
                int i6 = this.s0;
                gg9Var.setPadding(i6, 0, i6, bm.M(68.0f));
                this.T1.O(false);
                return;
            }
            LinearLayout i7 = ss9.i(context, 0);
            int i8 = 0;
            float f2 = f;
            while (true) {
                int i9 = i3 * 3;
                if (i8 < Math.min(i4, jArr.length - i9)) {
                    i7.addView((View) rVar.a(Long.valueOf(jArr[i9 + i8])), l3f.q(0, 26, 1.0f, uv7.w1, 0, 0, i8 == 2 ? 0 : 6, 0));
                    i8++;
                    i4 = 3;
                }
            }
            this.Q1.addView(i7, l3f.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
            i3++;
            f = f2;
        }
    }

    @Override // wz0
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(gg9Var, getContext(), this.a, 0, false, new ir8(this, (byte) 24), this.H0);
        this.T1 = vjcVar;
        return vjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return ki6.M0(2131744798, null);
    }

    @Override // vy0
    public final boolean R(float f, float f2) {
        rf0 rf0Var = this.O1;
        if (f < rf0Var.getX() || f > rf0Var.getX() + rf0Var.getWidth() || f2 < rf0Var.getY() || f2 > rf0Var.getY() + rf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    public final void T0() {
        boolean z = (!this.R1 || this.I || this.d) ? false : true;
        if (this.S1 != z) {
            this.S1 = z;
            rf0 rf0Var = this.O1;
            if (rf0Var != null) {
                rf0Var.setEnabled(z);
                rf0Var.setClickable(z);
                ft8.t(rf0Var.animate().scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f), z ? 1.0f : 0.0f, 180L);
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
