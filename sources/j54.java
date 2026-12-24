// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class j54 extends ltc {
    public final /* synthetic */ k54 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j54(k54 k54Var, String str) {
        super(str, (c7c) null);
        this.e = k54Var;
    }

    @Override // ltc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        k54 k54Var = this.e;
        o54 o54Var = k54Var.y;
        Pattern pattern = o54.O1;
        pq7 v1 = pq7.v1(o54Var.a);
        String url = getURL();
        o54 o54Var2 = k54Var.y;
        v1.M3(url, o54Var2.l1, 1, null);
        o54Var2.C0();
        o54Var2.dismiss();
    }
}
