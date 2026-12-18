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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hp7 extends FrameLayout {
    public final f6c a;
    public final ce0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public hp7(Context context, f6c f6cVar) {
        super(context);
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = f6cVar;
        setWillNotDraw(false);
        ce0 ce0Var = new ce0(this, false);
        this.b = ce0Var;
        ce0Var.l = true;
        ce0Var.p = cm.M(75.0f);
        ce0Var.o = cm.M(48.0f);
        ce0Var.x = true;
        ce0Var.s = cm.M(22.0f);
        int i = 0;
        while (i < 2) {
            this.c[i] = new TextView(context);
            m7c.X(this.c[i], j6c.A6, f6cVar);
            this.c[i].setTypeface(cm.o());
            this.c[i].setTextSize(1, 14.0f);
            int i2 = 8;
            this.c[i].setVisibility(i == 0 ? 0 : 8);
            addView(this.c[i], zdf.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i] = new TextView(context);
            m7c.X(this.d[i], j6c.t6, f6cVar);
            this.d[i].setTextSize(1, 12.0f);
            TextView textView = this.d[i];
            if (i == 0) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            addView(this.d[i], zdf.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
            i++;
        }
        ImageView l = nk4.l(context, R.drawable.msg_arrowright);
        m7c.s(l, j6c.J5, f6cVar, PorterDuff.Mode.SRC_IN);
        addView(l, zdf.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(jnb jnbVar) {
        String str;
        ce0 ce0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = jnbVar.i;
            str = jnbVar.D;
            int size = arrayList.size();
            ce0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            ug7 ug7Var = (ug7) jnbVar.i.get(i);
            long j = ug7Var.l.dialogId;
            TextUtils.isEmpty(str);
            ce0Var.j(i2, jnbVar.c, ug7Var.l);
            i2++;
            i++;
        }
        ce0Var.i(i2);
        ce0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[0].setText(on6.H(' ', "HashtagStoriesFound", jnbVar.J));
        } else {
            textViewArr[0].setText(c(on6.K("HashtagStoriesFoundChannel", jnbVar.J, ' ', y40.i("@", str))));
        }
        this.d[0].setText(on6.a0(null, null, 2131749033, jnbVar.C));
        return i2 > 0;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[1].setText(on6.H(' ', "HashtagMessagesFound", i));
        } else {
            textViewArr[1].setText(c(on6.K("HashtagMessagesFoundChannel", i, ' ', y40.i("@", str2))));
        }
        this.d[1].setText(on6.a0(null, null, 2131749042, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = j6c.xi;
        f6c f6cVar = this.a;
        SpannableStringBuilder P2 = cm.P2(str, i, f6cVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) P2.getSpans(0, P2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = P2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = P2.getSpanEnd(characterStyleArr[i2]);
                P2.removeSpan(characterStyleArr[i2]);
                P2.setSpan(new bw4(j6c.xi, f6cVar), spanStart, spanEnd, 0);
            }
            return P2;
        } catch (Exception e) {
            pj4.g(e, true);
            return P2;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e > 0.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.e) * 255.0f), 31);
        } else {
            canvas.save();
        }
        canvas.translate(cm.X1(this.e, 0, -cm.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint T0 = j6c.T0(this.a);
        if (T0 == null) {
            T0 = j6c.h0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), T0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30));
    }
}
