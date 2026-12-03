// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class he2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me2 b;

    public /* synthetic */ he2(me2 me2Var, byte b) {
        this.a = b;
        this.b = me2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final me2 me2Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() { // from class: ie2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                me2 me2Var2 = me2Var;
                                me2Var2.N = elapsedRealtime;
                                me2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    ah7.s1(me2Var2.C.a).k4(groupparticipants.users, false);
                                    ah7.s1(me2Var2.C.a).d4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = me2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (e21.a) {
                                            a10.q(me2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        es7.f(me2Var2.C.a).k(es7.v2, Long.valueOf(me2Var2.c), Long.valueOf(me2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                me2 me2Var3 = me2Var;
                                if (!z) {
                                    me2Var3.getClass();
                                    break;
                                } else {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    me2Var3.b = groupcall.call;
                                    ah7.s1(me2Var3.C.a).k4(groupcall.users, false);
                                    ah7.s1(me2Var3.C.a).d4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    me2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                me2Var.getClass();
                if (tLObject != null) {
                    ah7.s1(me2Var.C.a).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 2:
                me2Var.getClass();
                if (tLObject != null) {
                    ah7.s1(me2Var.C.a).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                me2Var.getClass();
                final byte b3 = 1;
                pl.e3(new Runnable() { // from class: ie2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                me2 me2Var2 = me2Var;
                                me2Var2.N = elapsedRealtime;
                                me2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    ah7.s1(me2Var2.C.a).k4(groupparticipants.users, false);
                                    ah7.s1(me2Var2.C.a).d4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = me2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (e21.a) {
                                            a10.q(me2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        es7.f(me2Var2.C.a).k(es7.v2, Long.valueOf(me2Var2.c), Long.valueOf(me2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                me2 me2Var3 = me2Var;
                                if (!z) {
                                    me2Var3.getClass();
                                    break;
                                } else {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    me2Var3.b = groupcall.call;
                                    ah7.s1(me2Var3.C.a).k4(groupcall.users, false);
                                    ah7.s1(me2Var3.C.a).d4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    me2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
