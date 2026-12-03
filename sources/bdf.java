// default package

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bdf implements wbf {
    public final g66 a;
    public final sbf b;

    public bdf(Context context, sbf sbfVar) {
        this.b = sbfVar;
        p61 p61Var = p61.e;
        gbc.b(context);
        ebc c = gbc.a().c(p61Var);
        if (p61.d.contains(new r54("json"))) {
            new g66(new r9f(c, (byte) 2));
        }
        this.a = new g66(new r9f(c, (byte) 3));
    }

    @Override // wbf
    public final void a(qib qibVar) {
        ijd ijdVar;
        xv7 xv7Var;
        sbf sbfVar = this.b;
        sbfVar.getClass();
        fbc fbcVar = (fbc) this.a.get();
        sbfVar.getClass();
        qdf qdfVar = qdf.n;
        myd mydVar = (myd) qibVar.b;
        ((w3f) qibVar.c).h = false;
        w3f w3fVar = (w3f) qibVar.c;
        w3fVar.f = Boolean.FALSE;
        mydVar.b = new w7f(w3fVar);
        try {
            qdf.O3();
            mxe mxeVar = new mxe(mydVar);
            b29 b29Var = new b29();
            qdfVar.m(b29Var);
            HashMap hashMap = new HashMap(b29Var.a);
            HashMap hashMap2 = new HashMap(b29Var.b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ijdVar = new ijd(byteArrayOutputStream, hashMap, hashMap2);
                xv7Var = (xv7) hashMap.get(mxe.class);
            } catch (IOException unused) {
            }
            if (xv7Var == null) {
                throw new s54("No encoder for ".concat(String.valueOf(mxe.class)));
            }
            xv7Var.a(mxeVar, ijdVar);
            fbcVar.a(new na0(null, byteArrayOutputStream.toByteArray(), wr8.b, null), new knb((byte) 20));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
