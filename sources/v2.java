// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class v2 implements Iterator {
    public final /* synthetic */ byte a;
    public int b;
    public final Object c;

    public v2(Object[] objArr) {
        this.a = (byte) 1;
        objArr.getClass();
        this.c = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (this.b < ((y2) obj).f()) {
                    break;
                }
                break;
            case 1:
                if (this.b < ((Object[]) obj).length) {
                    break;
                }
                break;
            default:
                if (this.b < ((uz) obj).a) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    wd5.o();
                    return null;
                }
                int i = this.b;
                this.b = i + 1;
                return ((y2) obj).get(i);
            case 1:
                try {
                    int i2 = this.b;
                    this.b = i2 + 1;
                    return ((Object[]) obj)[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.b--;
                    throw new NoSuchElementException(e.getMessage());
                }
            default:
                uz uzVar = (uz) obj;
                String[] strArr = uzVar.c;
                int i3 = this.b;
                String str = strArr[i3];
                String str2 = uzVar.b[i3];
                if (str == null) {
                    str = "";
                }
                tz tzVar = new tz();
                if (str2 == null) {
                    nn6.k("Object must not be null");
                    return null;
                }
                tzVar.a = str2.trim();
                if (str2.length() == 0) {
                    nn6.k("String must not be empty");
                    return null;
                }
                tzVar.b = str;
                tzVar.c = uzVar;
                this.b++;
                return tzVar;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                uz uzVar = (uz) this.c;
                int i = this.b;
                int i2 = i - 1;
                this.b = i2;
                int i3 = uzVar.a;
                if (i2 >= i3) {
                    nn6.k("Must be false");
                    return;
                }
                int i4 = (i3 - i2) - 1;
                if (i4 > 0) {
                    String[] strArr = uzVar.b;
                    System.arraycopy(strArr, i, strArr, i2, i4);
                    String[] strArr2 = uzVar.c;
                    System.arraycopy(strArr2, i, strArr2, i2, i4);
                }
                int i5 = uzVar.a - 1;
                uzVar.a = i5;
                uzVar.b[i5] = null;
                uzVar.c[i5] = null;
                return;
        }
    }

    public v2(y2 y2Var) {
        this.a = (byte) 0;
        this.c = y2Var;
    }

    public v2(uz uzVar) {
        this.a = (byte) 2;
        this.c = uzVar;
        this.b = 0;
    }
}
