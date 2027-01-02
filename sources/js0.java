// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class js0 extends fl4 {
    public final /* synthetic */ byte b0 = 0;
    public final Object c0;
    public final /* synthetic */ FrameLayout d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js0(ns0 ns0Var, Context context) {
        super(context, null);
        this.d0 = ns0Var;
        this.c0 = new Paint();
    }

    @Override // fl4
    public final int getColumnsCount() {
        byte b = this.b0;
        FrameLayout frameLayout = this.d0;
        switch (b) {
            case 0:
                return ((ns0) frameLayout).b;
            default:
                return ((yga) frameLayout).f1[yga.n0(((ffa) this.c0).y) ? 1 : 0];
        }
    }

    @Override // fl4
    public final int getViewType() {
        switch (this.b0) {
            case 0:
                setIsSingleCell(false);
                return 27;
            default:
                setIsSingleCell(false);
                int i = ((ffa) this.c0).y;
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
                            if (((yga) this.d0).z0.getTabsCount() == 1) {
                                setIsSingleCell(true);
                            }
                        } else if (yga.n0(i)) {
                            return 27;
                        }
                        return 1;
                    }
                }
                return 6;
        }
    }

    @Override // fl4, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.b0;
        FrameLayout frameLayout = this.d0;
        switch (b) {
            case 0:
                Paint paint = (Paint) this.c0;
                paint.setColor(eve.u0(eve.X5, ((ns0) frameLayout).J.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
                super.onDraw(canvas);
                break;
            default:
                yga ygaVar = (yga) frameLayout;
                Paint paint2 = ygaVar.K0;
                paint2.setColor(ygaVar.e0(eve.X5));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js0(yga ygaVar, Context context, ave aveVar, ffa ffaVar) {
        super(context, aveVar);
        this.d0 = ygaVar;
        this.c0 = ffaVar;
    }
}
