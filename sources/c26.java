// default package

import j$.util.Objects;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class c26 implements iv3 {
    public final /* synthetic */ byte a;
    public String b;

    public c26(String str) {
        this.a = (byte) 0;
        str.getClass();
        this.b = str;
    }

    public static CharSequence c(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public final void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(c(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    sb.append(c(it.next()));
                }
            }
        } catch (IOException e) {
            k47.b(e);
        }
    }

    public final String b(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        a(sb, it);
        return sb.toString();
    }

    @Override // iv3
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override // iv3
    public final int f(int i) {
        return -1;
    }

    @Override // iv3
    public final int length() {
        return this.b.length();
    }

    @Override // iv3
    public final boolean s(int i) {
        return false;
    }

    @Override // iv3
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return this.b;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ c26(byte b) {
        this.a = b;
    }
}
