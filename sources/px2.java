// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class px2 implements ut7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ px2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        ya yaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                f40 f40Var = (f40) obj;
                if (i == 25) {
                    f40Var.o(false);
                    break;
                }
                break;
            case 1:
                iub iubVar = (iub) obj;
                if (i == 265) {
                    iubVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((iy0) obj).invalidate();
                break;
            case 3:
                i79 i79Var = (i79) obj;
                if (objArr.length > 1 && objArr[1] == i79Var.k2) {
                    i79Var.y0();
                    break;
                }
                break;
            case 4:
                vrb vrbVar = (vrb) obj;
                if (i == 259) {
                    ul.e3(new rcb(vrbVar, (byte) 23));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                m2d m2dVar = (m2d) obj;
                if (!m2dVar.r && (yaVar = m2dVar.a) != null) {
                    yaVar.h3.O(true);
                    break;
                }
                break;
        }
    }
}
