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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ozd extends on9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ rzd r;

    public ozd(rzd rzdVar) {
        this.r = rzdVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.b() >= this.f && qo9Var.b() < this.h;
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

    @Override // un9
    public final int b() {
        return this.c;
    }

    @Override // un9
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

    @Override // un9
    public final void f() {
        E();
        super.f();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        View view = qo9Var.a;
        int i2 = this.e;
        rzd rzdVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(rzdVar.I);
        }
        if (d(i) == 4) {
            bp5 bp5Var = (bp5) view;
            TLRPC.Chat chat = (TLRPC.Chat) rzdVar.f.get(i - this.f);
            bp5Var.e(chat, chat.title, (String) rzdVar.h.get(i - this.f), i != this.h - 1);
            bp5Var.c(rzdVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            szd szdVar = new szd(context);
            ImageView imageView = new ImageView(context);
            int i2 = fqd.g9;
            hrd.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            jl4.w(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            szdVar.addView(textView, hyg.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            szdVar.a = textView2;
            hrd.X(textView2, fqd.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            szdVar.addView(textView2, hyg.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(an.M(12.0f));
            textPaint.setTypeface(an.o());
            ya1 ya1Var = new ya1(context, new Paint(1), textPaint);
            ya1Var.setWillNotDraw(false);
            ya1Var.addView(imageView, hyg.e(-2, -2, 1));
            szdVar.addView(ya1Var, hyg.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(oo6.M0(2131743488, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            rzd rzdVar = this.r;
            rzdVar.y = szdVar;
            int i3 = rzdVar.K;
            rzdVar.y.setMessageText(i3 == 0 ? oo6.M0(2131743485, null) : i3 == 1 ? oo6.M0(2131743486, null) : oo6.M0(2131743487, null));
            co9 co9Var = new co9(-1, -2);
            ((ViewGroup.MarginLayoutParams) co9Var).bottomMargin = an.M(16.0f);
            ((ViewGroup.MarginLayoutParams) co9Var).topMargin = an.M(23.0f);
            rzdVar.y.setLayoutParams(co9Var);
            view = szdVar;
        } else if (i == 2) {
            iua iuaVar = new iua(viewGroup.getContext(), (dd9) null);
            Drawable Y0 = fqd.Y0(viewGroup.getContext(), R.drawable.greydivider, fqd.V6);
            int i4 = fqd.U6;
            ColorDrawable colorDrawable = new ColorDrawable(fqd.v0(null, i4, false));
            jr2 jr2Var = new jr2(colorDrawable, Y0);
            jr2Var.x = true;
            iuaVar.setBackground(jr2Var);
            hrd.x(iuaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = iuaVar;
        } else if (i != 3) {
            view = i != 5 ? new bp5(viewGroup.getContext(), 1, 0, false) : new n94(viewGroup.getContext(), an.M(12.0f));
        } else {
            mr5 mr5Var = new mr5(viewGroup.getContext(), fqd.F6, 21, 8, false, null);
            mr5Var.setHeight(54);
            mr5Var.setText(oo6.M0(2131748852, null));
            view = mr5Var;
        }
        return new zm9(view);
    }
}
