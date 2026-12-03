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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class dh7 extends FrameLayout {
    public final stb a;
    public final gd0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public dh7(Context context, stb stbVar) {
        super(context);
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = stbVar;
        setWillNotDraw(false);
        gd0 gd0Var = new gd0(this, false);
        this.b = gd0Var;
        gd0Var.l = true;
        gd0Var.p = pl.M(75.0f);
        gd0Var.o = pl.M(48.0f);
        gd0Var.x = true;
        gd0Var.s = pl.M(22.0f);
        int i = 0;
        while (i < 2) {
            this.c[i] = new TextView(context);
            uub.X(this.c[i], wtb.G6, stbVar);
            this.c[i].setTypeface(pl.o());
            this.c[i].setTextSize(1, 14.0f);
            int i2 = 8;
            this.c[i].setVisibility(i == 0 ? 0 : 8);
            addView(this.c[i], sye.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i] = new TextView(context);
            uub.X(this.d[i], wtb.z6, stbVar);
            this.d[i].setTextSize(1, 12.0f);
            TextView textView = this.d[i];
            if (i == 0) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            addView(this.d[i], sye.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
            i++;
        }
        ImageView k = en4.k(context, R.drawable.msg_arrowright);
        uub.s(k, wtb.P5, stbVar, PorterDuff.Mode.SRC_IN);
        addView(k, sye.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(lbb lbbVar) {
        String str;
        gd0 gd0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = lbbVar.i;
            str = lbbVar.D;
            int size = arrayList.size();
            gd0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            u87 u87Var = (u87) lbbVar.i.get(i);
            long j = u87Var.l.dialogId;
            TextUtils.isEmpty(str);
            gd0Var.j(i2, lbbVar.c, u87Var.l);
            i2++;
            i++;
        }
        gd0Var.i(i2);
        gd0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[0].setText(qf6.H(' ', "HashtagStoriesFound", lbbVar.J));
        } else {
            textViewArr[0].setText(c(qf6.K("HashtagStoriesFoundChannel", lbbVar.J, ' ', a10.i("@", str))));
        }
        this.d[0].setText(qf6.a0(null, null, 2131749094, lbbVar.C));
        return i2 > 0;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[1].setText(qf6.H(' ', "HashtagMessagesFound", i));
        } else {
            textViewArr[1].setText(c(qf6.K("HashtagMessagesFoundChannel", i, ' ', a10.i("@", str2))));
        }
        this.d[1].setText(qf6.a0(null, null, 2131749103, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = wtb.Fi;
        stb stbVar = this.a;
        SpannableStringBuilder O2 = pl.O2(str, i, stbVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) O2.getSpans(0, O2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = O2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = O2.getSpanEnd(characterStyleArr[i2]);
                O2.removeSpan(characterStyleArr[i2]);
                O2.setSpan(new br4(wtb.Fi, stbVar), spanStart, spanEnd, 0);
            }
            return O2;
        } catch (Exception e) {
            ve4.g(e, true);
            return O2;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e > 0.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.e) * 255.0f), 31);
        } else {
            canvas.save();
        }
        canvas.translate(pl.W1(this.e, 0, -pl.M(62.0f)), 0.0f);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
    }
}
