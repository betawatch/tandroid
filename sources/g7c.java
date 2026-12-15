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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g7c extends cg9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ j7c r;

    public g7c(j7c j7cVar) {
        this.r = j7cVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.b() >= this.f && eh9Var.b() < this.h;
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

    @Override // ig9
    public final int b() {
        return this.c;
    }

    @Override // ig9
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

    @Override // ig9
    public final void f() {
        E();
        super.f();
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        View view = eh9Var.a;
        int i2 = this.e;
        j7c j7cVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(j7cVar.F);
        }
        if (d(i) == 4) {
            jj5 jj5Var = (jj5) view;
            TLRPC.Chat chat = (TLRPC.Chat) j7cVar.f.get(i - this.f);
            jj5Var.e(chat, chat.title, (String) j7cVar.h.get(i - this.f), i != this.h - 1);
            jj5Var.c(j7cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            k7c k7cVar = new k7c(context);
            ImageView imageView = new ImageView(context);
            int i2 = cyb.g9;
            ezb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            zu2.s(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            k7cVar.addView(textView, h3f.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            k7cVar.a = textView2;
            ezb.X(textView2, cyb.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            k7cVar.addView(textView2, h3f.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(bm.M(12.0f));
            textPaint.setTypeface(bm.o());
            p91 p91Var = new p91(context, new Paint(1), textPaint);
            p91Var.setWillNotDraw(false);
            p91Var.addView(imageView, h3f.e(-2, -2, 1));
            k7cVar.addView(p91Var, h3f.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(hi6.M0(2131743597, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            j7c j7cVar = this.r;
            j7cVar.y = k7cVar;
            int i3 = j7cVar.H;
            j7cVar.y.setMessageText(i3 == 0 ? hi6.M0(2131743594, null) : i3 == 1 ? hi6.M0(2131743595, null) : hi6.M0(2131743596, null));
            qg9 qg9Var = new qg9(-1, -2);
            ((ViewGroup.MarginLayoutParams) qg9Var).bottomMargin = bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) qg9Var).topMargin = bm.M(23.0f);
            j7cVar.y.setLayoutParams(qg9Var);
            view = k7cVar;
        } else if (i == 2) {
            zla zlaVar = new zla(viewGroup.getContext(), (ps9) null);
            Drawable W0 = cyb.W0(viewGroup.getContext(), R.drawable.greydivider, cyb.V6);
            int i4 = cyb.U6;
            ColorDrawable colorDrawable = new ColorDrawable(cyb.v0(null, i4, false));
            lp2 lp2Var = new lp2(colorDrawable, W0);
            lp2Var.x = true;
            zlaVar.setBackground(lp2Var);
            ezb.x(zlaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = zlaVar;
        } else if (i != 3) {
            view = i != 5 ? new jj5(viewGroup.getContext(), 1, 0, false) : new t54(viewGroup.getContext(), bm.M(12.0f));
        } else {
            vl5 vl5Var = new vl5(viewGroup.getContext(), cyb.F6, 21, 8, false, null);
            vl5Var.setHeight(54);
            vl5Var.setText(hi6.M0(2131748931, null));
            view = vl5Var;
        }
        return new nf9(view);
    }
}
