// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ge2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le2 b;

    public /* synthetic */ ge2(le2 le2Var, byte b) {
        this.a = b;
        this.b = le2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final le2 le2Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() { // from class: he2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                le2 le2Var2 = le2Var;
                                le2Var2.N = elapsedRealtime;
                                le2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    zg7.s1(le2Var2.C.a).i4(groupparticipants.users, false);
                                    zg7.s1(le2Var2.C.a).b4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = le2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (d21.a) {
                                            z00.q(le2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        es7.f(le2Var2.C.a).k(es7.v2, Long.valueOf(le2Var2.c), Long.valueOf(le2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                le2 le2Var3 = le2Var;
                                if (!z) {
                                    le2Var3.getClass();
                                    break;
                                } else {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    le2Var3.b = groupcall.call;
                                    zg7.s1(le2Var3.C.a).i4(groupcall.users, false);
                                    zg7.s1(le2Var3.C.a).b4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    le2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                le2Var.getClass();
                if (tLObject != null) {
                    zg7.s1(le2Var.C.a).X3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 2:
                le2Var.getClass();
                if (tLObject != null) {
                    zg7.s1(le2Var.C.a).X3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                le2Var.getClass();
                final byte b3 = 1;
                ol.d3(new Runnable() { // from class: he2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                le2 le2Var2 = le2Var;
                                le2Var2.N = elapsedRealtime;
                                le2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    zg7.s1(le2Var2.C.a).i4(groupparticipants.users, false);
                                    zg7.s1(le2Var2.C.a).b4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = le2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (d21.a) {
                                            z00.q(le2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        es7.f(le2Var2.C.a).k(es7.v2, Long.valueOf(le2Var2.c), Long.valueOf(le2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                le2 le2Var3 = le2Var;
                                if (!z) {
                                    le2Var3.getClass();
                                    break;
                                } else {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    le2Var3.b = groupcall.call;
                                    zg7.s1(le2Var3.C.a).i4(groupcall.users, false);
                                    zg7.s1(le2Var3.C.a).b4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    le2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
