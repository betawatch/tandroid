// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                hl.u1(editTextBoldCursor);
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                hl.F3(editTextBoldCursor);
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                hl.F3(editTextBoldCursor);
                break;
            case 3:
                hl.F3(editTextBoldCursor);
                break;
            case 4:
                hl.F3(editTextBoldCursor);
                break;
            case 5:
                editTextBoldCursor.requestFocus();
                hl.F3(editTextBoldCursor);
                break;
            case 6:
                hl.F3(editTextBoldCursor);
                break;
            case 7:
                editTextBoldCursor.requestFocus();
                hl.F3(editTextBoldCursor);
                break;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                hl.F3(editTextBoldCursor);
                break;
        }
    }
}
