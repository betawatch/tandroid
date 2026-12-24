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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class etb extends FrameLayout {
    public final io a;
    public float b;
    private final Path c;
    public final /* synthetic */ wtb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public etb(wtb wtbVar, Context context) {
        super(context);
        this.d = wtbVar;
        this.a = new io(250L, this, m93.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingTop;
        float y;
        wtb wtbVar = this.d;
        View[] viewPages = wtbVar.k1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                rtb rtbVar = (rtb) view;
                float i2 = Utilities.i(1.0f - Math.abs(rtbVar.getTranslationX() / rtbVar.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                uo9 uo9Var = rtbVar.f;
                FrameLayout frameLayout = rtbVar.e;
                di6 di6Var = rtbVar.h;
                float f3 = (di6Var.t || rtbVar.a == 0) ? cn.q.y : f;
                for (int i3 = 0; i3 < uo9Var.getChildCount(); i3++) {
                    View childAt = uo9Var.getChildAt(i3);
                    if (!di6Var.t) {
                        if (rtbVar.a != 0) {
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
                        if (!(childAt instanceof qtb)) {
                            f3 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f3);
                        }
                    } else {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f3) {
                            f3 = cn.V1(f3, y2, alpha);
                        }
                    }
                }
                this.b = (f3 * i2) + f2;
                if (rtbVar.getVisibility() == 0) {
                    rtbVar.k();
                }
            }
            i++;
            f = 0.0f;
        }
        float f4 = this.a.f(false, this.b <= ((float) cn.m) ? 1.0f : 0.0f);
        float max = Math.max(cn.m, this.b) - (cn.m * f4);
        this.b = max;
        RectF rectF = cn.P;
        rectF.set(wtbVar.v0, max, getWidth() - wtbVar.v0, cn.M(8.0f) + getHeight());
        float Y1 = cn.Y1(f4, cn.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, wtbVar.K1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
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
