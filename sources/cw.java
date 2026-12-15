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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cw extends View {
    public final /* synthetic */ jp5 a;
    public final /* synthetic */ ay b;
    public final /* synthetic */ dw c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw(dw dwVar, Activity activity, jp5 jp5Var, ay ayVar) {
        super(activity);
        this.c = dwVar;
        this.a = jp5Var;
        this.b = ayVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        dw dwVar = this.c;
        if (dwVar.c != null) {
            canvas.save();
            o.s(this.a, canvas, dwVar, 0);
            dwVar.c.d(canvas, this);
            canvas.restore();
            dwVar.c.s = (int) getX();
            dwVar.c.w = (int) getY();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        dw dwVar = this.c;
        TL_iv.pageBlockPreformatted pageblockpreformatted = dwVar.f;
        int i4 = 1;
        if (pageblockpreformatted != null) {
            CharSequence charSequence = dwVar.h;
            ay ayVar = this.b;
            jp5 jp5Var = this.a;
            if (charSequence == null) {
                TL_iv.RichText richText = pageblockpreformatted.text;
                int M = bm.M(5000.0f);
                HashSet hashSet = o.d1;
                CharSequence z = o.z(jp5Var, ayVar.F, this, richText, richText, pageblockpreformatted, M);
                dwVar.h = z;
                TL_iv.pageBlockPreformatted pageblockpreformatted2 = dwVar.f;
                boolean z2 = pageblockpreformatted2.diff;
                String str = pageblockpreformatted2.language;
                if (z2) {
                    dwVar.h = dwVar.a(z, str);
                } else if (!TextUtils.isEmpty(str)) {
                    dwVar.h = xm2.b(dwVar.h, dwVar.f.language);
                }
            }
            yw m = o.m(jp5Var, this, dwVar.h, null, bm.M(5000.0f), 0, dwVar.f, ayVar);
            dwVar.c = m;
            if (m != null) {
                i3 = m.d.getHeight();
                int lineCount = dwVar.c.d.getLineCount();
                int i5 = 1;
                for (int i6 = 0; i6 < lineCount; i6++) {
                    i5 = Math.max((int) Math.ceil(dwVar.c.d.getLineWidth(i6)), i5);
                }
                if (dwVar.f.diff && (staticLayout2 = dwVar.c.d) != null) {
                    i5 = Math.max((int) Math.ceil(staticLayout2.getPaint().measureText("m") * dwVar.f.diffColumns), i5);
                }
                dwVar.r = 0;
                if (dwVar.f.continuesNext && (staticLayout = dwVar.c.d) != null && staticLayout.getLineCount() > 1) {
                    StaticLayout staticLayout3 = dwVar.c.d;
                    int lineCount2 = staticLayout3.getLineCount() - 1;
                    int max = Math.max(0, (staticLayout3.getLineBottom(0) - staticLayout3.getLineTop(0)) - (staticLayout3.getLineBottom(lineCount2) - staticLayout3.getLineTop(lineCount2)));
                    dwVar.r = max;
                    i3 += max;
                }
                i4 = i5;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(bm.M(32.0f) + i4, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dw dwVar = this.c;
        return o.i(this.a, this.b, motionEvent, dwVar, dwVar.c, 0, 0) || super.onTouchEvent(motionEvent);
    }
}
