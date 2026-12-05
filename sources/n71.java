// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class n71 extends FrameLayout implements evb {
    public final hd a;
    public final un b;
    public final un c;

    public n71(Context context) {
        super(context);
        hd hdVar = new hd((byte) 6, context, this);
        this.a = hdVar;
        int i = lvb.Fi;
        hdVar.setBackground(dvb.f(i, 24.0f));
        hdVar.setImportantForAccessibility(1);
        x6f.b(hdVar, 0.02f, 1.2f);
        if (ag6.a0) {
            TextView textView = new TextView(context);
            textView.setText(ag6.M0(2131752055, null));
            textView.setGravity(17);
            zt2.s(textView, 1, 14.0f);
            jwb.X(textView, lvb.Ji, null);
            hdVar.addView(textView, j0f.e(-2, -1, 17));
        }
        un unVar = new un(true, true, true);
        this.b = unVar;
        j63 j63Var = j63.h;
        unVar.n(0.25f, 300L, j63Var);
        unVar.setCallback(hdVar);
        unVar.w(pl.M(14.0f));
        unVar.t(ag6.M0(2131752055, null), true, true);
        unVar.b = 5;
        unVar.x(pl.o());
        int i2 = lvb.Ji;
        unVar.u(lvb.w0(null, i2, false));
        un unVar2 = new un(true, true, true);
        this.c = unVar2;
        unVar2.n(0.25f, 300L, j63Var);
        unVar2.setCallback(hdVar);
        unVar2.w(pl.M(14.0f));
        unVar2.x(pl.o());
        unVar2.u(lvb.v(lvb.w0(null, i, false), lvb.p1(0.7f, lvb.w0(null, i2, false))));
        unVar2.t("", true, true);
        hdVar.setContentDescription(TextUtils.concat(unVar.i, "\t", unVar2.i));
        addView(hdVar, j0f.d(-1, 48.0f, rt7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? ag6.M0(2131752055, null) : ag6.M0(2131752007, null);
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

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Fi));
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

    @Override // evb
    public final void updateColors() {
        try {
            un unVar = this.b;
            if (unVar != null) {
                unVar.u(lvb.w0(null, lvb.Ji, false));
            }
            un unVar2 = this.c;
            if (unVar2 != null) {
                unVar2.u(lvb.v(lvb.w0(null, lvb.Fi, false), lvb.p1(0.7f, lvb.w0(null, lvb.Ji, false))));
            }
            hd hdVar = this.a;
            if (hdVar != null) {
                hdVar.invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
