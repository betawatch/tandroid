// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ ly0[] c;

    public /* synthetic */ t3b(ly0[] ly0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = ly0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ly0[] ly0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                ly0VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                pl.e3(new l(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                pl.v1(editTextBoldCursor);
                ly0VarArr[0].dismiss();
                break;
            default:
                pl.v1(editTextBoldCursor);
                ly0VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ t3b(EditTextBoldCursor editTextBoldCursor, ly0[] ly0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = ly0VarArr;
    }
}
