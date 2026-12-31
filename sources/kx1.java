// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kx1 extends pba {
    public final /* synthetic */ ChatActivityEnterView I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx1(ChatActivityEnterView chatActivityEnterView, final Context context, final wu1 wu1Var, gg7 gg7Var, final boolean z, bnc bncVar, khd khdVar, final cg cgVar, wue wueVar) {
        super(context);
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new ep((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = bncVar;
        this.t = khdVar;
        ju5 ju5Var = new ju5((byte) 27, context, this);
        this.u = ju5Var;
        ju5Var.setLayoutParams(g2i.c(-2.0f, -2));
        setContentView(ju5Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        bwe.x(ju5Var, mutate, ave.A8, wueVar, PorterDuff.Mode.MULTIPLY);
        ju5Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        ju5Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((wu1Var == null ? pm.q.x : wu1Var.q1.getWidth()) * 0.75f);
        lba lbaVar = new lba(context, width, pm.M(450.0f));
        this.p = lbaVar;
        lbaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        bwe.X(textView, ave.g5, wueVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(rf6.M0(2131745123, null));
        textView.setTypeface(pm.o(), 1);
        int M = pm.M(18.0f);
        textView.setPadding(M, pm.M(12.0f), M, pm.M(12.0f));
        lbaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<tuc> arrayList = khdVar.peers;
        rb9 rb9Var = new rb9(context, null);
        this.w = rb9Var;
        l86 l86Var = new l86();
        this.x = l86Var;
        rb9Var.setLayoutManager(l86Var);
        rb9Var.setAdapter(new mba(wueVar, arrayList, gg7Var, width, bncVar));
        rb9Var.l(new q87(this, (byte) 28));
        rb9Var.setOnItemClickListener(new fb9(arrayList, context, wu1Var, z, cgVar) { // from class: kba
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ wu1 d;
            public final /* synthetic */ cg e;

            {
                this.e = cgVar;
            }

            @Override // fb9
            public final void f(int i, View view) {
                kx1.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        rb9Var.setOverScrollMode(2);
        frameLayout.addView(rb9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(ws7.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, g2i.c(4.0f, -1));
        lbaVar.addView(frameLayout, g2i.c(-2.0f, -1));
        ju5Var.addView(lbaVar);
    }

    @Override // pba, o8, android.widget.PopupWindow
    public final void dismiss() {
        ArrayList arrayList = this.A;
        ChatActivityEnterView chatActivityEnterView = this.I;
        if (chatActivityEnterView.u0 != this) {
            super.dismiss();
            return;
        }
        chatActivityEnterView.u0 = null;
        int i = 0;
        if (!this.r) {
            l(new ata[0]);
            chatActivityEnterView.t0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ata) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
