// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a1e extends no9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ d1e r;

    public a1e(d1e d1eVar) {
        this.r = d1eVar;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.b() >= this.f && pp9Var.b() < this.h;
    }

    public final void E() {
        this.e = -1;
        this.f = -1;
        this.h = -1;
        this.n = -1;
        this.c = 2;
        this.d = true;
        ArrayList arrayList = this.r.f;
        if (arrayList.isEmpty()) {
            return;
        }
        int i = this.c;
        int i2 = i + 1;
        this.e = i;
        int i3 = i + 2;
        this.c = i3;
        this.f = i2;
        int size = (arrayList.size() - 1) + i3;
        this.h = size;
        this.c = size + 1;
        this.n = size;
    }

    @Override // to9
    public final int b() {
        return this.c;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == this.d) {
            return 2;
        }
        if (i == this.e) {
            return 3;
        }
        return i == this.n ? 5 : 4;
    }

    @Override // to9
    public final void f() {
        E();
        super.f();
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        View view = pp9Var.a;
        int i2 = this.e;
        d1e d1eVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(d1eVar.I);
        }
        if (d(i) == 4) {
            dp5 dp5Var = (dp5) view;
            TLRPC.Chat chat = (TLRPC.Chat) d1eVar.f.get(i - this.f);
            dp5Var.e(chat, chat.title, (String) d1eVar.h.get(i - this.f), i != this.h - 1);
            dp5Var.c(d1eVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            e1e e1eVar = new e1e(context);
            ImageView imageView = new ImageView(context);
            int i2 = ord.g9;
            qsd.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            kl4.w(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            e1eVar.addView(textView, tzg.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            e1eVar.a = textView2;
            qsd.X(textView2, ord.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            e1eVar.addView(textView2, tzg.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(an.M(12.0f));
            textPaint.setTypeface(an.o());
            za1 za1Var = new za1(context, new Paint(1), textPaint);
            za1Var.setWillNotDraw(false);
            za1Var.addView(imageView, tzg.e(-2, -2, 1));
            e1eVar.addView(za1Var, tzg.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(qo6.M0(2131743488, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            d1e d1eVar = this.r;
            d1eVar.y = e1eVar;
            int i3 = d1eVar.K;
            d1eVar.y.setMessageText(i3 == 0 ? qo6.M0(2131743485, null) : i3 == 1 ? qo6.M0(2131743486, null) : qo6.M0(2131743487, null));
            bp9 bp9Var = new bp9(-1, -2);
            ((ViewGroup.MarginLayoutParams) bp9Var).bottomMargin = an.M(16.0f);
            ((ViewGroup.MarginLayoutParams) bp9Var).topMargin = an.M(23.0f);
            d1eVar.y.setLayoutParams(bp9Var);
            view = e1eVar;
        } else if (i == 2) {
            iva ivaVar = new iva(viewGroup.getContext(), (de9) null);
            Drawable Y0 = ord.Y0(viewGroup.getContext(), R.drawable.greydivider, ord.V6);
            int i4 = ord.U6;
            ColorDrawable colorDrawable = new ColorDrawable(ord.v0(null, i4, false));
            kr2 kr2Var = new kr2(colorDrawable, Y0);
            kr2Var.x = true;
            ivaVar.setBackground(kr2Var);
            qsd.x(ivaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = ivaVar;
        } else if (i != 3) {
            view = i != 5 ? new dp5(viewGroup.getContext(), 1, 0, false) : new o94(viewGroup.getContext(), an.M(12.0f));
        } else {
            or5 or5Var = new or5(viewGroup.getContext(), ord.F6, 21, 8, false, null);
            or5Var.setHeight(54);
            or5Var.setText(qo6.M0(2131748852, null));
            view = or5Var;
        }
        return new yn9(view);
    }
}
