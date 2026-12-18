// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                cm.w1(editTextBoldCursor);
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
                break;
            case 3:
                cm.H3(editTextBoldCursor);
                break;
            case 4:
                cm.H3(editTextBoldCursor);
                break;
            case 5:
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
                break;
            case 6:
                cm.H3(editTextBoldCursor);
                break;
            case 7:
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
                break;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                cm.H3(editTextBoldCursor);
                break;
        }
    }
}
