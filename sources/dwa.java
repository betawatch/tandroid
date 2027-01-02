// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class dwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ ny0[] c;

    public /* synthetic */ dwa(ny0[] ny0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = ny0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ny0[] ny0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                ny0VarArr[0].s0(true);
                editTextBoldCursor.requestFocus();
                pm.h3(new k(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                pm.x1(editTextBoldCursor);
                ny0VarArr[0].dismiss();
                break;
            default:
                pm.x1(editTextBoldCursor);
                ny0VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ dwa(EditTextBoldCursor editTextBoldCursor, ny0[] ny0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = ny0VarArr;
    }
}
