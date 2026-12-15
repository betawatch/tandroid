// default package

import j$.util.Objects;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class d36 implements zv3 {
    public final /* synthetic */ byte a = 1;
    public String b;

    public d36(String str) {
        str.getClass();
        this.b = str;
    }

    public static CharSequence e(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // zv3
    public final int a(int i) {
        return -1;
    }

    @Override // zv3
    public final boolean b(int i) {
        return false;
    }

    public final void c(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(e(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    sb.append(e(it.next()));
                }
            }
        } catch (IOException e) {
            l57.a(e);
        }
    }

    @Override // zv3
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    public final String d(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        c(sb, it);
        return sb.toString();
    }

    @Override // zv3
    public final int length() {
        return this.b.length();
    }

    @Override // zv3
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

    public /* synthetic */ d36() {
    }
}
