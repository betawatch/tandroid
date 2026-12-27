// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class cw6 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public cw6(e81 e81Var, cw6 cw6Var, String str) {
        this.a = (byte) 0;
        this.b = e81Var;
        this.c = cw6Var;
        this.d = str;
        this.e = new DataInputStream(e81Var);
    }

    public void a(iwf iwfVar) {
        iwfVar.v(this);
    }

    public final void b(cw6 cw6Var) {
        cw6Var.g();
        cw6Var.e(this);
        cw6 cw6Var2 = (cw6) this.d;
        if (cw6Var2 == null) {
            this.c = cw6Var;
            this.d = cw6Var;
        } else {
            cw6Var2.f = cw6Var;
            cw6Var.e = cw6Var2;
            this.d = cw6Var;
        }
    }

    public final bw6 c() {
        e81 e81Var = (e81) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        bw6 bw6Var = (bw6) this.f;
        if (bw6Var != null) {
            while (bw6Var.i() > 0) {
                if (((cj9) ((e81) bw6Var.b)).skip(bw6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        bw6 bw6Var2 = new bw6(readInt == 1 ? new cj9(e81Var, 16L, dataInputStream.readLong() - 16) : new cj9(e81Var, 8L, readInt - 8), this, new String(bArr, "ISO8859_1"), (byte) 0);
        this.f = bw6Var2;
        return bw6Var2;
    }

    public final bw6 d(String str) {
        bw6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        av3.d(cz6.o("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(cw6 cw6Var) {
        this.b = cw6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        cw6 cw6Var = (cw6) this.e;
        if (cw6Var != null) {
            cw6Var.f = (cw6) this.f;
        } else {
            cw6 cw6Var2 = (cw6) this.b;
            if (cw6Var2 != null) {
                cw6Var2.c = (cw6) this.f;
            }
        }
        cw6 cw6Var3 = (cw6) this.f;
        if (cw6Var3 != null) {
            cw6Var3.e = cw6Var;
        } else {
            cw6 cw6Var4 = (cw6) this.b;
            if (cw6Var4 != null) {
                cw6Var4.d = cw6Var;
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

    public cw6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
