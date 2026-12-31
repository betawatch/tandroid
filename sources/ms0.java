// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ms0 extends zm4 {
    public final /* synthetic */ byte b0 = 0;
    public final Object c0;
    public final /* synthetic */ FrameLayout d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms0(qs0 qs0Var, Context context) {
        super(context, null);
        this.d0 = qs0Var;
        this.c0 = new Paint();
    }

    @Override // zm4
    public final int getColumnsCount() {
        byte b = this.b0;
        FrameLayout frameLayout = this.d0;
        switch (b) {
            case 0:
                return ((qs0) frameLayout).b;
            default:
                return ((tla) frameLayout).f1[tla.n0(((vja) this.c0).y) ? 1 : 0];
        }
    }

    @Override // zm4
    public final int getViewType() {
        switch (this.b0) {
            case 0:
                setIsSingleCell(false);
                return 27;
            default:
                setIsSingleCell(false);
                int i = ((vja) this.c0).y;
                if (i == 0 || i == 5) {
                    return 2;
                }
                if (i == 1) {
                    return 3;
                }
                if (i != 2 && i != 4) {
                    if (i == 3) {
                        return 5;
                    }
                    if (i != 7) {
                        if (i == 6) {
                            if (((tla) this.d0).z0.getTabsCount() == 1) {
                                setIsSingleCell(true);
                            }
                        } else if (tla.n0(i)) {
                            return 27;
                        }
                        return 1;
                    }
                }
                return 6;
        }
    }

    @Override // zm4, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.b0;
        FrameLayout frameLayout = this.d0;
        switch (b) {
            case 0:
                Paint paint = (Paint) this.c0;
                paint.setColor(ave.u0(ave.X5, ((qs0) frameLayout).J.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
                super.onDraw(canvas);
                break;
            default:
                tla tlaVar = (tla) frameLayout;
                Paint paint2 = tlaVar.K0;
                paint2.setColor(tlaVar.e0(ave.X5));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms0(tla tlaVar, Context context, wue wueVar, vja vjaVar) {
        super(context, wueVar);
        this.d0 = tlaVar;
        this.c0 = vjaVar;
    }
}
