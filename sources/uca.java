// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uca extends pn9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ Object j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uca(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }

    @Override // pn9
    public final boolean O0(View view, float f, float f2) {
        switch (this.i3) {
            case 5:
                return true;
            case 8:
                if (!((pne) this.j3).n) {
                    return true;
                }
                int M = an.M(6.0f);
                RectF rectF = ((nne) view).c;
                float f3 = M;
                return rectF.left - f3 >= f || rectF.right + f3 <= f;
            default:
                return super.O0(view, f, f2);
        }
    }

    @Override // pn9
    public final boolean Z0() {
        switch (this.i3) {
            case 7:
                return getAdapter() != null && ((lfe) this.j3).A1 && getAdapter().b() <= 2;
            default:
                return super.Z0();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.i3) {
            case 8:
                super.addView(view, i, layoutParams);
                if (!((pne) this.j3).c0) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    view.setAlpha(1.0f);
                    break;
                } else {
                    view.setScaleX(0.3f);
                    view.setScaleY(0.3f);
                    view.setAlpha(0.0f);
                    break;
                }
            default:
                super.addView(view, i, layoutParams);
                break;
        }
    }

    @Override // pn9
    public final Integer d1(int i) {
        int i2;
        switch (this.i3) {
            case 1:
                return 0;
            case 2:
            default:
                return super.d1(i);
            case 3:
                i2 = ((SessionsActivity) this.j3).terminateAllSessionsRow;
                bqd bqdVar = this.r2;
                return i == i2 ? Integer.valueOf(fqd.q1(0.1f, fqd.u0(fqd.j7, bqdVar))) : Integer.valueOf(fqd.u0(fqd.c6, bqdVar));
        }
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i3) {
            case 2:
                fp3 fp3Var = (fp3) this.j3;
                vh6 vh6Var = fp3Var.i0;
                kh3 kh3Var = fp3Var.g0;
                eea eeaVar = fp3Var.h0;
                if (eeaVar != null && kh3Var != null && vh6Var != null && eeaVar.q0) {
                    canvas.save();
                    invalidate();
                    int b = eeaVar.b() - 1;
                    int i = 0;
                    while (true) {
                        if (i < getChildCount()) {
                            View childAt = getChildAt(i);
                            if (RecyclerView.U(childAt) == b) {
                                canvas.clipRect(0.0f, 0.0f, getWidth(), childAt.getTranslationY() + childAt.getBottom());
                            } else {
                                i++;
                            }
                        }
                    }
                }
                super.dispatchDraw(canvas);
                if (eeaVar != null && kh3Var != null && vh6Var != null && eeaVar.q0) {
                    canvas.restore();
                }
                if (eeaVar != null && eeaVar.s0 != null) {
                    canvas.save();
                    canvas.translate(eeaVar.s0.getLeft(), eeaVar.s0.getTranslationY() + eeaVar.s0.getTop());
                    eeaVar.s0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                LinearLayout linearLayout = ((nda) this.j3).f;
                if (linearLayout == null || linearLayout.getAlpha() <= 0.5f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.i3) {
            case 6:
                cnb cnbVar = (cnb) this.j3;
                dr drVar = cnbVar.e2;
                if (!(view instanceof glb) || !cnbVar.K1) {
                    break;
                } else {
                    int b = cnbVar.l1.W(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) drVar.d;
                    canvas.rotate(arrayList.isEmpty() ? 0.0f : ((Float) arrayList.get(b - ((b / 6) * 6))).floatValue(), (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) drVar.e;
                    float floatValue = arrayList2.isEmpty() ? 0.0f : ((Float) arrayList2.get(b - ((b / 6) * 6))).floatValue();
                    ArrayList arrayList3 = (ArrayList) drVar.f;
                    canvas.translate(floatValue, arrayList3.isEmpty() ? 0.0f : ((Float) arrayList3.get(b - ((b / 6) * 6))).floatValue());
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    invalidate();
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        bqd bqdVar = this.r2;
        Object obj = this.j3;
        switch (b) {
            case 4:
                return super.onInterceptTouchEvent(motionEvent) || g13.e().h(motionEvent, ((q1b) obj).k1, null, bqdVar);
            case 5:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 6:
                cnb cnbVar = (cnb) obj;
                if (cnbVar.K1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                return super.onInterceptTouchEvent(motionEvent) || g13.e().h(motionEvent, cnbVar.l1, cnbVar.f2, bqdVar);
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((zca) obj).a();
                break;
            case 5:
                ((j9b) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 4:
                if (!((q1b) obj).p1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 5:
            default:
                super.requestLayout();
                break;
            case 6:
                if (!((cnb) obj).Z1) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.i3) {
            case 8:
                super.setAlpha(f);
                ((pne) this.j3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // pn9, android.view.View
    public final void setTranslationY(float f) {
        switch (this.i3) {
            case 7:
                super.setTranslationY(f);
                getLocationInWindow(new int[2]);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uca(KeyEvent.Callback callback, Context context, bqd bqdVar, byte b) {
        super(context, bqdVar);
        this.i3 = b;
        this.j3 = callback;
    }
}
