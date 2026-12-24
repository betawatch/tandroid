// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                bm.x1(editTextBoldCursor);
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                bm.I3(editTextBoldCursor);
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                bm.I3(editTextBoldCursor);
                break;
            case 3:
                bm.I3(editTextBoldCursor);
                break;
            case 4:
                bm.I3(editTextBoldCursor);
                break;
            case 5:
                editTextBoldCursor.requestFocus();
                bm.I3(editTextBoldCursor);
                break;
            case 6:
                bm.I3(editTextBoldCursor);
                break;
            case 7:
                editTextBoldCursor.requestFocus();
                bm.I3(editTextBoldCursor);
                break;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                bm.I3(editTextBoldCursor);
                break;
        }
    }
}
