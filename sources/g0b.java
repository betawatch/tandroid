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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class g0b extends wz0 {
    public static final /* synthetic */ int U1 = 0;
    public final rf0 O1;
    public final LinearLayout P1;
    public final LinearLayout Q1;
    public boolean R1;
    public boolean S1;
    public kjc T1;

    public g0b(final Context context, final int i, final rxb rxbVar, final y0 y0Var) {
        super(1, rxbVar, context, true);
        this.a = i;
        this.q1 = 0.2f;
        this.O0 = true;
        this.P0 = true;
        rf0 rf0Var = new rf0(context, i, jk.b, rxbVar);
        this.O1 = rf0Var;
        rf0Var.setScaleX(0.6f);
        rf0Var.setScaleY(0.6f);
        rf0Var.setAlpha(0.0f);
        this.c.addView(rf0Var, 0, x2f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        h9f.a(rf0Var);
        rf0Var.setOnClickListener(new vz(context, rxbVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = ij7.s1(i).q5;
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
        linearLayout.addView(imageView, x2f.t(80, 80, 1, 0, 0, 0, 8));
        int i2 = vxb.d5;
        TextView b = abf.b(context, 20.0f, i2, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131744798, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) fi6.M0(2131744797, null));
        spannableStringBuilder.setSpan(new vf6(rxbVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, x2f.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = abf.b(context, 14.0f, i2, false, null);
        ms9.p(b2, 17, null, 2131744799);
        linearLayout.addView(b2, x2f.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = abf.b(context, 14.0f, vxb.F6, true, null);
        b3.setText(fi6.M0(2131744801, null));
        linearLayout2.addView(b3, x2f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        ctb ctbVar = new ctb(context, rxbVar);
        linearLayout2.addView(ctbVar, x2f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        ctbVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        ctbVar.addView(tableRow2);
        mu muVar = new mu((Object) context, (Object) new int[]{R.drawable.dice1, R.drawable.dice2, R.drawable.dice3, R.drawable.dice4, R.drawable.dice5, R.drawable.dice6, R.drawable.dice6}, (Object) rxbVar, (Object) ctbVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) muVar.f(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) muVar.f(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) muVar.f(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) muVar.f(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) muVar.f(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) muVar.f(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) muVar.f(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = abf.b(context, 14.0f, vxb.s6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        ip2 ip2Var = new ip2(R.drawable.dice6, 0);
        ip2Var.d = false;
        ip2Var.I = 0.8f;
        ip2Var.J = 0.8f;
        spannableStringBuilder2.setSpan(ip2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(bm.L2(fi6.M0(2131744800, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, x2f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, x2f.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.Q1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(bm.M(42.0f), bm.M(0.0f), bm.M(42.0f), bm.M(7.0f));
        linearLayout3.setClipToPadding(false);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        final t28 t28Var = new t28(context, rxbVar);
        t28Var.setForceForceUseCenter(true);
        t28Var.setText(fi6.M0(2131744802, null));
        t28Var.setLeftPadding(bm.M(36.0f));
        xyb.X(editTextBoldCursor, vxb.A6, rxbVar);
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
        xyb.C(editTextBoldCursor, vxb.fg, rxbVar);
        xyb.l(editTextBoldCursor, 36, vxb.gg, rxbVar);
        editTextBoldCursor.setGravity(fi6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new av0(t28Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(R.drawable.diamond);
        linearLayout4.addView(imageView2, x2f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, x2f.p(-1, -2, 1.0f, ov7.D1));
        t28Var.e(editTextBoldCursor);
        t28Var.addView(linearLayout4, x2f.e(-1, -2, 48));
        linearLayout3.addView(t28Var, x2f.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        xyb.X(textView, vxb.u6, null);
        t28Var.addView(textView, x2f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(g9b.L0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        mj0.h();
        sb.append(mj0.f("USD", 2, (long) ((j / 1.0E9d) * ij7.s1(i).n4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        final int[] iArr = {2};
        t28Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new f0b(i, editTextBoldCursor, t28Var, iArr, textView));
        r rVar = new r(context, rxbVar, editTextBoldCursor);
        long[] jArr = ij7.s1(i).X3;
        int i3 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i4 = 3;
            if (i3 >= (length2 + 2) / 3) {
                o61 o61Var = new o61(rxbVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                ip2 ip2Var2 = new ip2(R.drawable.mini_roll, 0);
                ip2Var2.s = bm.M(f);
                spannableStringBuilder3.setSpan(ip2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) fi6.M0(2131744803, null));
                o61Var.i(spannableStringBuilder3, false, true);
                o61Var.setOnClickListener(new View.OnClickListener() { // from class: e0b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                        Editable text = editTextBoldCursor2.getText();
                        try {
                            double parseDouble = TextUtils.isEmpty(text) ? 0.0d : Double.parseDouble(text.toString());
                            int i5 = i;
                            double f2 = ij7.s1(i5).n4.W2.f() / 1.0E9d;
                            t28 t28Var2 = t28Var;
                            int[] iArr2 = iArr;
                            if (parseDouble > f2) {
                                editTextBoldCursor2.setText(Double.toString(ij7.s1(i5).n4.W2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i6 = -iArr2[0];
                                iArr2[0] = i6;
                                bm.D3(i6, t28Var2, null);
                                return;
                            }
                            if (TextUtils.isEmpty(text) || parseDouble >= ij7.s1(i5).n4.V2.f() / 1.0E9d) {
                                if (a7b.v(i5, true).f.toDouble() < parseDouble) {
                                    new mrb(context, rxbVar, ik.j((long) (parseDouble * 1.0E9d), jk.b), new vc((byte) 10));
                                    return;
                                } else {
                                    y0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                                    g0b.this.dismiss();
                                    return;
                                }
                            }
                            editTextBoldCursor2.setText(Double.toString(ij7.s1(i5).n4.V2.f() / 1.0E9d));
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                            int i7 = -iArr2[0];
                            iArr2[0] = i7;
                            bm.D3(i7, t28Var2, null);
                        } catch (Exception unused) {
                        }
                    }
                });
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(o61Var, x2f.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i5 = this.s0;
                viewGroup.addView(frameLayout, x2f.f(-2.0f, -1, 87, i5, 0, i5, 0));
                ag9 ag9Var = this.j1;
                int i6 = this.s0;
                ag9Var.setPadding(i6, 0, i6, bm.M(68.0f));
                this.T1.O(false);
                return;
            }
            LinearLayout i7 = ms9.i(context, 0);
            int i8 = 0;
            float f2 = f;
            while (true) {
                int i9 = i3 * 3;
                if (i8 < Math.min(i4, jArr.length - i9)) {
                    i7.addView((View) rVar.a(Long.valueOf(jArr[i9 + i8])), x2f.q(0, 26, 1.0f, ov7.w1, 0, 0, i8 == 2 ? 0 : 6, 0));
                    i8++;
                    i4 = 3;
                }
            }
            this.Q1.addView(i7, x2f.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
            i3++;
            f = f2;
        }
    }

    @Override // wz0
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(ag9Var, getContext(), this.a, 0, false, new cr8(this, (byte) 24), this.H0);
        this.T1 = kjcVar;
        return kjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return fi6.M0(2131744798, null);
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
                zs8.t(rf0Var.animate().scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f), z ? 1.0f : 0.0f, 180L);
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
