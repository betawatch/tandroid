// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cva implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final Rect b;
    public final /* synthetic */ tva c;

    public cva(tva tvaVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = tvaVar;
                this.b = new Rect();
                break;
            default:
                this.c = tvaVar;
                this.b = new Rect();
                break;
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        tva tvaVar = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                if (motionEvent.getActionMasked() == 0 && (o8Var = tvaVar.D2) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        tvaVar.D2.d(true);
                        break;
                    }
                }
                break;
            default:
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = tvaVar.D2) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        tvaVar.D2.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }
}
