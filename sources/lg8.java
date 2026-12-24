// default package

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg8 implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh8 b;

    public /* synthetic */ lg8(wh8 wh8Var, byte b) {
        this.a = b;
        this.b = wh8Var;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 0:
                if (i != 5) {
                    if (i != 6) {
                        break;
                    } else {
                        wh8Var.P.callOnClick();
                        break;
                    }
                } else {
                    wh8Var.c0[2].requestFocus();
                    break;
                }
            case 1:
                if (i != 5) {
                    break;
                } else {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = wh8Var.c0;
                    if (intValue < editTextBoldCursorArr.length) {
                        boolean isFocusable = editTextBoldCursorArr[intValue].isFocusable();
                        EditTextBoldCursor[] editTextBoldCursorArr2 = wh8Var.c0;
                        if (!isFocusable) {
                            editTextBoldCursorArr2[intValue].dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0));
                            textView.clearFocus();
                            cn.x1(textView);
                            break;
                        } else {
                            editTextBoldCursorArr2[intValue].requestFocus();
                            break;
                        }
                    }
                }
                break;
            case 2:
                if (i != 5) {
                    break;
                } else {
                    int intValue2 = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr3 = wh8Var.e0;
                    if (intValue2 < editTextBoldCursorArr3.length) {
                        boolean isFocusable2 = editTextBoldCursorArr3[intValue2].isFocusable();
                        EditTextBoldCursor[] editTextBoldCursorArr4 = wh8Var.e0;
                        if (!isFocusable2) {
                            editTextBoldCursorArr4[intValue2].dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0));
                            textView.clearFocus();
                            cn.x1(textView);
                            break;
                        } else {
                            editTextBoldCursorArr4[intValue2].requestFocus();
                            break;
                        }
                    }
                }
                break;
            case 3:
                if (i != 6 && i != 5) {
                    break;
                } else {
                    wh8Var.P.callOnClick();
                    break;
                }
            case 4:
                if (i != 5) {
                    break;
                } else {
                    int intValue3 = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr5 = wh8Var.c0;
                    if (intValue3 < editTextBoldCursorArr5.length) {
                        boolean isFocusable3 = editTextBoldCursorArr5[intValue3].isFocusable();
                        EditTextBoldCursor[] editTextBoldCursorArr6 = wh8Var.c0;
                        if (!isFocusable3) {
                            editTextBoldCursorArr6[intValue3].dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0));
                            textView.clearFocus();
                            cn.x1(textView);
                            break;
                        } else {
                            editTextBoldCursorArr6[intValue3].requestFocus();
                            break;
                        }
                    }
                }
                break;
            case 5:
                if (i != 5 && i != 6) {
                    break;
                } else {
                    wh8Var.P.callOnClick();
                    break;
                }
            default:
                if (i != 6 && i != 5) {
                    break;
                } else {
                    wh8Var.P.callOnClick();
                    break;
                }
        }
        return true;
    }
}
