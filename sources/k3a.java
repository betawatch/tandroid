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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k3a extends ye9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ Object h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k3a(byte b, Context context, Object obj) {
        super(context, null);
        this.g3 = b;
        this.h3 = obj;
    }

    @Override // ye9
    public final boolean M0(View view, float f, float f2) {
        switch (this.g3) {
            case 5:
                return true;
            case 8:
                if (!((brc) this.h3).n) {
                    return true;
                }
                int M = am.M(6.0f);
                RectF rectF = ((zqc) view).c;
                float f3 = M;
                return rectF.left - f3 >= f || rectF.right + f3 <= f;
            default:
                return super.M0(view, f, f2);
        }
    }

    @Override // ye9
    public final boolean X0() {
        switch (this.g3) {
            case 7:
                return getAdapter() != null && ((ekc) this.h3).x1 && getAdapter().b() <= 2;
            default:
                return super.X0();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.g3) {
            case 8:
                super.addView(view, i, layoutParams);
                if (!((brc) this.h3).W) {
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

    @Override // ye9
    public final Integer b1(int i) {
        int i2;
        switch (this.g3) {
            case 1:
                return 0;
            case 2:
            default:
                return super.b1(i);
            case 3:
                i2 = ((SessionsActivity) this.h3).terminateAllSessionsRow;
                ewb ewbVar = this.o2;
                return i == i2 ? Integer.valueOf(jwb.r1(0.1f, jwb.w0(jwb.p7, ewbVar))) : Integer.valueOf(jwb.w0(jwb.i6, ewbVar));
        }
    }

    @Override // ye9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.g3) {
            case 2:
                hl3 hl3Var = (hl3) this.h3;
                pa6 pa6Var = hl3Var.f0;
                he3 he3Var = hl3Var.d0;
                v4a v4aVar = hl3Var.e0;
                if (v4aVar != null && he3Var != null && pa6Var != null && v4aVar.n0) {
                    canvas.save();
                    invalidate();
                    int b = v4aVar.b() - 1;
                    int i = 0;
                    while (true) {
                        if (i < getChildCount()) {
                            View childAt = getChildAt(i);
                            if (RecyclerView.S(childAt) == b) {
                                canvas.clipRect(0.0f, 0.0f, getWidth(), childAt.getTranslationY() + childAt.getBottom());
                            } else {
                                i++;
                            }
                        }
                    }
                }
                super.dispatchDraw(canvas);
                if (v4aVar != null && he3Var != null && pa6Var != null && v4aVar.n0) {
                    canvas.restore();
                }
                if (v4aVar != null && v4aVar.p0 != null) {
                    canvas.save();
                    canvas.translate(v4aVar.p0.getLeft(), v4aVar.p0.getTranslationY() + v4aVar.p0.getTop());
                    v4aVar.p0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ye9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                LinearLayout linearLayout = ((d4a) this.h3).f;
                if (linearLayout == null || linearLayout.getAlpha() <= 0.5f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.g3) {
            case 6:
                adb adbVar = (adb) this.h3;
                dq dqVar = adbVar.b2;
                if (!(view instanceof ebb) || !adbVar.H1) {
                    break;
                } else {
                    int b = adbVar.i1.U(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) dqVar.d;
                    canvas.rotate(arrayList.isEmpty() ? 0.0f : ((Float) arrayList.get(b - ((b / 6) * 6))).floatValue(), (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) dqVar.e;
                    float floatValue = arrayList2.isEmpty() ? 0.0f : ((Float) arrayList2.get(b - ((b / 6) * 6))).floatValue();
                    ArrayList arrayList3 = (ArrayList) dqVar.f;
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

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        ewb ewbVar = this.o2;
        Object obj = this.h3;
        switch (b) {
            case 4:
                return super.onInterceptTouchEvent(motionEvent) || vy2.e().h(motionEvent, ((bsa) obj).h1, null, ewbVar);
            case 5:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 6:
                adb adbVar = (adb) obj;
                if (adbVar.H1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                return super.onInterceptTouchEvent(motionEvent) || vy2.e().h(motionEvent, adbVar.i1, adbVar.c2, ewbVar);
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((p3a) obj).a();
                break;
            case 5:
                ((kza) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 4:
                if (!((bsa) obj).m1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 5:
            default:
                super.requestLayout();
                break;
            case 6:
                if (!((adb) obj).W1) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.g3) {
            case 8:
                super.setAlpha(f);
                ((brc) this.h3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // ye9, android.view.View
    public final void setTranslationY(float f) {
        switch (this.g3) {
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
    public /* synthetic */ k3a(KeyEvent.Callback callback, Context context, ewb ewbVar, byte b) {
        super(context, ewbVar);
        this.g3 = b;
        this.h3 = callback;
    }
}
