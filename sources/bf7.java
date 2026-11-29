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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bf7 extends FrameLayout {
    public final wqb a;
    public final id0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public bf7(Context context, wqb wqbVar) {
        super(context);
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = wqbVar;
        setWillNotDraw(false);
        id0 id0Var = new id0(this, false);
        this.b = id0Var;
        id0Var.l = true;
        id0Var.p = hm.L(75.0f);
        id0Var.o = hm.L(48.0f);
        id0Var.x = true;
        id0Var.s = hm.L(22.0f);
        int i = 0;
        while (i < 2) {
            this.c[i] = new TextView(context);
            asb.X(this.c[i], brb.G6, wqbVar);
            this.c[i].setTypeface(hm.o());
            this.c[i].setTextSize(1, 14.0f);
            int i2 = 8;
            this.c[i].setVisibility(i == 0 ? 0 : 8);
            addView(this.c[i], dve.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i] = new TextView(context);
            asb.X(this.d[i], brb.z6, wqbVar);
            this.d[i].setTextSize(1, 12.0f);
            TextView textView = this.d[i];
            if (i == 0) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            addView(this.d[i], dve.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
            i++;
        }
        ImageView k = te4.k(context, R.drawable.msg_arrowright);
        asb.s(k, brb.P5, wqbVar, PorterDuff.Mode.SRC_IN);
        addView(k, dve.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(n8b n8bVar) {
        String str;
        id0 id0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = n8bVar.i;
            str = n8bVar.D;
            int size = arrayList.size();
            id0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            s67 s67Var = (s67) n8bVar.i.get(i);
            long j = s67Var.l.dialogId;
            TextUtils.isEmpty(str);
            id0Var.j(i2, n8bVar.c, s67Var.l);
            i2++;
            i++;
        }
        id0Var.i(i2);
        id0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[0].setText(nd6.H(' ', "HashtagStoriesFound", n8bVar.J));
        } else {
            textViewArr[0].setText(c(nd6.K("HashtagStoriesFoundChannel", n8bVar.J, ' ', b10.i("@", str))));
        }
        this.d[0].setText(nd6.a0(null, null, 2131749070, n8bVar.C));
        return i2 > 0;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[1].setText(nd6.H(' ', "HashtagMessagesFound", i));
        } else {
            textViewArr[1].setText(c(nd6.K("HashtagMessagesFoundChannel", i, ' ', b10.i("@", str2))));
        }
        this.d[1].setText(nd6.a0(null, null, 2131749079, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = brb.Fi;
        wqb wqbVar = this.a;
        SpannableStringBuilder M2 = hm.M2(str, i, wqbVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) M2.getSpans(0, M2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = M2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = M2.getSpanEnd(characterStyleArr[i2]);
                M2.removeSpan(characterStyleArr[i2]);
                M2.setSpan(new kp4(brb.Fi, wqbVar), spanStart, spanEnd, 0);
            }
            return M2;
        } catch (Exception e) {
            fd4.g(e, true);
            return M2;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e > 0.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.e) * 255.0f), 31);
        } else {
            canvas.save();
        }
        canvas.translate(hm.U1(this.e, 0, -hm.L(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint U0 = brb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = brb.j0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), U0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30));
    }
}
