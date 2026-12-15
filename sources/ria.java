// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ria implements pha {
    public final bja a;

    public ria(bja bjaVar) {
        bjaVar.getClass();
        this.a = bjaVar;
    }

    @Override // pha
    public final Object d() {
        return new qia(this.a.a(null), null, null);
    }

    @Override // pha
    public final void h(Object obj, mic micVar) {
        byte[] bytes = a36.d.b(qia.Companion.serializer(), (qia) obj).getBytes(wl1.a);
        bytes.getClass();
        micVar.a.write(bytes);
    }

    @Override // pha
    public final Object l(FileInputStream fileInputStream) {
        try {
            a36 a36Var = a36.d;
            String str = new String(s5e.b(fileInputStream), wl1.a);
            iuf iufVar = a36Var.b;
            return (qia) a36Var.a(qia.Companion.serializer(), str);
        } catch (Exception e) {
            throw new q03("Cannot parse session data", e);
        }
    }
}
