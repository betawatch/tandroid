// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                ul.v1(editTextBoldCursor);
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
                break;
            case 3:
                ul.G3(editTextBoldCursor);
                break;
            case 4:
                ul.G3(editTextBoldCursor);
                break;
            case 5:
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
                break;
            case 6:
                ul.G3(editTextBoldCursor);
                break;
            case 7:
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
                break;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                ul.G3(editTextBoldCursor);
                break;
        }
    }
}
