// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class qgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ h01[] c;

    public /* synthetic */ qgb(h01[] h01VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = h01VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h01[] h01VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                h01VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                cn.g3(new k(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                cn.x1(editTextBoldCursor);
                h01VarArr[0].dismiss();
                break;
            default:
                cn.x1(editTextBoldCursor);
                h01VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ qgb(EditTextBoldCursor editTextBoldCursor, h01[] h01VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = h01VarArr;
    }
}
