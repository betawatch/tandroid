// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
                pl.v1(editTextBoldCursor);
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                break;
            case 3:
                pl.G3(editTextBoldCursor);
                break;
            case 4:
                pl.G3(editTextBoldCursor);
                break;
            case 5:
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                break;
            case 6:
                pl.G3(editTextBoldCursor);
                break;
            case 7:
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                break;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                pl.G3(editTextBoldCursor);
                break;
        }
    }
}
