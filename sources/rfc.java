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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rfc extends an9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ ufc r;

    public rfc(ufc ufcVar) {
        this.r = ufcVar;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.b() >= this.f && co9Var.b() < this.h;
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

    @Override // gn9
    public final int b() {
        return this.c;
    }

    @Override // gn9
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

    @Override // gn9
    public final void f() {
        E();
        super.f();
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        View view = co9Var.a;
        int i2 = this.e;
        ufc ufcVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(ufcVar.I);
        }
        if (d(i) == 4) {
            fo5 fo5Var = (fo5) view;
            TLRPC.Chat chat = (TLRPC.Chat) ufcVar.f.get(i - this.f);
            fo5Var.e(chat, chat.title, (String) ufcVar.h.get(i - this.f), i != this.h - 1);
            fo5Var.c(ufcVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            vfc vfcVar = new vfc(context);
            ImageView imageView = new ImageView(context);
            int i2 = j6c.g9;
            m7c.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            nk4.w(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            vfcVar.addView(textView, zdf.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            vfcVar.a = textView2;
            m7c.X(textView2, j6c.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            vfcVar.addView(textView2, zdf.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(cm.M(12.0f));
            textPaint.setTypeface(cm.o());
            ga1 ga1Var = new ga1(context, new Paint(1), textPaint);
            ga1Var.setWillNotDraw(false);
            ga1Var.addView(imageView, zdf.e(-2, -2, 1));
            vfcVar.addView(ga1Var, zdf.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(on6.M0(2131743561, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            ufc ufcVar = this.r;
            ufcVar.y = vfcVar;
            int i3 = ufcVar.K;
            ufcVar.y.setMessageText(i3 == 0 ? on6.M0(2131743558, null) : i3 == 1 ? on6.M0(2131743559, null) : on6.M0(2131743560, null));
            on9 on9Var = new on9(-1, -2);
            ((ViewGroup.MarginLayoutParams) on9Var).bottomMargin = cm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) on9Var).topMargin = cm.M(23.0f);
            ufcVar.y.setLayoutParams(on9Var);
            view = vfcVar;
        } else if (i == 2) {
            aua auaVar = new aua(viewGroup.getContext(), (le9) null);
            Drawable W0 = j6c.W0(viewGroup.getContext(), R.drawable.greydivider, j6c.V6);
            int i4 = j6c.U6;
            ColorDrawable colorDrawable = new ColorDrawable(j6c.v0(null, i4, false));
            pq2 pq2Var = new pq2(colorDrawable, W0);
            pq2Var.x = true;
            auaVar.setBackground(pq2Var);
            m7c.x(auaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = auaVar;
        } else if (i != 3) {
            view = i != 5 ? new fo5(viewGroup.getContext(), 1, 0, false) : new n84(viewGroup.getContext(), cm.M(12.0f));
        } else {
            qq5 qq5Var = new qq5(viewGroup.getContext(), j6c.F6, 21, 8, false, null);
            qq5Var.setHeight(54);
            qq5Var.setText(on6.M0(2131748895, null));
            view = qq5Var;
        }
        return new lm9(view);
    }
}
