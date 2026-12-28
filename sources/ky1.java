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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ky1 extends dga {
    public final /* synthetic */ ChatActivityEnterView I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky1(ChatActivityEnterView chatActivityEnterView, final Context context, final yv1 yv1Var, gj7 gj7Var, final boolean z, cic cicVar, o6d o6dVar, final ag agVar, wie wieVar) {
        super(context);
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new cp((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = cicVar;
        this.t = o6dVar;
        sx5 sx5Var = new sx5((byte) 26, context, this);
        this.u = sx5Var;
        sx5Var.setLayoutParams(nqh.c(-2.0f, -2));
        setContentView(sx5Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        cke.x(sx5Var, mutate, aje.A8, wieVar, PorterDuff.Mode.MULTIPLY);
        sx5Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        sx5Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((yv1Var == null ? nm.q.x : yv1Var.q1.getWidth()) * 0.75f);
        zfa zfaVar = new zfa(context, width, nm.M(450.0f));
        this.p = zfaVar;
        zfaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        cke.X(textView, aje.g5, wieVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ki6.M0(2131745156, null));
        textView.setTypeface(nm.o(), 1);
        int M = nm.M(18.0f);
        textView.setPadding(M, nm.M(12.0f), M, nm.M(12.0f));
        zfaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<snc> arrayList = o6dVar.peers;
        kf9 kf9Var = new kf9(context, null);
        this.w = kf9Var;
        tb6 tb6Var = new tb6();
        this.x = tb6Var;
        kf9Var.setLayoutManager(tb6Var);
        kf9Var.setAdapter(new aga(wieVar, arrayList, gj7Var, width, cicVar));
        kf9Var.l(new rc7(this, (byte) 27));
        kf9Var.setOnItemClickListener(new ye9(arrayList, context, yv1Var, z, agVar) { // from class: yfa
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ yv1 d;
            public final /* synthetic */ ag e;

            {
                this.e = agVar;
            }

            @Override // ye9
            public final void f(int i, View view) {
                ky1.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        kf9Var.setOverScrollMode(2);
        frameLayout.addView(kf9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(yv7.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, nqh.c(4.0f, -1));
        zfaVar.addView(frameLayout, nqh.c(-2.0f, -1));
        sx5Var.addView(zfaVar);
    }

    @Override // dga, m8, android.widget.PopupWindow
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
            l(new xxa[0]);
            chatActivityEnterView.t0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xxa) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
