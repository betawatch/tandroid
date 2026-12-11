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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oi7 extends FrameLayout {
    public final ewb a;
    public final qd0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public oi7(Context context, ewb ewbVar) {
        super(context);
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = ewbVar;
        setWillNotDraw(false);
        qd0 qd0Var = new qd0(this, false);
        this.b = qd0Var;
        qd0Var.l = true;
        qd0Var.p = am.M(75.0f);
        qd0Var.o = am.M(48.0f);
        qd0Var.x = true;
        qd0Var.s = am.M(22.0f);
        int i = 0;
        while (i < 2) {
            this.c[i] = new TextView(context);
            hxb.X(this.c[i], jwb.G6, ewbVar);
            this.c[i].setTypeface(am.o());
            this.c[i].setTextSize(1, 14.0f);
            int i2 = 8;
            this.c[i].setVisibility(i == 0 ? 0 : 8);
            addView(this.c[i], b1f.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i] = new TextView(context);
            hxb.X(this.d[i], jwb.z6, ewbVar);
            this.d[i].setTextSize(1, 12.0f);
            TextView textView = this.d[i];
            if (i == 0) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            addView(this.d[i], b1f.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
            i++;
        }
        ImageView k = ah4.k(context, R.drawable.msg_arrowright);
        hxb.s(k, jwb.P5, ewbVar, PorterDuff.Mode.SRC_IN);
        addView(k, b1f.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(aeb aebVar) {
        String str;
        qd0 qd0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = aebVar.i;
            str = aebVar.D;
            int size = arrayList.size();
            qd0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            ca7 ca7Var = (ca7) aebVar.i.get(i);
            long j = ca7Var.l.dialogId;
            TextUtils.isEmpty(str);
            qd0Var.j(i2, aebVar.c, ca7Var.l);
            i2++;
            i++;
        }
        qd0Var.i(i2);
        qd0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[0].setText(jh6.H(' ', "HashtagStoriesFound", aebVar.J));
        } else {
            textViewArr[0].setText(c(jh6.K("HashtagStoriesFoundChannel", aebVar.J, ' ', j10.i("@", str))));
        }
        this.d[0].setText(jh6.a0(null, null, 2131749078, aebVar.C));
        return i2 > 0;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[1].setText(jh6.H(' ', "HashtagMessagesFound", i));
        } else {
            textViewArr[1].setText(c(jh6.K("HashtagMessagesFoundChannel", i, ' ', j10.i("@", str2))));
        }
        this.d[1].setText(jh6.a0(null, null, 2131749087, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = jwb.Di;
        ewb ewbVar = this.a;
        SpannableStringBuilder P2 = am.P2(str, i, ewbVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) P2.getSpans(0, P2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = P2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = P2.getSpanEnd(characterStyleArr[i2]);
                P2.removeSpan(characterStyleArr[i2]);
                P2.setSpan(new pr4(jwb.Di, ewbVar), spanStart, spanEnd, 0);
            }
            return P2;
        } catch (Exception e) {
            lf4.g(e, true);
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
        canvas.translate(am.X1(this.e, 0, -am.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint V0 = jwb.V0("paintDivider", this.a);
        if (V0 == null) {
            V0 = jwb.j0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), V0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), TLObject.FLAG_30));
    }
}
