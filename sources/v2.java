// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                if (this.b < ((y2) obj).c()) {
                    break;
                }
                break;
            case 1:
                if (this.b < ((Object[]) obj).length) {
                    break;
                }
                break;
            default:
                if (this.b < ((u00) obj).a) {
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
                    we5.n();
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
                u00 u00Var = (u00) obj;
                String[] strArr = u00Var.c;
                int i3 = this.b;
                String str = strArr[i3];
                String str2 = u00Var.b[i3];
                if (str == null) {
                    str = "";
                }
                t00 t00Var = new t00();
                if (str2 == null) {
                    no6.j("Object must not be null");
                    return null;
                }
                t00Var.a = str2.trim();
                if (str2.length() == 0) {
                    no6.j("String must not be empty");
                    return null;
                }
                t00Var.b = str;
                t00Var.c = u00Var;
                this.b++;
                return t00Var;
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
                u00 u00Var = (u00) this.c;
                int i = this.b;
                int i2 = i - 1;
                this.b = i2;
                int i3 = u00Var.a;
                if (i2 >= i3) {
                    no6.j("Must be false");
                    return;
                }
                int i4 = (i3 - i2) - 1;
                if (i4 > 0) {
                    String[] strArr = u00Var.b;
                    System.arraycopy(strArr, i, strArr, i2, i4);
                    String[] strArr2 = u00Var.c;
                    System.arraycopy(strArr2, i, strArr2, i2, i4);
                }
                int i5 = u00Var.a - 1;
                u00Var.a = i5;
                u00Var.b[i5] = null;
                u00Var.c[i5] = null;
                return;
        }
    }

    public v2(y2 y2Var) {
        this.a = (byte) 0;
        this.c = y2Var;
    }

    public v2(u00 u00Var) {
        this.a = (byte) 2;
        this.c = u00Var;
        this.b = 0;
    }
}
