// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ke2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oe2 b;

    public /* synthetic */ ke2(oe2 oe2Var, byte b) {
        this.a = b;
        this.b = oe2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final oe2 oe2Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() { // from class: le2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                oe2 oe2Var2 = oe2Var;
                                oe2Var2.N = elapsedRealtime;
                                oe2Var2.O = false;
                                if (tLObject2 != null) {
                                    mjd mjdVar = (mjd) tLObject2;
                                    mk7.w1(oe2Var2.C.a).o4(mjdVar.users, false);
                                    mk7.w1(oe2Var2.C.a).h4(mjdVar.chats, false);
                                    r3c r3cVar = oe2Var2.b;
                                    int i = r3cVar.participants_count;
                                    int i2 = mjdVar.count;
                                    if (i != i2) {
                                        r3cVar.participants_count = i2;
                                        if (z21.a) {
                                            h50.q(oe2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        ex7.f(oe2Var2.C.a).k(ex7.x2, Long.valueOf(oe2Var2.c), Long.valueOf(oe2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof ijd;
                                oe2 oe2Var3 = oe2Var;
                                if (!z) {
                                    oe2Var3.getClass();
                                    break;
                                } else {
                                    ijd ijdVar = (ijd) tLObject2;
                                    oe2Var3.b = ijdVar.call;
                                    mk7.w1(oe2Var3.C.a).o4(ijdVar.users, false);
                                    mk7.w1(oe2Var3.C.a).h4(ijdVar.chats, false);
                                    ArrayList<u3c> arrayList = ijdVar.participants;
                                    String str = ijdVar.participants_next_offset;
                                    r3c r3cVar2 = ijdVar.call;
                                    oe2Var3.n(arrayList, true, "", str, r3cVar2.version, r3cVar2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                oe2Var.getClass();
                if (tLObject != null) {
                    mk7.w1(oe2Var.C.a).d4((y1d) tLObject, false);
                    break;
                }
                break;
            case 2:
                oe2Var.getClass();
                if (tLObject != null) {
                    mk7.w1(oe2Var.C.a).d4((y1d) tLObject, false);
                    break;
                }
                break;
            default:
                oe2Var.getClass();
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: le2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                oe2 oe2Var2 = oe2Var;
                                oe2Var2.N = elapsedRealtime;
                                oe2Var2.O = false;
                                if (tLObject2 != null) {
                                    mjd mjdVar = (mjd) tLObject2;
                                    mk7.w1(oe2Var2.C.a).o4(mjdVar.users, false);
                                    mk7.w1(oe2Var2.C.a).h4(mjdVar.chats, false);
                                    r3c r3cVar = oe2Var2.b;
                                    int i = r3cVar.participants_count;
                                    int i2 = mjdVar.count;
                                    if (i != i2) {
                                        r3cVar.participants_count = i2;
                                        if (z21.a) {
                                            h50.q(oe2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        ex7.f(oe2Var2.C.a).k(ex7.x2, Long.valueOf(oe2Var2.c), Long.valueOf(oe2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof ijd;
                                oe2 oe2Var3 = oe2Var;
                                if (!z) {
                                    oe2Var3.getClass();
                                    break;
                                } else {
                                    ijd ijdVar = (ijd) tLObject2;
                                    oe2Var3.b = ijdVar.call;
                                    mk7.w1(oe2Var3.C.a).o4(ijdVar.users, false);
                                    mk7.w1(oe2Var3.C.a).h4(ijdVar.chats, false);
                                    ArrayList<u3c> arrayList = ijdVar.participants;
                                    String str = ijdVar.participants_next_offset;
                                    r3c r3cVar2 = ijdVar.call;
                                    oe2Var3.n(arrayList, true, "", str, r3cVar2.version, r3cVar2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
