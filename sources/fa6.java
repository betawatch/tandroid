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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fa6 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements ypd {
    public final nj6 a0;
    public final c8 b0;
    public final c8 c0;
    public final c8 d0;
    public final ArrayList e0;
    public final ea6 f0;
    public int g0;
    public final s81 h0;
    public ca6 i0;
    public ArrayList j0;
    public final e k0;
    public final FrameLayout l0;

    public fa6(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.e0 = arrayList;
        this.k0 = eVar;
        this.h0 = eVar.getMessagesController().n4;
        setFitItems(true);
        c8 c = t7.c(false, false, this, R.drawable.msg_autodelete_1d, oo6.G(1, "Days", new Object[0]), false, null);
        c8 c2 = t7.c(false, false, this, R.drawable.msg_autodelete_2d, oo6.G(2, "Days", new Object[0]), false, null);
        this.d0 = c2;
        c8 c3 = t7.c(false, false, this, R.drawable.msg_autodelete_1w, oo6.G(1, "Weeks", new Object[0]), false, null);
        c8 c4 = t7.c(false, false, this, R.drawable.msg_autodelete_1m, oo6.G(1, "Months", new Object[0]), false, null);
        this.c0 = c4;
        c8 c5 = t7.c(false, false, this, R.drawable.msg_cancel, oo6.M0(2131753805, null), false, null);
        c8 c6 = t7.c(false, false, this, R.drawable.msg_delete, oo6.M0(2131751465, null), false, null);
        this.b0 = c6;
        int i = fqd.j7;
        c6.d(fqd.v0(null, i, false), fqd.v0(null, i, false));
        byte b = 3;
        arrayList.add(new da6(c, 3));
        arrayList.add(new da6(c2, 6));
        arrayList.add(new da6(c3, 0));
        arrayList.add(new da6(c4, 1));
        arrayList.add(new da6(c5, 2));
        arrayList.add(new da6(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.l0 = frameLayout;
        hrd.h(fqd.B8, null, frameLayout);
        View view = new View(context);
        hrd.Z(view, context, R.drawable.greydivider, fqd.V6);
        frameLayout.addView(view, hyg.c(-1.0f, -1));
        frameLayout.setTag(R.id.fit_width_tag, 1);
        a(frameLayout, hyg.o(-1, 8));
        ea6 ea6Var = new ea6(this, context);
        this.f0 = ea6Var;
        a(ea6Var, hyg.o(-1, 48));
        ea6Var.setOnClickListener(new h46(this, eVar, (byte) 4));
        for (int i2 = 0; i2 < this.e0.size(); i2++) {
            ((da6) this.e0.get(i2)).a.setOnClickListener(new lb(this, ((da6) this.e0.get(i2)).b, b));
        }
        nj6 nj6Var = new nj6(context, null);
        this.a0 = nj6Var;
        nj6Var.setTag(R.id.fit_width_tag, 1);
        nj6Var.setPadding(an.M(13.0f), 0, an.M(13.0f), an.M(8.0f));
        nj6Var.setTextSize(1, 13.0f);
        hrd.X(nj6Var, fqd.y8, null);
        nj6Var.setMovementMethod(LinkMovementMethod.getInstance());
        hrd.G(nj6Var, fqd.D6, null);
        nj6Var.setText(oo6.M0(2131748699, null));
        a(nj6Var, hyg.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.j0 != null) {
            this.f0.b.setTranslationX((3 - Math.min(3, this.j0.size())) * an.M(12.0f));
        }
    }

    public final void h(boolean z) {
        this.g0 = -1;
        this.l0.setVisibility(0);
        this.b0.setVisibility(z ? 8 : 0);
        this.a0.setVisibility(0);
        this.f0.setVisibility(8);
    }

    public void setCallback(ca6 ca6Var) {
        this.i0 = ca6Var;
    }

    @Override // ypd
    public final void updateColors() {
        try {
            c8 c8Var = this.b0;
            if (c8Var != null) {
                int i = fqd.j7;
                c8Var.d(fqd.v0(null, i, false), fqd.v0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
