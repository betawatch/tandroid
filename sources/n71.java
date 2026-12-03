// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class n71 extends FrameLayout implements ptb {
    public final hd a;
    public final un b;
    public final un c;

    public n71(Context context) {
        super(context);
        hd hdVar = new hd((byte) 6, context, this);
        this.a = hdVar;
        int i = wtb.Fi;
        hdVar.setBackground(otb.f(i, 24.0f));
        hdVar.setImportantForAccessibility(1);
        d5f.b(hdVar, 0.02f, 1.2f);
        if (qf6.a0) {
            TextView textView = new TextView(context);
            textView.setText(qf6.M0(2131752055, null));
            textView.setGravity(17);
            zt2.s(textView, 1, 14.0f);
            uub.X(textView, wtb.Ji, null);
            hdVar.addView(textView, sye.e(-2, -1, 17));
        }
        un unVar = new un(true, true, true);
        this.b = unVar;
        k63 k63Var = k63.h;
        unVar.n(0.25f, 300L, k63Var);
        unVar.setCallback(hdVar);
        unVar.w(pl.M(14.0f));
        unVar.t(qf6.M0(2131752055, null), true, true);
        unVar.b = 5;
        unVar.x(pl.o());
        int i2 = wtb.Ji;
        unVar.u(wtb.w0(null, i2, false));
        un unVar2 = new un(true, true, true);
        this.c = unVar2;
        unVar2.n(0.25f, 300L, k63Var);
        unVar2.setCallback(hdVar);
        unVar2.w(pl.M(14.0f));
        unVar2.x(pl.o());
        unVar2.u(wtb.v(wtb.w0(null, i, false), wtb.p1(0.7f, wtb.w0(null, i2, false))));
        unVar2.t("", true, true);
        hdVar.setContentDescription(TextUtils.concat(unVar.i, "\t", unVar2.i));
        addView(hdVar, sye.d(-1, 48.0f, es7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? qf6.M0(2131752055, null) : qf6.M0(2131752007, null);
        un unVar = this.b;
        unVar.t(M0, true, true);
        String j0 = j <= 0 ? "" : pl.j0(j, false, false);
        un unVar2 = this.c;
        unVar2.t(j0, true, true);
        setDisabled(j <= 0);
        hd hdVar = this.a;
        hdVar.invalidate();
        hdVar.setContentDescription(TextUtils.concat(unVar.i, "\t", unVar2.i));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Fi));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setDisabled(boolean z) {
        hd hdVar = this.a;
        hdVar.animate().cancel();
        hdVar.animate().alpha(z ? 0.65f : 1.0f).start();
        hdVar.setClickable(!z);
    }

    @Override // ptb
    public final void updateColors() {
        try {
            un unVar = this.b;
            if (unVar != null) {
                unVar.u(wtb.w0(null, wtb.Ji, false));
            }
            un unVar2 = this.c;
            if (unVar2 != null) {
                unVar2.u(wtb.v(wtb.w0(null, wtb.Fi, false), wtb.p1(0.7f, wtb.w0(null, wtb.Ji, false))));
            }
            hd hdVar = this.a;
            if (hdVar != null) {
                hdVar.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
