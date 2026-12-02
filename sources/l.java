// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                ol.u1(editTextBoldCursor);
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                break;
            case 3:
                ol.F3(editTextBoldCursor);
                break;
            case 4:
                ol.F3(editTextBoldCursor);
                break;
            case 5:
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                break;
            case 6:
                ol.F3(editTextBoldCursor);
                break;
            case 7:
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                break;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                ol.F3(editTextBoldCursor);
                break;
        }
    }
}
