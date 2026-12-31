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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a16 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements tue {
    public final aa6 a0;
    public final c8 b0;
    public final c8 c0;
    public final c8 d0;
    public final ArrayList e0;
    public final z06 f0;
    public int g0;
    public final e71 h0;
    public x06 i0;
    public ArrayList j0;
    public final e k0;
    public final FrameLayout l0;

    public a16(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.e0 = arrayList;
        this.k0 = eVar;
        this.h0 = eVar.getMessagesController().n4;
        setFitItems(true);
        c8 c = t7.c(false, false, this, R.drawable.msg_autodelete_1d, rf6.G(1, "Days", new Object[0]), false, null);
        c8 c2 = t7.c(false, false, this, R.drawable.msg_autodelete_2d, rf6.G(2, "Days", new Object[0]), false, null);
        this.d0 = c2;
        c8 c3 = t7.c(false, false, this, R.drawable.msg_autodelete_1w, rf6.G(1, "Weeks", new Object[0]), false, null);
        c8 c4 = t7.c(false, false, this, R.drawable.msg_autodelete_1m, rf6.G(1, "Months", new Object[0]), false, null);
        this.c0 = c4;
        c8 c5 = t7.c(false, false, this, R.drawable.msg_cancel, rf6.M0(2131753805, null), false, null);
        c8 c6 = t7.c(false, false, this, R.drawable.msg_delete, rf6.M0(2131751465, null), false, null);
        this.b0 = c6;
        int i = ave.j7;
        c6.d(ave.v0(null, i, false), ave.v0(null, i, false));
        byte b = 3;
        arrayList.add(new y06(c, 3));
        arrayList.add(new y06(c2, 6));
        arrayList.add(new y06(c3, 0));
        arrayList.add(new y06(c4, 1));
        arrayList.add(new y06(c5, 2));
        arrayList.add(new y06(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.l0 = frameLayout;
        bwe.h(ave.B8, null, frameLayout);
        View view = new View(context);
        bwe.Z(view, context, R.drawable.greydivider, ave.V6);
        frameLayout.addView(view, g2i.c(-1.0f, -1));
        frameLayout.setTag(R.id.fit_width_tag, 1);
        a(frameLayout, g2i.o(-1, 8));
        z06 z06Var = new z06(this, context);
        this.f0 = z06Var;
        a(z06Var, g2i.o(-1, 48));
        z06Var.setOnClickListener(new kx5(this, eVar, b));
        for (int i2 = 0; i2 < this.e0.size(); i2++) {
            ((y06) this.e0.get(i2)).a.setOnClickListener(new lb(this, ((y06) this.e0.get(i2)).b, b));
        }
        aa6 aa6Var = new aa6(context, null);
        this.a0 = aa6Var;
        aa6Var.setTag(R.id.fit_width_tag, 1);
        aa6Var.setPadding(pm.M(13.0f), 0, pm.M(13.0f), pm.M(8.0f));
        aa6Var.setTextSize(1, 13.0f);
        bwe.X(aa6Var, ave.y8, null);
        aa6Var.setMovementMethod(LinkMovementMethod.getInstance());
        bwe.G(aa6Var, ave.D6, null);
        aa6Var.setText(rf6.M0(2131748699, null));
        a(aa6Var, g2i.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.j0 != null) {
            this.f0.b.setTranslationX((3 - Math.min(3, this.j0.size())) * pm.M(12.0f));
        }
    }

    public final void h(boolean z) {
        this.g0 = -1;
        this.l0.setVisibility(0);
        this.b0.setVisibility(z ? 8 : 0);
        this.a0.setVisibility(0);
        this.f0.setVisibility(8);
    }

    public void setCallback(x06 x06Var) {
        this.i0 = x06Var;
    }

    @Override // tue
    public final void updateColors() {
        try {
            c8 c8Var = this.b0;
            if (c8Var != null) {
                int i = ave.j7;
                c8Var.d(ave.v0(null, i, false), ave.v0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
