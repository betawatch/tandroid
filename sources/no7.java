// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class no7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m7g b;
    public final /* synthetic */ String c;

    public /* synthetic */ no7(m7g m7gVar, String str, byte b) {
        this.a = b;
        this.b = m7gVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.V(new b3g(this.c));
                break;
            case 1:
                m7g m7gVar = this.b;
                String str = this.c;
                String str2 = (String) m7gVar.s().r4.Y1.g;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                i4h.w(((e) m7gVar.b).getContext(), str2 + Uri.encode(str), false);
                break;
            case 2:
                m7g m7gVar2 = this.b;
                String str3 = this.c;
                m7gVar2.n();
                i4h.u(((e) m7gVar2.b).getContext(), "https://fragment.com/username/".concat(str3));
                break;
            case 3:
                i4h.u(((e) this.b.b).getContext(), "tel:".concat(this.c));
                break;
            case 4:
                m7g m7gVar3 = this.b;
                pm.g(this.c);
                m7gVar3.p().i(md6.M0(2131746827, null)).j();
                break;
            case 5:
                i4h.u(((e) this.b.b).getContext(), "tel:".concat(this.c));
                break;
            default:
                m7g m7gVar4 = this.b;
                pm.g(this.c);
                m7gVar4.p().i(md6.M0(2131746827, null)).j();
                break;
        }
    }
}
