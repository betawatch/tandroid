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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ud7 extends FrameLayout {
    public final ave a;
    public final be0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public ud7(Context context, ave aveVar) {
        super(context);
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = aveVar;
        setWillNotDraw(false);
        be0 be0Var = new be0(this, false);
        this.b = be0Var;
        be0Var.l = true;
        be0Var.p = pm.M(75.0f);
        be0Var.o = pm.M(48.0f);
        be0Var.x = true;
        be0Var.s = pm.M(22.0f);
        int i = 0;
        while (i < 2) {
            this.c[i] = new TextView(context);
            fwe.X(this.c[i], eve.A6, aveVar);
            this.c[i].setTypeface(pm.o());
            this.c[i].setTextSize(1, 14.0f);
            int i2 = 8;
            this.c[i].setVisibility(i == 0 ? 0 : 8);
            addView(this.c[i], f2i.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i] = new TextView(context);
            fwe.X(this.d[i], eve.t6, aveVar);
            this.d[i].setTextSize(1, 12.0f);
            TextView textView = this.d[i];
            if (i == 0) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            addView(this.d[i], f2i.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
            i++;
        }
        ImageView m = vd4.m(context, R.drawable.msg_arrowright);
        fwe.s(m, eve.J5, aveVar, PorterDuff.Mode.SRC_IN);
        addView(m, f2i.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(b3b b3bVar) {
        String str;
        be0 be0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = b3bVar.i;
            str = b3bVar.D;
            int size = arrayList.size();
            be0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            n57 n57Var = (n57) b3bVar.i.get(i);
            long j = n57Var.l.dialogId;
            TextUtils.isEmpty(str);
            be0Var.j(i2, b3bVar.c, n57Var.l);
            i2++;
            i++;
        }
        be0Var.i(i2);
        be0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[0].setText(md6.H(' ', "HashtagStoriesFound", b3bVar.J));
        } else {
            textViewArr[0].setText(c(md6.K("HashtagStoriesFoundChannel", b3bVar.J, ' ', b50.i("@", str))));
        }
        this.d[0].setText(md6.a0(null, null, 2131748990, b3bVar.C));
        return i2 > 0;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[1].setText(md6.H(' ', "HashtagMessagesFound", i));
        } else {
            textViewArr[1].setText(c(md6.K("HashtagMessagesFoundChannel", i, ' ', b50.i("@", str2))));
        }
        this.d[1].setText(md6.a0(null, null, 2131748999, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = eve.xi;
        ave aveVar = this.a;
        SpannableStringBuilder R2 = pm.R2(str, i, aveVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) R2.getSpans(0, R2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = R2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = R2.getSpanEnd(characterStyleArr[i2]);
                R2.removeSpan(characterStyleArr[i2]);
                R2.setSpan(new to4(eve.xi, aveVar), spanStart, spanEnd, 0);
            }
            return R2;
        } catch (Exception e) {
            xc4.g(e, true);
            return R2;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e > 0.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.e) * 255.0f), 31);
        } else {
            canvas.save();
        }
        canvas.translate(pm.Y1(this.e, 0, -pm.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint V0 = eve.V0(this.a);
        if (V0 == null) {
            V0 = eve.h0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), V0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
    }
}
