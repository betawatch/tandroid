// default package

import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class si0 implements zv2, Iterator, Closeable {
    public static final ri0 c = new ri0("eof ");
    public vz0 a;
    public ArrayList b;

    static {
        hi6.a(si0.class);
    }

    public final void a(vz0 vz0Var) {
        if (vz0Var != null) {
            this.b = new ArrayList(this.b);
            vz0Var.setParent(this);
            this.b.add(vz0Var);
        }
    }

    public final long b() {
        long j = 0;
        for (int i = 0; i < this.b.size(); i++) {
            j += ((vz0) this.b.get(i)).getSize();
        }
        return j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    public final void d(WritableByteChannel writableByteChannel) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vz0) obj).getBox(writableByteChannel);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        vz0 vz0Var = this.a;
        ri0 ri0Var = c;
        if (vz0Var == ri0Var) {
            return false;
        }
        if (vz0Var != null) {
            return true;
        }
        try {
            if (vz0Var == null || vz0Var == ri0Var) {
                this.a = ri0Var;
                throw new NoSuchElementException();
            }
            this.a = vz0Var;
            return true;
        } catch (NoSuchElementException unused) {
            this.a = ri0Var;
            return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        vz0 vz0Var = this.a;
        ri0 ri0Var = c;
        if (vz0Var != null && vz0Var != ri0Var) {
            this.a = null;
            return vz0Var;
        }
        this.a = ri0Var;
        c85.o();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[");
        for (int i = 0; i < this.b.size(); i++) {
            if (i > 0) {
                sb.append(";");
            }
            sb.append(((vz0) this.b.get(i)).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
