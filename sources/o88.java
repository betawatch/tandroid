// default package

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o88 implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u98 b;

    public /* synthetic */ o88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                if (i == 6 || i == 5) {
                    u98Var.P.callOnClick();
                    break;
                }
            case 1:
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = u98Var.c0;
                    if (intValue < editTextBoldCursorArr.length) {
                        boolean isFocusable = editTextBoldCursorArr[intValue].isFocusable();
                        EditTextBoldCursor[] editTextBoldCursorArr2 = u98Var.c0;
                        if (isFocusable) {
                            editTextBoldCursorArr2[intValue].requestFocus();
                        } else {
                            editTextBoldCursorArr2[intValue].dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0));
                            textView.clearFocus();
                            nm.x1(textView);
                        }
                    }
                    break;
                }
                break;
            case 2:
                if (i == 5) {
                    int intValue2 = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr3 = u98Var.e0;
                    if (intValue2 < editTextBoldCursorArr3.length) {
                        boolean isFocusable2 = editTextBoldCursorArr3[intValue2].isFocusable();
                        EditTextBoldCursor[] editTextBoldCursorArr4 = u98Var.e0;
                        if (isFocusable2) {
                            editTextBoldCursorArr4[intValue2].requestFocus();
                        } else {
                            editTextBoldCursorArr4[intValue2].dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0));
                            textView.clearFocus();
                            nm.x1(textView);
                        }
                    }
                    break;
                }
                break;
            case 3:
                if (i == 5) {
                    int intValue3 = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr5 = u98Var.c0;
                    if (intValue3 < editTextBoldCursorArr5.length) {
                        boolean isFocusable3 = editTextBoldCursorArr5[intValue3].isFocusable();
                        EditTextBoldCursor[] editTextBoldCursorArr6 = u98Var.c0;
                        if (isFocusable3) {
                            editTextBoldCursorArr6[intValue3].requestFocus();
                        } else {
                            editTextBoldCursorArr6[intValue3].dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0));
                            textView.clearFocus();
                            nm.x1(textView);
                        }
                    }
                    break;
                }
                break;
            case 4:
                if (i == 5 || i == 6) {
                    u98Var.P.callOnClick();
                    break;
                }
            case 5:
                if (i == 6 || i == 5) {
                    u98Var.P.callOnClick();
                    break;
                }
            default:
                if (i == 5) {
                    u98Var.c0[2].requestFocus();
                } else if (i == 6) {
                    u98Var.P.callOnClick();
                }
                break;
        }
        return true;
    }
}
