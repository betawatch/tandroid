// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                if (this.b < ((w00) obj).a) {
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
                    bf5.n();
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
                w00 w00Var = (w00) obj;
                String[] strArr = w00Var.c;
                int i3 = this.b;
                String str = strArr[i3];
                String str2 = w00Var.b[i3];
                if (str == null) {
                    str = "";
                }
                v00 v00Var = new v00();
                if (str2 == null) {
                    to6.k("Object must not be null");
                    return null;
                }
                v00Var.a = str2.trim();
                if (str2.length() == 0) {
                    to6.k("String must not be empty");
                    return null;
                }
                v00Var.b = str;
                v00Var.c = w00Var;
                this.b++;
                return v00Var;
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
                w00 w00Var = (w00) this.c;
                int i = this.b;
                int i2 = i - 1;
                this.b = i2;
                int i3 = w00Var.a;
                if (i2 >= i3) {
                    to6.k("Must be false");
                    return;
                }
                int i4 = (i3 - i2) - 1;
                if (i4 > 0) {
                    String[] strArr = w00Var.b;
                    System.arraycopy(strArr, i, strArr, i2, i4);
                    String[] strArr2 = w00Var.c;
                    System.arraycopy(strArr2, i, strArr2, i2, i4);
                }
                int i5 = w00Var.a - 1;
                w00Var.a = i5;
                w00Var.b[i5] = null;
                w00Var.c[i5] = null;
                return;
        }
    }

    public v2(y2 y2Var) {
        this.a = (byte) 0;
        this.c = y2Var;
    }

    public v2(w00 w00Var) {
        this.a = (byte) 2;
        this.c = w00Var;
        this.b = 0;
    }
}
