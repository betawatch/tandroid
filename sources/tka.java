// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tka implements rja {
    public final dla a;

    public tka(dla dlaVar) {
        dlaVar.getClass();
        this.a = dlaVar;
    }

    @Override // rja
    public final Object d() {
        return new ska(this.a.a(null), null, null);
    }

    @Override // rja
    public final void h(Object obj, llc llcVar) {
        byte[] bytes = q36.d.b(ska.Companion.serializer(), (ska) obj).getBytes(tl1.a);
        bytes.getClass();
        llcVar.a.write(bytes);
    }

    @Override // rja
    public final Object m(FileInputStream fileInputStream) {
        try {
            q36 q36Var = q36.d;
            String str = new String(k9e.b(fileInputStream), tl1.a);
            eyf eyfVar = q36Var.b;
            return (ska) q36Var.a(ska.Companion.serializer(), str);
        } catch (Exception e) {
            throw new n03("Cannot parse session data", e);
        }
    }
}
