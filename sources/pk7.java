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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pk7 extends FrameLayout {
    public final ule a;
    public final he0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public pk7(Context context, ule uleVar) {
        super(context);
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = uleVar;
        setWillNotDraw(false);
        he0 he0Var = new he0(this, false);
        this.b = he0Var;
        he0Var.l = true;
        he0Var.p = nm.M(75.0f);
        he0Var.o = nm.M(48.0f);
        he0Var.x = true;
        he0Var.s = nm.M(22.0f);
        int i = 0;
        while (i < 2) {
            this.c[i] = new TextView(context);
            ane.X(this.c[i], yle.A6, uleVar);
            this.c[i].setTypeface(nm.o());
            this.c[i].setTextSize(1, 14.0f);
            int i2 = 8;
            this.c[i].setVisibility(i == 0 ? 0 : 8);
            addView(this.c[i], euh.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i] = new TextView(context);
            ane.X(this.d[i], yle.t6, uleVar);
            this.d[i].setTextSize(1, 12.0f);
            TextView textView = this.d[i];
            if (i == 0) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            addView(this.d[i], euh.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
            i++;
        }
        ImageView l = sh4.l(context, R.drawable.msg_arrowright);
        ane.s(l, yle.J5, uleVar, PorterDuff.Mode.SRC_IN);
        addView(l, euh.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(kfb kfbVar) {
        String str;
        he0 he0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = kfbVar.i;
            str = kfbVar.D;
            int size = arrayList.size();
            he0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            dc7 dc7Var = (dc7) kfbVar.i.get(i);
            long j = dc7Var.l.dialogId;
            TextUtils.isEmpty(str);
            he0Var.j(i2, kfbVar.c, dc7Var.l);
            i2++;
            i++;
        }
        he0Var.i(i2);
        he0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[0].setText(fj6.H(' ', "HashtagStoriesFound", kfbVar.J));
        } else {
            textViewArr[0].setText(c(fj6.K("HashtagStoriesFoundChannel", kfbVar.J, ' ', h50.i("@", str))));
        }
        this.d[0].setText(fj6.a0(null, null, 2131748990, kfbVar.C));
        return i2 > 0;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[1].setText(fj6.H(' ', "HashtagMessagesFound", i));
        } else {
            textViewArr[1].setText(c(fj6.K("HashtagMessagesFoundChannel", i, ' ', h50.i("@", str2))));
        }
        this.d[1].setText(fj6.a0(null, null, 2131748999, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = yle.xi;
        ule uleVar = this.a;
        SpannableStringBuilder R2 = nm.R2(str, i, uleVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) R2.getSpans(0, R2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = R2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = R2.getSpanEnd(characterStyleArr[i2]);
                R2.removeSpan(characterStyleArr[i2]);
                R2.setSpan(new bt4(yle.xi, uleVar), spanStart, spanEnd, 0);
            }
            return R2;
        } catch (Exception e) {
            ug4.g(e, true);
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
        canvas.translate(nm.Y1(this.e, 0, -nm.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint V0 = yle.V0(this.a);
        if (V0 == null) {
            V0 = yle.h0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), V0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30));
    }
}
