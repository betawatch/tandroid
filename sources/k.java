// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                nm.x1(editTextBoldCursor);
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                break;
            case 3:
                nm.J3(editTextBoldCursor);
                break;
            case 4:
                nm.J3(editTextBoldCursor);
                break;
            case 5:
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                break;
            case 6:
                nm.J3(editTextBoldCursor);
                break;
            case 7:
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                break;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                nm.J3(editTextBoldCursor);
                break;
        }
    }
}
