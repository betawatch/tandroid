// default package

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bcf implements waf {
    public final l56 a;
    public final saf b;

    public bcf(Context context, saf safVar) {
        this.b = safVar;
        c61 c61Var = c61.e;
        kac.b(context);
        iac c = kac.a().c(c61Var);
        if (c61.d.contains(new w44("json"))) {
            new l56(new r8f(c, (byte) 2));
        }
        this.a = new l56(new r8f(c, (byte) 3));
    }

    @Override // waf
    public final void a(pob pobVar) {
        jid jidVar;
        gv7 gv7Var;
        saf safVar = this.b;
        safVar.getClass();
        jac jacVar = (jac) this.a.get();
        safVar.getClass();
        qcf qcfVar = qcf.n;
        mxd mxdVar = (mxd) pobVar.b;
        ((y2f) pobVar.c).h = false;
        y2f y2fVar = (y2f) pobVar.c;
        y2fVar.f = Boolean.FALSE;
        mxdVar.b = new x6f(y2fVar);
        try {
            qcf.O3();
            owe oweVar = new owe(mxdVar);
            pob pobVar2 = new pob((byte) 11);
            qcfVar.j(pobVar2);
            HashMap hashMap = new HashMap((HashMap) pobVar2.b);
            HashMap hashMap2 = new HashMap((HashMap) pobVar2.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                jidVar = new jid(byteArrayOutputStream, hashMap, hashMap2);
                gv7Var = (gv7) hashMap.get(owe.class);
            } catch (IOException unused) {
            }
            if (gv7Var == null) {
                throw new x44("No encoder for ".concat(String.valueOf(owe.class)));
            }
            gv7Var.a(oweVar, jidVar);
            jacVar.a(new z90(null, byteArrayOutputStream.toByteArray(), gr8.b, null), new qmb((byte) 21));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
