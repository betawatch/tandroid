// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                cn.x1(editTextBoldCursor);
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                break;
            case 3:
                cn.I3(editTextBoldCursor);
                break;
            case 4:
                cn.I3(editTextBoldCursor);
                break;
            case 5:
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                break;
            case 6:
                cn.I3(editTextBoldCursor);
                break;
            case 7:
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                break;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                cn.I3(editTextBoldCursor);
                break;
        }
    }
}
