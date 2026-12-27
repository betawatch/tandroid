// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class efa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jfa b;

    public /* synthetic */ efa(jfa jfaVar, byte b) {
        this.a = b;
        this.b = jfaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jfa jfaVar = this.b;
        switch (b) {
            case 0:
                if (jfaVar.d0 == null) {
                    jfaVar.dismiss();
                    break;
                }
                break;
            default:
                jfaVar.dismiss();
                break;
        }
    }
}
