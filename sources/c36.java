// default package

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c36 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements bwb {
    public final hc6 U;
    public final c8 V;
    public final c8 W;
    public final c8 a0;
    public final ArrayList b0;
    public final b36 c0;
    public int d0;
    public final f71 e0;
    public z26 f0;
    public ArrayList g0;
    public final e h0;
    public final FrameLayout i0;

    public c36(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.b0 = arrayList;
        this.h0 = eVar;
        this.e0 = eVar.getMessagesController().k4;
        setFitItems(true);
        c8 c = t7.c(false, false, this, R.drawable.msg_autodelete_1d, jh6.G(1, "Days", new Object[0]), false, null);
        c8 c2 = t7.c(false, false, this, R.drawable.msg_autodelete_2d, jh6.G(2, "Days", new Object[0]), false, null);
        this.a0 = c2;
        c8 c3 = t7.c(false, false, this, R.drawable.msg_autodelete_1w, jh6.G(1, "Weeks", new Object[0]), false, null);
        c8 c4 = t7.c(false, false, this, R.drawable.msg_autodelete_1m, jh6.G(1, "Months", new Object[0]), false, null);
        this.W = c4;
        c8 c5 = t7.c(false, false, this, R.drawable.msg_cancel, jh6.M0(2131753837, null), false, null);
        c8 c6 = t7.c(false, false, this, R.drawable.msg_delete, jh6.M0(2131751501, null), false, null);
        this.V = c6;
        int i = jwb.p7;
        c6.d(jwb.x0(null, i, false), jwb.x0(null, i, false));
        byte b = 3;
        arrayList.add(new a36(c, 3));
        arrayList.add(new a36(c2, 6));
        arrayList.add(new a36(c3, 0));
        arrayList.add(new a36(c4, 1));
        arrayList.add(new a36(c5, 2));
        arrayList.add(new a36(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.i0 = frameLayout;
        hxb.h(jwb.H8, null, frameLayout);
        View view = new View(context);
        hxb.Z(view, context, R.drawable.greydivider, jwb.b7);
        frameLayout.addView(view, b1f.c(-1.0f, -1));
        frameLayout.setTag(R.id.fit_width_tag, 1);
        a(frameLayout, b1f.o(-1, 8));
        b36 b36Var = new b36(this, context);
        this.c0 = b36Var;
        a(b36Var, b1f.o(-1, 48));
        b36Var.setOnClickListener(new gx5(this, eVar, (byte) 4));
        for (int i2 = 0; i2 < this.b0.size(); i2++) {
            ((a36) this.b0.get(i2)).a.setOnClickListener(new kb(this, ((a36) this.b0.get(i2)).b, b));
        }
        hc6 hc6Var = new hc6(context, null);
        this.U = hc6Var;
        hc6Var.setTag(R.id.fit_width_tag, 1);
        hc6Var.setPadding(am.M(13.0f), 0, am.M(13.0f), am.M(8.0f));
        hc6Var.setTextSize(1, 13.0f);
        hxb.X(hc6Var, jwb.E8, null);
        hc6Var.setMovementMethod(LinkMovementMethod.getInstance());
        hxb.G(hc6Var, jwb.J6, null);
        hc6Var.setText(jh6.M0(2131748787, null));
        a(hc6Var, b1f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.g0 != null) {
            this.c0.b.setTranslationX((3 - Math.min(3, this.g0.size())) * am.M(12.0f));
        }
    }

    public final void h(boolean z) {
        this.d0 = -1;
        this.i0.setVisibility(0);
        this.V.setVisibility(z ? 8 : 0);
        this.U.setVisibility(0);
        this.c0.setVisibility(8);
    }

    public void setCallback(z26 z26Var) {
        this.f0 = z26Var;
    }

    @Override // bwb
    public final void updateColors() {
        try {
            c8 c8Var = this.V;
            if (c8Var != null) {
                int i = jwb.p7;
                c8Var.d(jwb.x0(null, i, false), jwb.x0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
