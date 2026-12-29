// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class c3b extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3b(Activity activity) {
        super(activity);
        this.a = (byte) 9;
        this.b = new m61(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                oib oibVar = (oib) obj;
                if (oibVar.H <= 0.0f || oibVar.s == null) {
                    canvas2 = canvas;
                } else {
                    oibVar.w.reset();
                    float width = getWidth() / oibVar.n.getWidth();
                    oibVar.w.postScale(width, width);
                    oibVar.r.setLocalMatrix(oibVar.w);
                    oibVar.s.setAlpha((int) (oibVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), oibVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 5:
            default:
                super.dispatchDraw(canvas);
                break;
            case 6:
                mpb mpbVar = (mpb) obj;
                mpbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = mpbVar.j0.c;
                float f2 = mpbVar.i0.c;
                float f3 = f / 2.0f;
                float translationX = mpbVar.e.getTranslationX() + (f2 - f3) + mpbVar.e.getPaddingLeft();
                float paddingTop = mpbVar.e.getPaddingTop() + mpbVar.e.getTop();
                float min = Math.min(mpbVar.e.getTranslationX() + f2 + f3 + mpbVar.e.getPaddingLeft(), mpbVar.getWidth() - mpbVar.d.getPaddingRight());
                float bottom = mpbVar.e.getBottom();
                float f4 = mpbVar.a0.f(false, mpbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (f4 > 0.0f) {
                    int i = (int) translationX;
                    yle.z4.setBounds(i, (int) paddingTop, nm.M(32.0f) + i, (int) bottom);
                    yle.z4.setAlpha((int) (f4 * 255.0f));
                    yle.z4.draw(canvas);
                }
                float f5 = mpbVar.b0.f(false, mpbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (f5 > 0.0f) {
                    int i2 = (int) min;
                    yle.y4.setBounds(i2 - nm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    yle.y4.setAlpha((int) (f5 * 255.0f));
                    yle.y4.draw(canvas);
                }
                canvas.restore();
                if (mpbVar.V.c < 1.0f) {
                    canvas.restore();
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        switch (this.a) {
            case 4:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((oib) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (((l9b) this.b).x0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 9:
                float a = ((m61) this.b).a(0.03f);
                canvas.save();
                canvas.scale(a, a, getWidth() / 2.0f, getHeight() / 2.0f);
                super.draw(canvas);
                canvas.restore();
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        lr5 lr5Var;
        lr5 lr5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 7:
                boolean drawChild = super.drawChild(canvas, view, j);
                ooe ooeVar = (ooe) obj;
                aVar = ((e) ooeVar).actionBar;
                if (view == aVar) {
                    lr5Var = ((e) ooeVar).parentLayout;
                    if (lr5Var != null) {
                        lr5Var2 = ((e) ooeVar).parentLayout;
                        aVar2 = ((e) ooeVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) ooeVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) lr5Var2).o(canvas, ex7.d4, i);
                    }
                }
                return drawChild;
            case 8:
                xxe xxeVar = (xxe) obj;
                if (view == xxeVar.e1 && xxeVar.isInPreviewMode()) {
                    ((ActionBarLayout) xxeVar.getParentLayout()).o(canvas, (int) (xxeVar.a0 * 255.0f), (int) (xxeVar.e1.getY() + xxeVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 12:
                if (!((csf) obj).a || view.getTag() == csf.r0) {
                    return super.drawChild(canvas, view, j);
                }
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                qdb qdbVar = (qdb) obj;
                ImageReceiver imageReceiver = qdbVar.C0;
                owa owaVar = qdbVar.A0;
                if (qdbVar.B0 != null) {
                    canvas.save();
                    float e = qdbVar.z0.e(qdbVar.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, owaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, sh4.h(1.0f, e, 4.0f * e, 0.25f));
                    imageReceiver.g0(0.0f, 0.0f, (int) owaVar.a, (int) owaVar.b);
                    imageReceiver.g(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 11:
                int translationY = (int) ((r1.p1 - r1.u0) - getTranslationY());
                Drawable drawable = ((g9f) obj).k1;
                drawable.setBounds(0, translationY, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                g9f g9fVar = (g9f) obj;
                if (motionEvent.getAction() != 0 || g9fVar.p1 == 0 || motionEvent.getY() >= g9fVar.p1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                g9fVar.dismiss();
                return true;
            case 12:
                return ((csf) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        ex5 ex5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                mpb mpbVar = (mpb) obj;
                setPadding(mpbVar.n, mpbVar.h == 0 ? nm.M(8.0f) : nm.M(6.66f), mpbVar.n, mpbVar.h == 0 ? nm.M(6.66f) : nm.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 7:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                ooe ooeVar = (ooe) obj;
                aVar = ((e) ooeVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) ooeVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) ooeVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) ooeVar.s0.getLayoutParams()).topMargin = measuredHeight;
                ooeVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(ooeVar.u0, i, 0, i2, 0);
                break;
            case 8:
            case 9:
            default:
                super.onMeasure(i, i2);
                break;
            case 10:
                i6f i6fVar = (i6f) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) i6fVar.b.getLayoutParams();
                int M = nm.M(16.0f);
                ex5Var = ((e) i6fVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + ex5Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 11:
                return !((g9f) this.b).L && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        switch (this.a) {
            case 13:
                super.onWindowFocusChanged(z);
                if (z) {
                    ((pvf) this.b).s0(true);
                    break;
                }
                break;
            default:
                super.onWindowFocusChanged(z);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 3:
                if (!((meb) this.b).Z1) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // android.view.View
    public final void setPressed(boolean z) {
        switch (this.a) {
            case 9:
                super.setPressed(z);
                ((m61) this.b).c(z);
                break;
            default:
                super.setPressed(z);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.setTranslationY(f);
                f3b f3bVar = ((v4b) obj).Y1;
                if (f3bVar != null && f3bVar.getVisibility() == 0) {
                    f3bVar.invalidate();
                    break;
                }
                break;
            case 5:
                rlb rlbVar = (rlb) obj;
                if (getTranslationY() != f && rlbVar.g1 != null) {
                    super.setTranslationY(f);
                    rlbVar.g1.y();
                    break;
                }
                break;
            case 11:
                super.setTranslationY(f);
                ((g9f) obj).A0();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 6:
                mpb mpbVar = (mpb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (mpbVar.e != null) {
                        for (int i2 = 0; i2 < mpbVar.e.getChildCount(); i2++) {
                            k34 k34Var = mpbVar.e;
                            if (z2) {
                                lpb lpbVar = (lpb) k34Var.getChildAt(i2);
                                Drawable drawable = lpbVar.b;
                                if (drawable instanceof cn) {
                                    ((cn) drawable).b(lpbVar);
                                }
                                lpbVar.c = true;
                            } else {
                                lpb lpbVar2 = (lpb) k34Var.getChildAt(i2);
                                Drawable drawable2 = lpbVar2.b;
                                if (drawable2 instanceof cn) {
                                    ((cn) drawable2).o(lpbVar2);
                                }
                                lpbVar2.c = false;
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3b(qdb qdbVar, Context context) {
        super(context);
        this.a = (byte) 2;
        this.b = qdbVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c3b(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
