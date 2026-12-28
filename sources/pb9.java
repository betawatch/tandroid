// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pb9 {
    public final TLObject a;
    public final long b;
    public int c;

    public pb9(int i, TLObject tLObject) {
        this.a = tLObject;
        this.c = i;
        if (tLObject instanceof qzc) {
            this.b = ((qzc) tLObject).id;
        } else if (tLObject instanceof tub) {
            this.b = -((tub) tLObject).id;
        }
    }
}
