// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                am.w1(editTextBoldCursor);
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                am.H3(editTextBoldCursor);
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                am.H3(editTextBoldCursor);
                break;
            case 3:
                am.H3(editTextBoldCursor);
                break;
            case 4:
                am.H3(editTextBoldCursor);
                break;
            case 5:
                editTextBoldCursor.requestFocus();
                am.H3(editTextBoldCursor);
                break;
            case 6:
                am.H3(editTextBoldCursor);
                break;
            case 7:
                editTextBoldCursor.requestFocus();
                am.H3(editTextBoldCursor);
                break;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                am.H3(editTextBoldCursor);
                break;
        }
    }
}
