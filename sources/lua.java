// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class lua implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;
    public final /* synthetic */ String c;

    public /* synthetic */ lua(zxa zxaVar, String str, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        String str = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                pm.g(str);
                zxaVar.j().Q(R.raw.copy, 36, rf6.M0(2131742609, null)).k(false);
                break;
            case 1:
                pm.g(str);
                zxaVar.j().Q(R.raw.copy, 36, rf6.M0(2131742609, null)).k(false);
                break;
            default:
                pm.g(str);
                zxaVar.j().Q(R.raw.copy, 36, rf6.M0(2131742609, null)).k(false);
                break;
        }
    }
}
