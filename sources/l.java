// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;

    public /* synthetic */ l(EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                gl.u1(editTextBoldCursor);
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                break;
            case 3:
                gl.F3(editTextBoldCursor);
                break;
            case 4:
                gl.F3(editTextBoldCursor);
                break;
            case 5:
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                break;
            case 6:
                gl.F3(editTextBoldCursor);
                break;
            case 7:
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                break;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                gl.F3(editTextBoldCursor);
                break;
        }
    }
}
