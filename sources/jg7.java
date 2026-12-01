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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jg7 extends FrameLayout {
    public final ysb a;
    public final sc0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public jg7(Context context, ysb ysbVar) {
        super(context);
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = ysbVar;
        setWillNotDraw(false);
        sc0 sc0Var = new sc0(this, false);
        this.b = sc0Var;
        sc0Var.l = true;
        sc0Var.p = gl.M(75.0f);
        sc0Var.o = gl.M(48.0f);
        sc0Var.x = true;
        sc0Var.s = gl.M(22.0f);
        int i = 0;
        while (i < 2) {
            this.c[i] = new TextView(context);
            aub.X(this.c[i], ctb.G6, ysbVar);
            this.c[i].setTypeface(gl.o());
            this.c[i].setTextSize(1, 14.0f);
            int i2 = 8;
            this.c[i].setVisibility(i == 0 ? 0 : 8);
            addView(this.c[i], uxe.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i] = new TextView(context);
            aub.X(this.d[i], ctb.z6, ysbVar);
            this.d[i].setTextSize(1, 12.0f);
            TextView textView = this.d[i];
            if (i == 0) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            addView(this.d[i], uxe.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
            i++;
        }
        ImageView k = of4.k(context, R.drawable.msg_arrowright);
        aub.s(k, ctb.P5, ysbVar, PorterDuff.Mode.SRC_IN);
        addView(k, uxe.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(rab rabVar) {
        String str;
        sc0 sc0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = rabVar.i;
            str = rabVar.D;
            int size = arrayList.size();
            sc0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            a87 a87Var = (a87) rabVar.i.get(i);
            long j = a87Var.l.dialogId;
            TextUtils.isEmpty(str);
            sc0Var.j(i2, rabVar.c, a87Var.l);
            i2++;
            i++;
        }
        sc0Var.i(i2);
        sc0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[0].setText(ve6.H(' ', "HashtagStoriesFound", rabVar.J));
        } else {
            textViewArr[0].setText(c(ve6.K("HashtagStoriesFoundChannel", rabVar.J, ' ', m00.i("@", str))));
        }
        this.d[0].setText(ve6.a0(null, null, 2131749094, rabVar.C));
        return i2 > 0;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[1].setText(ve6.H(' ', "HashtagMessagesFound", i));
        } else {
            textViewArr[1].setText(c(ve6.K("HashtagMessagesFoundChannel", i, ' ', m00.i("@", str2))));
        }
        this.d[1].setText(ve6.a0(null, null, 2131749103, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = ctb.Fi;
        ysb ysbVar = this.a;
        SpannableStringBuilder N2 = gl.N2(str, i, ysbVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) N2.getSpans(0, N2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = N2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = N2.getSpanEnd(characterStyleArr[i2]);
                N2.removeSpan(characterStyleArr[i2]);
                N2.setSpan(new hq4(ctb.Fi, ysbVar), spanStart, spanEnd, 0);
            }
            return N2;
        } catch (Exception e) {
            ae4.g(e, true);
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
        canvas.translate(gl.V1(this.e, 0, -gl.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint U0 = ctb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = ctb.j0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), U0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
    }
}
