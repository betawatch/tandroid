// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                hm.t1(editTextBoldCursor);
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                hm.E3(editTextBoldCursor);
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                hm.E3(editTextBoldCursor);
                break;
            case 3:
                hm.E3(editTextBoldCursor);
                break;
            case 4:
                hm.E3(editTextBoldCursor);
                break;
            case 5:
                editTextBoldCursor.requestFocus();
                hm.E3(editTextBoldCursor);
                break;
            case 6:
                hm.E3(editTextBoldCursor);
                break;
            case 7:
                editTextBoldCursor.requestFocus();
                hm.E3(editTextBoldCursor);
                break;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                hm.E3(editTextBoldCursor);
                break;
        }
    }
}
