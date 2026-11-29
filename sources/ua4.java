// default package

import android.net.Uri;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua4 implements m86 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ ua4(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ab, code lost:
    
        if ((android.os.SystemClock.uptimeMillis() - r5.c) < 1000) goto L47;
     */
    @Override // m86
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ClickableSpan clickableSpan) {
        s67 s67Var;
        String url;
        TLRPC.User user;
        String str;
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                ya4 ya4Var = (ya4) callback;
                wa4 wa4Var = ya4Var.I;
                if (wa4Var != null && (s67Var = ya4Var.J) != null) {
                    no7 no7Var = (no7) wa4Var;
                    qo7 qo7Var = no7Var.z3;
                    qb4 qb4Var = qo7Var.a0;
                    boolean z = clickableSpan instanceof lbc;
                    TLRPC.User Y1 = z ? qo7Var.getMessagesController().Y1(Utilities.A(((lbc) clickableSpan).getURL())) : null;
                    if (!z) {
                        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof qp4)) ? null : ((URLSpan) clickableSpan).getURL();
                    } else if (Y1 != null) {
                        url = "@";
                    }
                    boolean z2 = true;
                    String b2 = ioe.b(url, url != null && m11.h(url));
                    if (b2 != null && qb4Var.b != null && url.equals(qo7Var.b0)) {
                        user = Y1;
                        break;
                    } else {
                        user = Y1;
                    }
                    z2 = false;
                    if (b2 != null && !z2) {
                        boolean equals = b2.equals("iv");
                        int i = no7Var.n3;
                        if (equals) {
                            str = "open_iv";
                            b2 = null;
                        } else {
                            str = "open_link";
                        }
                        qo7Var.h0(qo7Var.n0(i, s67Var, str, b2), false, equals ? m11.C(Uri.parse(url)).toString() : null);
                        qo7Var.b0 = url;
                    }
                    if (z) {
                        if (!z2) {
                            qo7Var.getMessagesController().J3(user, null, qo7Var, 0);
                            break;
                        }
                    }
                }
                clickableSpan.onClick(ya4Var.x);
                break;
            case 1:
                wn8 wn8Var = (wn8) callback;
                ArrayList arrayList = new ArrayList();
                arrayList.add(wn8Var.x2);
                qv0 qv0Var = new qv0(wn8Var, (byte) 10);
                e eVar = wn8Var.o2;
                if (eVar != null) {
                    qv0Var.setParentFragment(eVar);
                }
                new tn8(wn8Var, qv0Var, wn8Var.getContext(), wn8Var.J0, arrayList).show();
                break;
            default:
                c7c c7cVar = (c7c) callback;
                if (clickableSpan != null) {
                    clickableSpan.onClick(c7cVar.b);
                    break;
                }
                break;
        }
    }
}
