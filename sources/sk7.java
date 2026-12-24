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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sk7 extends FrameLayout {
    public final k0c a;
    public final rd0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public sk7(Context context, k0c k0cVar) {
        super(context);
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = k0cVar;
        setWillNotDraw(false);
        rd0 rd0Var = new rd0(this, false);
        this.b = rd0Var;
        rd0Var.l = true;
        rd0Var.p = bm.M(75.0f);
        rd0Var.o = bm.M(48.0f);
        rd0Var.x = true;
        rd0Var.s = bm.M(22.0f);
        int i = 0;
        while (i < 2) {
            this.c[i] = new TextView(context);
            r1c.X(this.c[i], p0c.A6, k0cVar);
            this.c[i].setTypeface(bm.o());
            this.c[i].setTextSize(1, 14.0f);
            int i2 = 8;
            this.c[i].setVisibility(i == 0 ? 0 : 8);
            addView(this.c[i], n6f.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i] = new TextView(context);
            r1c.X(this.d[i], p0c.t6, k0cVar);
            this.d[i].setTextSize(1, 12.0f);
            TextView textView = this.d[i];
            if (i == 0) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            addView(this.d[i], n6f.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
            i++;
        }
        ImageView k = ho4.k(context, R.drawable.msg_arrowright);
        r1c.s(k, p0c.J5, k0cVar, PorterDuff.Mode.SRC_IN);
        addView(k, n6f.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(mhb mhbVar) {
        String str;
        rd0 rd0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = mhbVar.i;
            str = mhbVar.D;
            int size = arrayList.size();
            rd0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            fc7 fc7Var = (fc7) mhbVar.i.get(i);
            long j = fc7Var.l.dialogId;
            TextUtils.isEmpty(str);
            rd0Var.j(i2, mhbVar.c, fc7Var.l);
            i2++;
            i++;
        }
        rd0Var.i(i2);
        rd0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[0].setText(wi6.H(' ', "HashtagStoriesFound", mhbVar.J));
        } else {
            textViewArr[0].setText(c(wi6.K("HashtagStoriesFoundChannel", mhbVar.J, ' ', o40.j("@", str))));
        }
        this.d[0].setText(wi6.a0(null, null, 2131749020, mhbVar.C));
        return i2 > 0;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[1].setText(wi6.H(' ', "HashtagMessagesFound", i));
        } else {
            textViewArr[1].setText(c(wi6.K("HashtagMessagesFoundChannel", i, ' ', o40.j("@", str2))));
        }
        this.d[1].setText(wi6.a0(null, null, 2131749029, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = p0c.xi;
        k0c k0cVar = this.a;
        SpannableStringBuilder Q2 = bm.Q2(str, i, k0cVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) Q2.getSpans(0, Q2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = Q2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = Q2.getSpanEnd(characterStyleArr[i2]);
                Q2.removeSpan(characterStyleArr[i2]);
                Q2.setSpan(new fs4(p0c.xi, k0cVar), spanStart, spanEnd, 0);
            }
            return Q2;
        } catch (Exception e) {
            zf4.g(e, true);
            return Q2;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e > 0.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.e) * 255.0f), 31);
        } else {
            canvas.save();
        }
        canvas.translate(bm.Y1(this.e, 0, -bm.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint U0 = p0c.U0(this.a);
        if (U0 == null) {
            U0 = p0c.h0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), U0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }
}
