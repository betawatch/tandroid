// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ow extends View {
    public final /* synthetic */ mp5 a;
    public final /* synthetic */ my b;
    public final /* synthetic */ pw c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow(pw pwVar, Activity activity, mp5 mp5Var, my myVar) {
        super(activity);
        this.c = pwVar;
        this.a = mp5Var;
        this.b = myVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        pw pwVar = this.c;
        if (pwVar.c != null) {
            canvas.save();
            l.s(this.a, canvas, pwVar, 0);
            pwVar.c.d(canvas, this);
            canvas.restore();
            pwVar.c.s = (int) getX();
            pwVar.c.w = (int) getY();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        pw pwVar = this.c;
        TL_iv.pageBlockPreformatted pageblockpreformatted = pwVar.f;
        int i4 = 1;
        if (pageblockpreformatted != null) {
            CharSequence charSequence = pwVar.h;
            my myVar = this.b;
            mp5 mp5Var = this.a;
            if (charSequence == null) {
                TL_iv.RichText richText = pageblockpreformatted.text;
                int M = nm.M(5000.0f);
                HashSet hashSet = l.g1;
                CharSequence z = l.z(mp5Var, myVar.I, this, richText, richText, pageblockpreformatted, M);
                pwVar.h = z;
                TL_iv.pageBlockPreformatted pageblockpreformatted2 = pwVar.f;
                boolean z2 = pageblockpreformatted2.diff;
                String str = pageblockpreformatted2.language;
                if (z2) {
                    pwVar.h = pwVar.a(z, str);
                } else if (!TextUtils.isEmpty(str)) {
                    pwVar.h = gm2.b(pwVar.h, pwVar.f.language);
                }
            }
            kx m = l.m(mp5Var, this, pwVar.h, null, nm.M(5000.0f), 0, pwVar.f, myVar);
            pwVar.c = m;
            if (m != null) {
                i3 = m.d.getHeight();
                int lineCount = pwVar.c.d.getLineCount();
                int i5 = 1;
                for (int i6 = 0; i6 < lineCount; i6++) {
                    i5 = Math.max((int) Math.ceil(pwVar.c.d.getLineWidth(i6)), i5);
                }
                if (pwVar.f.diff && (staticLayout2 = pwVar.c.d) != null) {
                    i5 = Math.max((int) Math.ceil(staticLayout2.getPaint().measureText("m") * pwVar.f.diffColumns), i5);
                }
                pwVar.r = 0;
                if (pwVar.f.continuesNext && (staticLayout = pwVar.c.d) != null && staticLayout.getLineCount() > 1) {
                    StaticLayout staticLayout3 = pwVar.c.d;
                    int lineCount2 = staticLayout3.getLineCount() - 1;
                    int max = Math.max(0, (staticLayout3.getLineBottom(0) - staticLayout3.getLineTop(0)) - (staticLayout3.getLineBottom(lineCount2) - staticLayout3.getLineTop(lineCount2)));
                    pwVar.r = max;
                    i3 += max;
                }
                i4 = i5;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(nm.M(32.0f) + i4, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pw pwVar = this.c;
        return l.i(this.a, this.b, motionEvent, pwVar, pwVar.c, 0, 0) || super.onTouchEvent(motionEvent);
    }
}
