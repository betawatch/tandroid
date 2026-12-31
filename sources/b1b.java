// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class b1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ sy0[] c;

    public /* synthetic */ b1b(sy0[] sy0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = sy0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sy0[] sy0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                sy0VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                pm.h3(new k(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                pm.x1(editTextBoldCursor);
                sy0VarArr[0].dismiss();
                break;
            default:
                pm.x1(editTextBoldCursor);
                sy0VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ b1b(EditTextBoldCursor editTextBoldCursor, sy0[] sy0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = sy0VarArr;
    }
}
