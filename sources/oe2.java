// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class oe2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te2 b;

    public /* synthetic */ oe2(te2 te2Var, byte b) {
        this.a = b;
        this.b = te2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final te2 te2Var = this.b;
        switch (b) {
            case 0:
                am.f3(new Runnable() { // from class: pe2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                te2 te2Var2 = te2Var;
                                te2Var2.N = elapsedRealtime;
                                te2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    li7.s1(te2Var2.C.a).k4(groupparticipants.users, false);
                                    li7.s1(te2Var2.C.a).d4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = te2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (o21.a) {
                                            j10.q(te2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        ru7.f(te2Var2.C.a).k(ru7.x2, Long.valueOf(te2Var2.c), Long.valueOf(te2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                te2 te2Var3 = te2Var;
                                if (!z) {
                                    te2Var3.getClass();
                                    break;
                                } else {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    te2Var3.b = groupcall.call;
                                    li7.s1(te2Var3.C.a).k4(groupcall.users, false);
                                    li7.s1(te2Var3.C.a).d4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    te2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                te2Var.getClass();
                if (tLObject != null) {
                    li7.s1(te2Var.C.a).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 2:
                te2Var.getClass();
                if (tLObject != null) {
                    li7.s1(te2Var.C.a).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                te2Var.getClass();
                final byte b3 = 1;
                am.f3(new Runnable() { // from class: pe2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                te2 te2Var2 = te2Var;
                                te2Var2.N = elapsedRealtime;
                                te2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    li7.s1(te2Var2.C.a).k4(groupparticipants.users, false);
                                    li7.s1(te2Var2.C.a).d4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = te2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (o21.a) {
                                            j10.q(te2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        ru7.f(te2Var2.C.a).k(ru7.x2, Long.valueOf(te2Var2.c), Long.valueOf(te2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                te2 te2Var3 = te2Var;
                                if (!z) {
                                    te2Var3.getClass();
                                    break;
                                } else {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    te2Var3.b = groupcall.call;
                                    li7.s1(te2Var3.C.a).k4(groupcall.users, false);
                                    li7.s1(te2Var3.C.a).d4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    te2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
