// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                pm.x1(editTextBoldCursor);
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
                break;
            case 3:
                pm.J3(editTextBoldCursor);
                break;
            case 4:
                pm.J3(editTextBoldCursor);
                break;
            case 5:
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
                break;
            case 6:
                pm.J3(editTextBoldCursor);
                break;
            case 7:
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
                break;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                pm.J3(editTextBoldCursor);
                break;
        }
    }
}
