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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bh7 extends FrameLayout {
    public final rtb a;
    public final fd0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public bh7(Context context, rtb rtbVar) {
        super(context);
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = rtbVar;
        setWillNotDraw(false);
        fd0 fd0Var = new fd0(this, false);
        this.b = fd0Var;
        fd0Var.l = true;
        fd0Var.p = ol.M(75.0f);
        fd0Var.o = ol.M(48.0f);
        fd0Var.x = true;
        fd0Var.s = ol.M(22.0f);
        int i = 0;
        while (i < 2) {
            this.c[i] = new TextView(context);
            uub.X(this.c[i], wtb.G6, rtbVar);
            this.c[i].setTypeface(ol.o());
            this.c[i].setTextSize(1, 14.0f);
            int i2 = 8;
            this.c[i].setVisibility(i == 0 ? 0 : 8);
            addView(this.c[i], sye.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i] = new TextView(context);
            uub.X(this.d[i], wtb.z6, rtbVar);
            this.d[i].setTextSize(1, 12.0f);
            TextView textView = this.d[i];
            if (i == 0) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            addView(this.d[i], sye.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
            i++;
        }
        ImageView k = ig4.k(context, R.drawable.msg_arrowright);
        uub.s(k, wtb.P5, rtbVar, PorterDuff.Mode.SRC_IN);
        addView(k, sye.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(kbb kbbVar) {
        String str;
        fd0 fd0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = kbbVar.i;
            str = kbbVar.D;
            int size = arrayList.size();
            fd0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            s87 s87Var = (s87) kbbVar.i.get(i);
            long j = s87Var.l.dialogId;
            TextUtils.isEmpty(str);
            fd0Var.j(i2, kbbVar.c, s87Var.l);
            i2++;
            i++;
        }
        fd0Var.i(i2);
        fd0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[0].setText(of6.H(' ', "HashtagStoriesFound", kbbVar.J));
        } else {
            textViewArr[0].setText(c(of6.K("HashtagStoriesFoundChannel", kbbVar.J, ' ', z00.i("@", str))));
        }
        this.d[0].setText(of6.a0(null, null, 2131749094, kbbVar.C));
        return i2 > 0;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[1].setText(of6.H(' ', "HashtagMessagesFound", i));
        } else {
            textViewArr[1].setText(c(of6.K("HashtagMessagesFoundChannel", i, ' ', z00.i("@", str2))));
        }
        this.d[1].setText(of6.a0(null, null, 2131749103, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = wtb.Fi;
        rtb rtbVar = this.a;
        SpannableStringBuilder N2 = ol.N2(str, i, rtbVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) N2.getSpans(0, N2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = N2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = N2.getSpanEnd(characterStyleArr[i2]);
                N2.removeSpan(characterStyleArr[i2]);
                N2.setSpan(new zq4(wtb.Fi, rtbVar), spanStart, spanEnd, 0);
            }
            return N2;
        } catch (Exception e) {
            ue4.g(e, true);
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
        canvas.translate(ol.V1(this.e, 0, -ol.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint U0 = wtb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = wtb.j0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), U0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30));
    }
}
