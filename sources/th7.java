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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class th7 extends FrameLayout {
    public final nvb a;
    public final ld0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public th7(Context context, nvb nvbVar) {
        super(context);
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = nvbVar;
        setWillNotDraw(false);
        ld0 ld0Var = new ld0(this, false);
        this.b = ld0Var;
        ld0Var.l = true;
        ld0Var.p = ul.M(75.0f);
        ld0Var.o = ul.M(48.0f);
        ld0Var.x = true;
        ld0Var.s = ul.M(22.0f);
        int i = 0;
        while (i < 2) {
            this.c[i] = new TextView(context);
            qwb.X(this.c[i], svb.G6, nvbVar);
            this.c[i].setTypeface(ul.o());
            this.c[i].setTextSize(1, 14.0f);
            int i2 = 8;
            this.c[i].setVisibility(i == 0 ? 0 : 8);
            addView(this.c[i], n0f.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i] = new TextView(context);
            qwb.X(this.d[i], svb.z6, nvbVar);
            this.d[i].setTextSize(1, 12.0f);
            TextView textView = this.d[i];
            if (i == 0) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            addView(this.d[i], n0f.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
            i++;
        }
        ImageView k = xg4.k(context, R.drawable.msg_arrowright);
        qwb.s(k, svb.P5, nvbVar, PorterDuff.Mode.SRC_IN);
        addView(k, n0f.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(jdb jdbVar) {
        String str;
        ld0 ld0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = jdbVar.i;
            str = jdbVar.D;
            int size = arrayList.size();
            ld0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            k97 k97Var = (k97) jdbVar.i.get(i);
            long j = k97Var.l.dialogId;
            TextUtils.isEmpty(str);
            ld0Var.j(i2, jdbVar.c, k97Var.l);
            i2++;
            i++;
        }
        ld0Var.i(i2);
        ld0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[0].setText(fg6.H(' ', "HashtagStoriesFound", jdbVar.J));
        } else {
            textViewArr[0].setText(c(fg6.K("HashtagStoriesFoundChannel", jdbVar.J, ' ', f10.i("@", str))));
        }
        this.d[0].setText(fg6.a0(null, null, 2131749095, jdbVar.C));
        return i2 > 0;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[1].setText(fg6.H(' ', "HashtagMessagesFound", i));
        } else {
            textViewArr[1].setText(c(fg6.K("HashtagMessagesFoundChannel", i, ' ', f10.i("@", str2))));
        }
        this.d[1].setText(fg6.a0(null, null, 2131749104, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = svb.Di;
        nvb nvbVar = this.a;
        SpannableStringBuilder O2 = ul.O2(str, i, nvbVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) O2.getSpans(0, O2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = O2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = O2.getSpanEnd(characterStyleArr[i2]);
                O2.removeSpan(characterStyleArr[i2]);
                O2.setSpan(new lr4(svb.Di, nvbVar), spanStart, spanEnd, 0);
            }
            return O2;
        } catch (Exception e) {
            if4.g(e, true);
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
        canvas.translate(ul.W1(this.e, 0, -ul.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint V0 = svb.V0("paintDivider", this.a);
        if (V0 == null) {
            V0 = svb.j0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), V0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30));
    }
}
