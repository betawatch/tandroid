// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8f b;

    public /* synthetic */ gp0(d8f d8fVar, byte b) {
        this.a = b;
        this.b = d8fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                d8fVar.a(null);
                break;
            case 1:
                d8fVar.a(null);
                break;
            case 2:
                nm.h3(new gp0(d8fVar, b2));
                break;
            case 3:
                s81.l0 = false;
                long v0 = s81.v0(og4.k(4), 5);
                long v02 = s81.v0(og4.k(4), 4);
                long v03 = s81.v0(og4.k(100), 0) + s81.v0(og4.k(0), 0);
                long v04 = s81.v0(og4.k(101), 0) + s81.v0(og4.k(2), 0);
                long v05 = s81.v0(og4.k(5), 1) + s81.v0(og4.k(3), 1);
                long v06 = s81.v0(og4.k(5), 2) + s81.v0(og4.k(3), 2);
                long v07 = s81.v0(og4.k(4), 3) + s81.v0(new File(og4.k(4), "acache"), 0);
                long v08 = s81.v0(og4.k(1), 0);
                long v09 = s81.v0(og4.k(6), 0);
                long v010 = s81.v0(nm.R0(), 1);
                boolean z = y21.a;
                long j = v0 + v02 + v04 + v08 + v03 + v05 + v06 + v07 + v09 + v010;
                s81.n0 = Long.valueOf(j);
                s81.m0 = System.currentTimeMillis();
                if (!s81.l0) {
                    nm.h3(new lg(d8fVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (d8fVar != null) {
                    d8fVar.a(null);
                    break;
                }
                break;
            case 5:
                if (d8fVar != null) {
                    d8fVar.a(null);
                    break;
                }
                break;
            case 6:
                if (d8fVar != null) {
                    d8fVar.a(null);
                    break;
                }
                break;
            case 7:
                if (d8fVar != null) {
                    d8fVar.a(null);
                    break;
                }
                break;
            case 8:
                if (d8fVar != null) {
                    d8fVar.a(null);
                    break;
                }
                break;
            case 9:
                d8fVar.a(null);
                break;
            case 10:
                if (d8fVar != null) {
                    d8fVar.a(null);
                    break;
                }
                break;
            case 11:
                if (d8fVar != null) {
                    d8fVar.a(null);
                    break;
                }
                break;
            case 12:
                int i = ShortcutResultReceiver.a;
                d8fVar.a(Boolean.TRUE);
                break;
            case 13:
                d8fVar.a(1);
                break;
            case 14:
                d8fVar.a(LaunchActivity.T());
                break;
            case 15:
                d8fVar.a("Wallet engine is closed");
                break;
            case 16:
                d8fVar.a(null);
                break;
            default:
                d8fVar.a(null);
                break;
        }
    }
}
