// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rl2 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final /* synthetic */ int R1;
    public final /* synthetic */ q S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rl2(q qVar, Context context, int i, byte b) {
        super(context);
        this.Q1 = b;
        this.S1 = qVar;
        this.R1 = i;
    }

    @Override // android.view.View
    public final boolean getGlobalVisibleRect(Rect rect, Point point) {
        switch (this.Q1) {
            case 1:
                boolean globalVisibleRect = super.getGlobalVisibleRect(rect, point);
                rect.bottom = pm.M(40.0f) + rect.bottom;
                return globalVisibleRect;
            default:
                return super.getGlobalVisibleRect(rect, point);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.Q1) {
            case 1:
                super.invalidate();
                this.S1.I[this.R1 - 1].invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.Q1) {
            case 0:
                EditTextBoldCursor[] editTextBoldCursorArr = this.S1.I;
                if (getAlpha() == 1.0f && motionEvent.getAction() == 0) {
                    int i = this.R1 + 1;
                    if (editTextBoldCursorArr[i].isFocused()) {
                        pm.J3(editTextBoldCursorArr[i]);
                    } else {
                        editTextBoldCursorArr[i].requestFocus();
                    }
                }
                return false;
            default:
                if (getAlpha() != 1.0f) {
                    return false;
                }
                if (isFocused()) {
                    pm.J3(this);
                    return super.onTouchEvent(motionEvent);
                }
                requestFocus();
                return false;
        }
    }
}
