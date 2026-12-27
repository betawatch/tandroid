// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;

    public /* synthetic */ k(EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                an.x1(editTextBoldCursor);
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                break;
            case 3:
                an.J3(editTextBoldCursor);
                break;
            case 4:
                an.J3(editTextBoldCursor);
                break;
            case 5:
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                break;
            case 6:
                an.J3(editTextBoldCursor);
                break;
            case 7:
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                break;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                an.J3(editTextBoldCursor);
                break;
        }
    }
}
