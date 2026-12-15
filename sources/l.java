// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                bm.w1(editTextBoldCursor);
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                break;
            case 3:
                bm.H3(editTextBoldCursor);
                break;
            case 4:
                bm.H3(editTextBoldCursor);
                break;
            case 5:
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                break;
            case 6:
                bm.H3(editTextBoldCursor);
                break;
            case 7:
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                break;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                bm.H3(editTextBoldCursor);
                break;
        }
    }
}
