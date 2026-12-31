// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc5 implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf b;
    public final /* synthetic */ EditTextBoldCursor c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tc5(Object obj, bf bfVar, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.d = obj;
        this.b = bfVar;
        this.c = editTextBoldCursor;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        bf bfVar = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((rd5) ((aa2) obj).c).g1(null, bfVar, editTextBoldCursor, true);
                break;
            default:
                ((rd5) ((uc5) obj).q1.c).g1(null, bfVar, editTextBoldCursor, true);
                break;
        }
    }
}
