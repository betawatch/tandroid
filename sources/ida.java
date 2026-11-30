// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ida implements lca {
    public final sda a;

    public ida(sda sdaVar) {
        sdaVar.getClass();
        this.a = sdaVar;
    }

    @Override // lca
    public final Object e() {
        return new hda(this.a.a(null), null, null);
    }

    @Override // lca
    public final void n(Object obj, ncc nccVar) {
        byte[] bytes = uy5.d.b(hda.Companion.serializer(), (hda) obj).getBytes(mk1.a);
        bytes.getClass();
        nccVar.a.write(bytes);
    }

    @Override // lca
    public final Object p(FileInputStream fileInputStream) {
        try {
            uy5 uy5Var = uy5.d;
            String str = new String(ozd.b(fileInputStream), mk1.a);
            hof hofVar = uy5Var.b;
            return (hda) uy5Var.a(hda.Companion.serializer(), str);
        } catch (Exception e) {
            throw new ky2("Cannot parse session data", e);
        }
    }
}
