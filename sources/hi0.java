// default package

import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class hi0 implements xx2, Iterator, Closeable {
    public static final gi0 c = new gi0("eof ");
    public zz0 a;
    public ArrayList b;

    static {
        dk6.a(hi0.class);
    }

    public final void a(zz0 zz0Var) {
        if (zz0Var != null) {
            this.b = new ArrayList(this.b);
            zz0Var.setParent(this);
            this.b.add(zz0Var);
        }
    }

    public final long b() {
        long j = 0;
        for (int i = 0; i < this.b.size(); i++) {
            j += ((zz0) this.b.get(i)).getSize();
        }
        return j;
    }

    public final void c(WritableByteChannel writableByteChannel) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zz0) obj).getBox(writableByteChannel);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zz0 zz0Var = this.a;
        gi0 gi0Var = c;
        if (zz0Var == gi0Var) {
            return false;
        }
        if (zz0Var != null) {
            return true;
        }
        try {
            if (zz0Var == null || zz0Var == gi0Var) {
                this.a = gi0Var;
                throw new NoSuchElementException();
            }
            this.a = zz0Var;
            return true;
        } catch (NoSuchElementException unused) {
            this.a = gi0Var;
            return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        zz0 zz0Var = this.a;
        gi0 gi0Var = c;
        if (zz0Var != null && zz0Var != gi0Var) {
            this.a = null;
            return zz0Var;
        }
        this.a = gi0Var;
        pb5.o();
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
            sb.append(((zz0) this.b.get(i)).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
