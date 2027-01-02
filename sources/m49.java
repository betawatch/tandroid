// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m49 {
    public final TLObject a;
    public final long b;
    public int c;

    public m49(int i, TLObject tLObject) {
        this.a = tLObject;
        this.c = i;
        if (tLObject instanceof w8d) {
            this.b = ((w8d) tLObject).id;
        } else if (tLObject instanceof jlb) {
            this.b = -((jlb) tLObject).id;
        }
    }
}
