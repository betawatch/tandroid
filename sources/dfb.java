// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dfb implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mfb b;

    public /* synthetic */ dfb(mfb mfbVar, byte b) {
        this.a = b;
        this.b = mfbVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        mfb mfbVar = this.b;
        switch (b) {
            case 0:
                rfb rfbVar = mfbVar.a0;
                rfbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = rfbVar.q1;
                hashSet.clear();
                if (rfbVar.A1 && rfbVar.w1) {
                    rfbVar.w1 = false;
                }
                pic picVar = rfbVar.M1;
                if (picVar != null) {
                    picVar.a(rfbVar.i1);
                }
                yfb yfbVar = rfbVar.N1;
                if (yfbVar != null) {
                    yfbVar.a(new HashSet(hashSet));
                }
                mfbVar.h(true);
                break;
            case 1:
                rfb rfbVar2 = mfbVar.a0;
                int i = rfb.T1;
                rfbVar2.B0(new pfb(5, rfbVar2.a, (ArrayList) obj), new za8(rfbVar2, b2), false);
                break;
            case 2:
                rfb rfbVar3 = mfbVar.a0;
                HashSet hashSet2 = rfbVar3.q1;
                hashSet2.add(Integer.valueOf(((qbb) obj).a));
                mfbVar.h(true);
                yfb yfbVar2 = rfbVar3.N1;
                if (yfbVar2 != null) {
                    yfbVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                mfbVar.J = str;
                mfbVar.h(false);
                break;
        }
    }
}
