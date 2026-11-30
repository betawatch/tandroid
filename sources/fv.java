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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fv extends View {
    public final /* synthetic */ wj5 a;
    public final /* synthetic */ dx b;
    public final /* synthetic */ gv c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv(gv gvVar, Activity activity, wj5 wj5Var, dx dxVar) {
        super(activity);
        this.c = gvVar;
        this.a = wj5Var;
        this.b = dxVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        gv gvVar = this.c;
        if (gvVar.c != null) {
            canvas.save();
            o.s(this.a, canvas, gvVar, 0);
            gvVar.c.d(canvas, this);
            canvas.restore();
            gvVar.c.s = (int) getX();
            gvVar.c.w = (int) getY();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        gv gvVar = this.c;
        TL_iv.pageBlockPreformatted pageblockpreformatted = gvVar.f;
        int i4 = 1;
        if (pageblockpreformatted != null) {
            CharSequence charSequence = gvVar.h;
            dx dxVar = this.b;
            wj5 wj5Var = this.a;
            if (charSequence == null) {
                TL_iv.RichText richText = pageblockpreformatted.text;
                int M = gl.M(5000.0f);
                HashSet hashSet = o.d1;
                CharSequence z = o.z(wj5Var, dxVar.F, this, richText, richText, pageblockpreformatted, M);
                gvVar.h = z;
                TL_iv.pageBlockPreformatted pageblockpreformatted2 = gvVar.f;
                boolean z2 = pageblockpreformatted2.diff;
                String str = pageblockpreformatted2.language;
                if (z2) {
                    gvVar.h = gvVar.a(z, str);
                } else if (!TextUtils.isEmpty(str)) {
                    gvVar.h = vk2.b(gvVar.h, gvVar.f.language);
                }
            }
            bw m = o.m(wj5Var, this, gvVar.h, null, gl.M(5000.0f), 0, gvVar.f, dxVar);
            gvVar.c = m;
            if (m != null) {
                i3 = m.d.getHeight();
                int lineCount = gvVar.c.d.getLineCount();
                int i5 = 1;
                for (int i6 = 0; i6 < lineCount; i6++) {
                    i5 = Math.max((int) Math.ceil(gvVar.c.d.getLineWidth(i6)), i5);
                }
                if (gvVar.f.diff && (staticLayout2 = gvVar.c.d) != null) {
                    i5 = Math.max((int) Math.ceil(staticLayout2.getPaint().measureText("m") * gvVar.f.diffColumns), i5);
                }
                gvVar.r = 0;
                if (gvVar.f.continuesNext && (staticLayout = gvVar.c.d) != null && staticLayout.getLineCount() > 1) {
                    StaticLayout staticLayout3 = gvVar.c.d;
                    int lineCount2 = staticLayout3.getLineCount() - 1;
                    int max = Math.max(0, (staticLayout3.getLineBottom(0) - staticLayout3.getLineTop(0)) - (staticLayout3.getLineBottom(lineCount2) - staticLayout3.getLineTop(lineCount2)));
                    gvVar.r = max;
                    i3 += max;
                }
                i4 = i5;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(gl.M(32.0f) + i4, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gv gvVar = this.c;
        return o.i(this.a, this.b, motionEvent, gvVar, gvVar.c, 0, 0) || super.onTouchEvent(motionEvent);
    }
}
