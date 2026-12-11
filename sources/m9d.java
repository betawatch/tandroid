// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegateTimestamp;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class m9d implements l9d, RequestDelegateTimestamp {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m9d(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        r11 r11Var = (r11) this.a;
        m01 m01Var = (m01) this.b;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        r11Var.e.execute(new rf7((Object) r11Var, (Object) arrayList, (Object) m01Var, j2, (byte) 3));
    }

    @Override // l9d
    public final Object run() {
        w wVar = (w) this.a;
        byte[] bArr = (byte[]) this.b;
        synchronized (wVar) {
            if (bArr != null) {
                if (wVar.d.size() + bArr.length <= 16777216) {
                    wVar.d.write(bArr, 0, bArr.length);
                }
            }
            wVar.d.reset();
            throw new IllegalStateException("Widget engine: argument too large");
        }
        return null;
    }
}
