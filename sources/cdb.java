// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class cdb extends FrameLayout {
    public final mm a;
    public float b;
    private final Path c;
    public final /* synthetic */ udb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cdb(udb udbVar, Context context) {
        super(context);
        this.d = udbVar;
        this.a = new mm(250L, this, v43.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingTop;
        float y;
        udb udbVar = this.d;
        View[] viewPages = udbVar.l1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                pdb pdbVar = (pdb) view;
                float i2 = Utilities.i(1.0f - Math.abs(pdbVar.getTranslationX() / pdbVar.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                ra9 ra9Var = pdbVar.f;
                FrameLayout frameLayout = pdbVar.e;
                e76 e76Var = pdbVar.h;
                float f3 = (e76Var.t || pdbVar.a == 0) ? hl.q.y : f;
                for (int i3 = 0; i3 < ra9Var.getChildCount(); i3++) {
                    View childAt = ra9Var.getChildAt(i3);
                    if (!e76Var.t) {
                        if (pdbVar.a != 0) {
                            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 33) {
                                paddingTop = childAt.getBottom() + frameLayout.getPaddingTop();
                                y = childAt.getTranslationY();
                            } else if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                                paddingTop = frameLayout.getPaddingTop();
                                y = childAt.getY();
                            }
                            f3 = y + paddingTop;
                            break;
                        }
                        if (!(childAt instanceof odb)) {
                            f3 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f3);
                        }
                    } else {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f3) {
                            f3 = hl.S1(f3, y2, alpha);
                        }
                    }
                }
                this.b = (f3 * i2) + f2;
                if (pdbVar.getVisibility() == 0) {
                    pdbVar.k();
                }
            }
            i++;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) hl.m) ? 1.0f : 0.0f);
        float max = Math.max(hl.m, this.b) - (hl.m * e);
        this.b = max;
        RectF rectF = hl.P;
        rectF.set(udbVar.u0, max, getWidth() - udbVar.u0, hl.M(8.0f) + getHeight());
        float V1 = hl.V1(e, hl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, udbVar.L1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.b) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.d.dismiss();
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
