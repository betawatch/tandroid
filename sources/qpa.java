// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qpa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;
    public final /* synthetic */ String c;

    public /* synthetic */ qpa(bta btaVar, String str, byte b) {
        this.a = b;
        this.b = btaVar;
        this.c = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        String str = this.c;
        bta btaVar = this.b;
        switch (b) {
            case 0:
                pm.g(str);
                btaVar.j().Q(R.raw.copy, 36, md6.M0(2131742547, null)).k(false);
                break;
            case 1:
                pm.g(str);
                btaVar.j().Q(R.raw.copy, 36, md6.M0(2131742547, null)).k(false);
                break;
            default:
                pm.g(str);
                btaVar.j().Q(R.raw.copy, 36, md6.M0(2131742547, null)).k(false);
                break;
        }
    }
}
