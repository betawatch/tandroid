// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class sv extends View {
    public final /* synthetic */ tm5 a;
    public final /* synthetic */ qx b;
    public final /* synthetic */ tv c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv(tv tvVar, Activity activity, tm5 tm5Var, qx qxVar) {
        super(activity);
        this.c = tvVar;
        this.a = tm5Var;
        this.b = qxVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        tv tvVar = this.c;
        if (tvVar.c != null) {
            canvas.save();
            o.s(this.a, canvas, tvVar, 0);
            tvVar.c.d(canvas, this);
            canvas.restore();
            tvVar.c.s = (int) getX();
            tvVar.c.w = (int) getY();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        tv tvVar = this.c;
        TL_iv.pageBlockPreformatted pageblockpreformatted = tvVar.f;
        int i4 = 1;
        if (pageblockpreformatted != null) {
            CharSequence charSequence = tvVar.h;
            qx qxVar = this.b;
            tm5 tm5Var = this.a;
            if (charSequence == null) {
                TL_iv.RichText richText = pageblockpreformatted.text;
                int M = pl.M(5000.0f);
                HashSet hashSet = o.d1;
                CharSequence z = o.z(tm5Var, qxVar.F, this, richText, richText, pageblockpreformatted, M);
                tvVar.h = z;
                TL_iv.pageBlockPreformatted pageblockpreformatted2 = tvVar.f;
                boolean z2 = pageblockpreformatted2.diff;
                String str = pageblockpreformatted2.language;
                if (z2) {
                    tvVar.h = tvVar.a(z, str);
                } else if (!TextUtils.isEmpty(str)) {
                    tvVar.h = dm2.b(tvVar.h, tvVar.f.language);
                }
            }
            ow m = o.m(tm5Var, this, tvVar.h, null, pl.M(5000.0f), 0, tvVar.f, qxVar);
            tvVar.c = m;
            if (m != null) {
                i3 = m.d.getHeight();
                int lineCount = tvVar.c.d.getLineCount();
                int i5 = 1;
                for (int i6 = 0; i6 < lineCount; i6++) {
                    i5 = Math.max((int) Math.ceil(tvVar.c.d.getLineWidth(i6)), i5);
                }
                if (tvVar.f.diff && (staticLayout2 = tvVar.c.d) != null) {
                    i5 = Math.max((int) Math.ceil(staticLayout2.getPaint().measureText("m") * tvVar.f.diffColumns), i5);
                }
                tvVar.r = 0;
                if (tvVar.f.continuesNext && (staticLayout = tvVar.c.d) != null && staticLayout.getLineCount() > 1) {
                    StaticLayout staticLayout3 = tvVar.c.d;
                    int lineCount2 = staticLayout3.getLineCount() - 1;
                    int max = Math.max(0, (staticLayout3.getLineBottom(0) - staticLayout3.getLineTop(0)) - (staticLayout3.getLineBottom(lineCount2) - staticLayout3.getLineTop(lineCount2)));
                    tvVar.r = max;
                    i3 += max;
                }
                i4 = i5;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(pl.M(32.0f) + i4, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tv tvVar = this.c;
        return o.i(this.a, this.b, motionEvent, tvVar, tvVar.c, 0, 0) || super.onTouchEvent(motionEvent);
    }
}
