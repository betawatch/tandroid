// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sca b;
    public final /* synthetic */ String c;

    public /* synthetic */ ar7(sca scaVar, String str, byte b) {
        this.a = b;
        this.b = scaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.C(new e3g(this.c));
                break;
            case 1:
                sca scaVar = this.b;
                String str = this.c;
                String str2 = (String) scaVar.j().r4.Y1.g;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                j4h.w(((e) scaVar.b).getContext(), str2 + Uri.encode(str), false);
                break;
            case 2:
                sca scaVar2 = this.b;
                String str3 = this.c;
                scaVar2.d();
                j4h.u(((e) scaVar2.b).getContext(), "https://fragment.com/username/".concat(str3));
                break;
            case 3:
                j4h.u(((e) this.b.b).getContext(), "tel:".concat(this.c));
                break;
            case 4:
                sca scaVar3 = this.b;
                pm.g(this.c);
                scaVar3.h().i(rf6.M0(2131746827, null)).j();
                break;
            case 5:
                j4h.u(((e) this.b.b).getContext(), "tel:".concat(this.c));
                break;
            default:
                sca scaVar4 = this.b;
                pm.g(this.c);
                scaVar4.h().i(rf6.M0(2131746827, null)).j();
                break;
        }
    }
}
