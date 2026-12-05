// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ ly0[] c;

    public /* synthetic */ f5b(ly0[] ly0VarArr, EditTextBoldCursor editTextBoldCursor) {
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

    public /* synthetic */ f5b(EditTextBoldCursor editTextBoldCursor, ly0[] ly0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = ly0VarArr;
    }
}
