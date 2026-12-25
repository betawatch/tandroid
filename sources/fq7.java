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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fq7 extends FrameLayout {
    public final z6c a;
    public final cf0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public fq7(Context context, z6c z6cVar) {
        super(context);
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = z6cVar;
        setWillNotDraw(false);
        cf0 cf0Var = new cf0(this, false);
        this.b = cf0Var;
        cf0Var.l = true;
        cf0Var.p = cn.M(75.0f);
        cf0Var.o = cn.M(48.0f);
        cf0Var.x = true;
        cf0Var.s = cn.M(22.0f);
        int i = 0;
        while (i < 2) {
            this.c[i] = new TextView(context);
            f8c.X(this.c[i], d7c.A6, z6cVar);
            this.c[i].setTypeface(cn.o());
            this.c[i].setTextSize(1, 14.0f);
            int i2 = 8;
            this.c[i].setVisibility(i == 0 ? 0 : 8);
            addView(this.c[i], eff.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i] = new TextView(context);
            f8c.X(this.d[i], d7c.t6, z6cVar);
            this.d[i].setTextSize(1, 12.0f);
            TextView textView = this.d[i];
            if (i == 0) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            addView(this.d[i], eff.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
            i++;
        }
        ImageView l = pl4.l(context, R.drawable.msg_arrowright);
        f8c.s(l, d7c.J5, z6cVar, PorterDuff.Mode.SRC_IN);
        addView(l, eff.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(iob iobVar) {
        String str;
        cf0 cf0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = iobVar.i;
            str = iobVar.D;
            int size = arrayList.size();
            cf0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            qh7 qh7Var = (qh7) iobVar.i.get(i);
            long j = qh7Var.l.dialogId;
            TextUtils.isEmpty(str);
            cf0Var.j(i2, iobVar.c, qh7Var.l);
            i2++;
            i++;
        }
        cf0Var.i(i2);
        cf0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[0].setText(uo6.H(' ', "HashtagStoriesFound", iobVar.J));
        } else {
            textViewArr[0].setText(c(uo6.K("HashtagStoriesFoundChannel", iobVar.J, ' ', y50.i("@", str))));
        }
        this.d[0].setText(uo6.a0(null, null, 2131748990, iobVar.C));
        return i2 > 0;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[1].setText(uo6.H(' ', "HashtagMessagesFound", i));
        } else {
            textViewArr[1].setText(c(uo6.K("HashtagMessagesFoundChannel", i, ' ', y50.i("@", str2))));
        }
        this.d[1].setText(uo6.a0(null, null, 2131748999, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = d7c.xi;
        z6c z6cVar = this.a;
        SpannableStringBuilder Q2 = cn.Q2(str, i, z6cVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) Q2.getSpans(0, Q2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = Q2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = Q2.getSpanEnd(characterStyleArr[i2]);
                Q2.removeSpan(characterStyleArr[i2]);
                Q2.setSpan(new dx4(d7c.xi, z6cVar), spanStart, spanEnd, 0);
            }
            return Q2;
        } catch (Exception e) {
            rk4.g(e, true);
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
        canvas.translate(cn.Y1(this.e, 0, -cn.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint V0 = d7c.V0(this.a);
        if (V0 == null) {
            V0 = d7c.h0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), V0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
    }
}
