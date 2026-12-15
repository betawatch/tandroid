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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class a46 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements vxb {
    public final fd6 U;
    public final c8 V;
    public final c8 W;
    public final c8 a0;
    public final ArrayList b0;
    public final z36 c0;
    public int d0;
    public final i71 e0;
    public x36 f0;
    public ArrayList g0;
    public final e h0;
    public final FrameLayout i0;

    public a46(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.b0 = arrayList;
        this.h0 = eVar;
        this.e0 = eVar.getMessagesController().k4;
        setFitItems(true);
        c8 c = t7.c(false, false, this, R.drawable.msg_autodelete_1d, hi6.G(1, "Days", new Object[0]), false, null);
        c8 c2 = t7.c(false, false, this, R.drawable.msg_autodelete_2d, hi6.G(2, "Days", new Object[0]), false, null);
        this.a0 = c2;
        c8 c3 = t7.c(false, false, this, R.drawable.msg_autodelete_1w, hi6.G(1, "Weeks", new Object[0]), false, null);
        c8 c4 = t7.c(false, false, this, R.drawable.msg_autodelete_1m, hi6.G(1, "Months", new Object[0]), false, null);
        this.W = c4;
        c8 c5 = t7.c(false, false, this, R.drawable.msg_cancel, hi6.M0(2131753837, null), false, null);
        c8 c6 = t7.c(false, false, this, R.drawable.msg_delete, hi6.M0(2131751501, null), false, null);
        this.V = c6;
        int i = cyb.j7;
        c6.d(cyb.v0(null, i, false), cyb.v0(null, i, false));
        byte b = 3;
        arrayList.add(new y36(c, 3));
        arrayList.add(new y36(c2, 6));
        arrayList.add(new y36(c3, 0));
        arrayList.add(new y36(c4, 1));
        arrayList.add(new y36(c5, 2));
        arrayList.add(new y36(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.i0 = frameLayout;
        ezb.h(cyb.B8, null, frameLayout);
        View view = new View(context);
        ezb.Z(view, context, R.drawable.greydivider, cyb.V6);
        frameLayout.addView(view, h3f.c(-1.0f, -1));
        frameLayout.setTag(R.id.fit_width_tag, 1);
        a(frameLayout, h3f.o(-1, 8));
        z36 z36Var = new z36(this, context);
        this.c0 = z36Var;
        a(z36Var, h3f.o(-1, 48));
        z36Var.setOnClickListener(new ey5(this, eVar, (byte) 4));
        for (int i2 = 0; i2 < this.b0.size(); i2++) {
            ((y36) this.b0.get(i2)).a.setOnClickListener(new lb(this, ((y36) this.b0.get(i2)).b, b));
        }
        fd6 fd6Var = new fd6(context, null);
        this.U = fd6Var;
        fd6Var.setTag(R.id.fit_width_tag, 1);
        fd6Var.setPadding(bm.M(13.0f), 0, bm.M(13.0f), bm.M(8.0f));
        fd6Var.setTextSize(1, 13.0f);
        ezb.X(fd6Var, cyb.y8, null);
        fd6Var.setMovementMethod(LinkMovementMethod.getInstance());
        ezb.G(fd6Var, cyb.D6, null);
        fd6Var.setText(hi6.M0(2131748778, null));
        a(fd6Var, h3f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.g0 != null) {
            this.c0.b.setTranslationX((3 - Math.min(3, this.g0.size())) * bm.M(12.0f));
        }
    }

    public final void h(boolean z) {
        this.d0 = -1;
        this.i0.setVisibility(0);
        this.V.setVisibility(z ? 8 : 0);
        this.U.setVisibility(0);
        this.c0.setVisibility(8);
    }

    public void setCallback(x36 x36Var) {
        this.f0 = x36Var;
    }

    @Override // vxb
    public final void updateColors() {
        try {
            c8 c8Var = this.V;
            if (c8Var != null) {
                int i = cyb.j7;
                c8Var.d(cyb.v0(null, i, false), cyb.v0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
