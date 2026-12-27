// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ d01[] c;

    public /* synthetic */ kgb(d01[] d01VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = d01VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d01[] d01VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                d01VarArr[0].s0(true);
                editTextBoldCursor.requestFocus();
                an.h3(new k(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                an.x1(editTextBoldCursor);
                d01VarArr[0].dismiss();
                break;
            default:
                an.x1(editTextBoldCursor);
                d01VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ kgb(EditTextBoldCursor editTextBoldCursor, d01[] d01VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = d01VarArr;
    }
}
