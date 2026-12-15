// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ue2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze2 b;

    public /* synthetic */ ue2(ze2 ze2Var, byte b) {
        this.a = b;
        this.b = ze2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final ze2 ze2Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: ve2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                ze2 ze2Var2 = ze2Var;
                                ze2Var2.N = elapsedRealtime;
                                ze2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    mj7.s1(ze2Var2.C.a).k4(groupparticipants.users, false);
                                    mj7.s1(ze2Var2.C.a).d4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = ze2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (o21.a) {
                                            o40.q(ze2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        sv7.f(ze2Var2.C.a).k(sv7.x2, Long.valueOf(ze2Var2.c), Long.valueOf(ze2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                ze2 ze2Var3 = ze2Var;
                                if (!z) {
                                    ze2Var3.getClass();
                                    break;
                                } else {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    ze2Var3.b = groupcall.call;
                                    mj7.s1(ze2Var3.C.a).k4(groupcall.users, false);
                                    mj7.s1(ze2Var3.C.a).d4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    ze2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                ze2Var.getClass();
                if (tLObject != null) {
                    mj7.s1(ze2Var.C.a).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 2:
                ze2Var.getClass();
                if (tLObject != null) {
                    mj7.s1(ze2Var.C.a).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                ze2Var.getClass();
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: ve2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                ze2 ze2Var2 = ze2Var;
                                ze2Var2.N = elapsedRealtime;
                                ze2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    mj7.s1(ze2Var2.C.a).k4(groupparticipants.users, false);
                                    mj7.s1(ze2Var2.C.a).d4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = ze2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (o21.a) {
                                            o40.q(ze2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        sv7.f(ze2Var2.C.a).k(sv7.x2, Long.valueOf(ze2Var2.c), Long.valueOf(ze2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                ze2 ze2Var3 = ze2Var;
                                if (!z) {
                                    ze2Var3.getClass();
                                    break;
                                } else {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    ze2Var3.b = groupcall.call;
                                    mj7.s1(ze2Var3.C.a).k4(groupcall.users, false);
                                    mj7.s1(ze2Var3.C.a).d4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    ze2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
