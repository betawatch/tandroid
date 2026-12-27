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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cx extends View {
    public final /* synthetic */ xu5 a;
    public final /* synthetic */ bz b;
    public final /* synthetic */ dx c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx(dx dxVar, Activity activity, xu5 xu5Var, bz bzVar) {
        super(activity);
        this.c = dxVar;
        this.a = xu5Var;
        this.b = bzVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        dx dxVar = this.c;
        if (dxVar.c != null) {
            canvas.save();
            o.s(this.a, canvas, dxVar, 0);
            dxVar.c.d(canvas, this);
            canvas.restore();
            dxVar.c.s = (int) getX();
            dxVar.c.w = (int) getY();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        dx dxVar = this.c;
        TL_iv.pageBlockPreformatted pageblockpreformatted = dxVar.f;
        int i4 = 1;
        if (pageblockpreformatted != null) {
            CharSequence charSequence = dxVar.h;
            bz bzVar = this.b;
            xu5 xu5Var = this.a;
            if (charSequence == null) {
                TL_iv.RichText richText = pageblockpreformatted.text;
                int M = an.M(5000.0f);
                HashSet hashSet = o.g1;
                CharSequence z = o.z(xu5Var, bzVar.I, this, richText, richText, pageblockpreformatted, M);
                dxVar.h = z;
                TL_iv.pageBlockPreformatted pageblockpreformatted2 = dxVar.f;
                boolean z2 = pageblockpreformatted2.diff;
                String str = pageblockpreformatted2.language;
                if (z2) {
                    dxVar.h = dxVar.a(z, str);
                } else if (!TextUtils.isEmpty(str)) {
                    dxVar.h = to2.b(dxVar.h, dxVar.f.language);
                }
            }
            yx m = o.m(xu5Var, this, dxVar.h, null, an.M(5000.0f), 0, dxVar.f, bzVar);
            dxVar.c = m;
            if (m != null) {
                i3 = m.d.getHeight();
                int lineCount = dxVar.c.d.getLineCount();
                int i5 = 1;
                for (int i6 = 0; i6 < lineCount; i6++) {
                    i5 = Math.max((int) Math.ceil(dxVar.c.d.getLineWidth(i6)), i5);
                }
                if (dxVar.f.diff && (staticLayout2 = dxVar.c.d) != null) {
                    i5 = Math.max((int) Math.ceil(staticLayout2.getPaint().measureText("m") * dxVar.f.diffColumns), i5);
                }
                dxVar.r = 0;
                if (dxVar.f.continuesNext && (staticLayout = dxVar.c.d) != null && staticLayout.getLineCount() > 1) {
                    StaticLayout staticLayout3 = dxVar.c.d;
                    int lineCount2 = staticLayout3.getLineCount() - 1;
                    int max = Math.max(0, (staticLayout3.getLineBottom(0) - staticLayout3.getLineTop(0)) - (staticLayout3.getLineBottom(lineCount2) - staticLayout3.getLineTop(lineCount2)));
                    dxVar.r = max;
                    i3 += max;
                }
                i4 = i5;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(an.M(32.0f) + i4, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dx dxVar = this.c;
        return o.i(this.a, this.b, motionEvent, dxVar, dxVar.c, 0, 0) || super.onTouchEvent(motionEvent);
    }
}
