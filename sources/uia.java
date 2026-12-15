// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class uia implements sha {
    public final eja a;

    public uia(eja ejaVar) {
        ejaVar.getClass();
        this.a = ejaVar;
    }

    @Override // sha
    public final Object d() {
        return new tia(this.a.a(null), null, null);
    }

    @Override // sha
    public final void h(Object obj, tic ticVar) {
        byte[] bytes = c36.d.b(tia.Companion.serializer(), (tia) obj).getBytes(wl1.a);
        bytes.getClass();
        ticVar.a.write(bytes);
    }

    @Override // sha
    public final Object l(FileInputStream fileInputStream) {
        try {
            c36 c36Var = c36.d;
            String str = new String(c6e.b(fileInputStream), wl1.a);
            suf sufVar = c36Var.b;
            return (tia) c36Var.a(tia.Companion.serializer(), str);
        } catch (Exception e) {
            throw new q03("Cannot parse session data", e);
        }
    }
}
