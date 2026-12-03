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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class l16 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements ptb {
    public final oa6 U;
    public final a8 V;
    public final a8 W;
    public final a8 a0;
    public final ArrayList b0;
    public final k16 c0;
    public int d0;
    public final v61 e0;
    public i16 f0;
    public ArrayList g0;
    public final e h0;
    public final FrameLayout i0;

    public l16(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.b0 = arrayList;
        this.h0 = eVar;
        this.e0 = eVar.getMessagesController().k4;
        setFitItems(true);
        a8 c = r7.c(false, false, this, R.drawable.msg_autodelete_1d, qf6.G(1, "Days", new Object[0]), false, null);
        a8 c2 = r7.c(false, false, this, R.drawable.msg_autodelete_2d, qf6.G(2, "Days", new Object[0]), false, null);
        this.a0 = c2;
        a8 c3 = r7.c(false, false, this, R.drawable.msg_autodelete_1w, qf6.G(1, "Weeks", new Object[0]), false, null);
        a8 c4 = r7.c(false, false, this, R.drawable.msg_autodelete_1m, qf6.G(1, "Months", new Object[0]), false, null);
        this.W = c4;
        a8 c5 = r7.c(false, false, this, R.drawable.msg_cancel, qf6.M0(2131753836, null), false, null);
        a8 c6 = r7.c(false, false, this, R.drawable.msg_delete, qf6.M0(2131751499, null), false, null);
        this.V = c6;
        int i = wtb.p7;
        c6.d(wtb.w0(null, i, false), wtb.w0(null, i, false));
        byte b = 3;
        arrayList.add(new j16(c, 3));
        arrayList.add(new j16(c2, 6));
        arrayList.add(new j16(c3, 0));
        arrayList.add(new j16(c4, 1));
        arrayList.add(new j16(c5, 2));
        arrayList.add(new j16(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.i0 = frameLayout;
        uub.h(wtb.H8, null, frameLayout);
        View view = new View(context);
        uub.Z(view, context, R.drawable.greydivider, wtb.b7);
        frameLayout.addView(view, sye.c(-1.0f, -1));
        frameLayout.setTag(R.id.fit_width_tag, 1);
        a(frameLayout, sye.o(-1, 8));
        k16 k16Var = new k16(this, context);
        this.c0 = k16Var;
        a(k16Var, sye.o(-1, 48));
        k16Var.setOnClickListener(new sz5(this, eVar, (byte) 1));
        for (int i2 = 0; i2 < this.b0.size(); i2++) {
            ((j16) this.b0.get(i2)).a.setOnClickListener(new ib(this, ((j16) this.b0.get(i2)).b, b));
        }
        oa6 oa6Var = new oa6(context, null);
        this.U = oa6Var;
        oa6Var.setTag(R.id.fit_width_tag, 1);
        oa6Var.setPadding(pl.M(13.0f), 0, pl.M(13.0f), pl.M(8.0f));
        oa6Var.setTextSize(1, 13.0f);
        uub.X(oa6Var, wtb.E8, null);
        oa6Var.setMovementMethod(LinkMovementMethod.getInstance());
        uub.G(oa6Var, wtb.J6, null);
        oa6Var.setText(qf6.M0(2131748803, null));
        a(oa6Var, sye.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.g0 != null) {
            this.c0.b.setTranslationX((3 - Math.min(3, this.g0.size())) * pl.M(12.0f));
        }
    }

    public final void h(boolean z) {
        this.d0 = -1;
        this.i0.setVisibility(0);
        this.V.setVisibility(z ? 8 : 0);
        this.U.setVisibility(0);
        this.c0.setVisibility(8);
    }

    public void setCallback(i16 i16Var) {
        this.f0 = i16Var;
    }

    @Override // ptb
    public final void updateColors() {
        try {
            a8 a8Var = this.V;
            if (a8Var != null) {
                int i = wtb.p7;
                a8Var.d(wtb.w0(null, i, false), wtb.w0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
