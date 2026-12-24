// default package

import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class ii0 implements dy2, Iterator, Closeable {
    public static final hi0 c = new hi0("eof ");
    public vz0 a;
    public ArrayList b;

    static {
        pl6.a(ii0.class);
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
        hi0 hi0Var = c;
        if (vz0Var == hi0Var) {
            return false;
        }
        if (vz0Var != null) {
            return true;
        }
        try {
            if (vz0Var == null || vz0Var == hi0Var) {
                this.a = hi0Var;
                throw new NoSuchElementException();
            }
            this.a = vz0Var;
            return true;
        } catch (NoSuchElementException unused) {
            this.a = hi0Var;
            return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        vz0 vz0Var = this.a;
        hi0 hi0Var = c;
        if (vz0Var != null && vz0Var != hi0Var) {
            this.a = null;
            return vz0Var;
        }
        this.a = hi0Var;
        ad5.n();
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
