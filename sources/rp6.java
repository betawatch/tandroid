// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class rp6 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public rp6(u61 u61Var, rp6 rp6Var, String str) {
        this.a = (byte) 0;
        this.b = u61Var;
        this.c = rp6Var;
        this.d = str;
        this.e = new DataInputStream(u61Var);
    }

    public void a(j1e j1eVar) {
        j1eVar.v(this);
    }

    public final void b(rp6 rp6Var) {
        rp6Var.g();
        rp6Var.e(this);
        rp6 rp6Var2 = (rp6) this.d;
        if (rp6Var2 == null) {
            this.c = rp6Var;
            this.d = rp6Var;
        } else {
            rp6Var2.f = rp6Var;
            rp6Var.e = rp6Var2;
            this.d = rp6Var;
        }
    }

    public final qp6 c() {
        u61 u61Var = (u61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        qp6 qp6Var = (qp6) this.f;
        if (qp6Var != null) {
            while (qp6Var.i() > 0) {
                if (((ob9) ((u61) qp6Var.b)).skip(qp6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        qp6 qp6Var2 = new qp6(readInt == 1 ? new ob9(u61Var, 16L, dataInputStream.readLong() - 16) : new ob9(u61Var, 8L, readInt - 8), this, new String(bArr, "ISO8859_1"), (byte) 0);
        this.f = qp6Var2;
        return qp6Var2;
    }

    public final qp6 d(String str) {
        qp6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        vu3.d(io4.q("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(rp6 rp6Var) {
        this.b = rp6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        rp6 rp6Var = (rp6) this.e;
        if (rp6Var != null) {
            rp6Var.f = (rp6) this.f;
        } else {
            rp6 rp6Var2 = (rp6) this.b;
            if (rp6Var2 != null) {
                rp6Var2.c = (rp6) this.f;
            }
        }
        rp6 rp6Var3 = (rp6) this.f;
        if (rp6Var3 != null) {
            rp6Var3.e = rp6Var;
        } else {
            rp6 rp6Var4 = (rp6) this.b;
            if (rp6Var4 != null) {
                rp6Var4.d = rp6Var;
            }
        }
        this.b = null;
        this.f = null;
        this.e = null;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return getClass().getSimpleName() + "{" + f() + "}";
            default:
                return super.toString();
        }
    }

    public rp6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
