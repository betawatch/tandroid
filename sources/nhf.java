// default package

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nhf implements jgf {
    public final a96 a;
    public final egf b;

    public nhf(Context context, egf egfVar) {
        this.b = egfVar;
        c71 c71Var = c71.e;
        tfc.b(context);
        qfc c = tfc.a().c(c71Var);
        if (c71.d.contains(new o64("json"))) {
            new a96(new def(c, (byte) 2));
        }
        this.a = new a96(new def(c, (byte) 3));
    }

    @Override // jgf
    public final void a(ugc ugcVar) {
        vnd vndVar;
        iz7 iz7Var;
        egf egfVar = this.b;
        egfVar.getClass();
        sfc sfcVar = (sfc) this.a.get();
        egfVar.getClass();
        cif cifVar = cif.n;
        dyd dydVar = (dyd) ugcVar.b;
        ((j8f) ugcVar.c).h = false;
        j8f j8fVar = (j8f) ugcVar.c;
        j8fVar.f = Boolean.FALSE;
        dydVar.b = new jcf(j8fVar);
        try {
            cif.M3();
            z1f z1fVar = new z1f(dydVar);
            z59 z59Var = new z59();
            cifVar.f(z59Var);
            HashMap hashMap = new HashMap(z59Var.a);
            HashMap hashMap2 = new HashMap(z59Var.b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                vndVar = new vnd(byteArrayOutputStream, hashMap, hashMap2);
                iz7Var = (iz7) hashMap.get(z1f.class);
            } catch (IOException unused) {
            }
            if (iz7Var == null) {
                throw new p64("No encoder for ".concat(String.valueOf(z1f.class)));
            }
            iz7Var.a(z1fVar, vndVar);
            sfcVar.a(new ya0(null, byteArrayOutputStream.toByteArray(), pv8.b, null), new rfc((byte) 0));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
