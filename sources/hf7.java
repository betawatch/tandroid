// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hf7 extends FrameLayout {
    public final trb a;
    public final ic0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public hf7(Context context, trb trbVar) {
        super(context);
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = trbVar;
        setWillNotDraw(false);
        ic0 ic0Var = new ic0(this, false);
        this.b = ic0Var;
        ic0Var.l = true;
        ic0Var.p = hl.M(75.0f);
        ic0Var.o = hl.M(48.0f);
        ic0Var.x = true;
        ic0Var.s = hl.M(22.0f);
        int i = 0;
        while (i < 2) {
            this.c[i] = new TextView(context);
            vsb.X(this.c[i], xrb.G6, trbVar);
            this.c[i].setTypeface(hl.o());
            this.c[i].setTextSize(1, 14.0f);
            int i2 = 8;
            this.c[i].setVisibility(i == 0 ? 0 : 8);
            addView(this.c[i], rwe.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i] = new TextView(context);
            vsb.X(this.d[i], xrb.z6, trbVar);
            this.d[i].setTextSize(1, 12.0f);
            TextView textView = this.d[i];
            if (i == 0) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            addView(this.d[i], rwe.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
            i++;
        }
        ImageView k = se4.k(context, R.drawable.msg_arrowright);
        vsb.s(k, xrb.P5, trbVar, PorterDuff.Mode.SRC_IN);
        addView(k, rwe.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(n9b n9bVar) {
        String str;
        ic0 ic0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = n9bVar.i;
            str = n9bVar.D;
            int size = arrayList.size();
            ic0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            a77 a77Var = (a77) n9bVar.i.get(i);
            long j = a77Var.l.dialogId;
            TextUtils.isEmpty(str);
            ic0Var.j(i2, n9bVar.c, a77Var.l);
            i2++;
            i++;
        }
        ic0Var.i(i2);
        ic0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[0].setText(xd6.H(' ', "HashtagStoriesFound", n9bVar.J));
        } else {
            textViewArr[0].setText(c(xd6.K("HashtagStoriesFoundChannel", n9bVar.J, ' ', b00.i("@", str))));
        }
        this.d[0].setText(xd6.a0(null, null, 2131749094, n9bVar.C));
        return i2 > 0;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[1].setText(xd6.H(' ', "HashtagMessagesFound", i));
        } else {
            textViewArr[1].setText(c(xd6.K("HashtagMessagesFoundChannel", i, ' ', b00.i("@", str2))));
        }
        this.d[1].setText(xd6.a0(null, null, 2131749103, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = xrb.Fi;
        trb trbVar = this.a;
        SpannableStringBuilder N2 = hl.N2(str, i, trbVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) N2.getSpans(0, N2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = N2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = N2.getSpanEnd(characterStyleArr[i2]);
                N2.removeSpan(characterStyleArr[i2]);
                N2.setSpan(new kp4(xrb.Fi, trbVar), spanStart, spanEnd, 0);
            }
            return N2;
        } catch (Exception e) {
            ed4.g(e, true);
            return N2;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e > 0.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.e) * 255.0f), 31);
        } else {
            canvas.save();
        }
        canvas.translate(hl.V1(this.e, 0, -hl.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint U0 = xrb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = xrb.j0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), U0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), TLObject.FLAG_30));
    }
}
