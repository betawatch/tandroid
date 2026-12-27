// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qg2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg2 b;

    public /* synthetic */ qg2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() { // from class: rg2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                vg2 vg2Var2 = vg2Var;
                                vg2Var2.N = elapsedRealtime;
                                vg2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    wp7.w1(vg2Var2.C.a).q4(groupparticipants.users, false);
                                    wp7.w1(vg2Var2.C.a).j4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = vg2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (z31.a) {
                                            w50.q(vg2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        q28.f(vg2Var2.C.a).k(q28.x2, Long.valueOf(vg2Var2.c), Long.valueOf(vg2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                vg2 vg2Var3 = vg2Var;
                                if (!z) {
                                    vg2Var3.getClass();
                                    break;
                                } else {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    vg2Var3.b = groupcall.call;
                                    wp7.w1(vg2Var3.C.a).q4(groupcall.users, false);
                                    wp7.w1(vg2Var3.C.a).j4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    vg2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                vg2Var.getClass();
                if (tLObject != null) {
                    wp7.w1(vg2Var.C.a).f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 2:
                vg2Var.getClass();
                if (tLObject != null) {
                    wp7.w1(vg2Var.C.a).f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                vg2Var.getClass();
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: rg2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                vg2 vg2Var2 = vg2Var;
                                vg2Var2.N = elapsedRealtime;
                                vg2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    wp7.w1(vg2Var2.C.a).q4(groupparticipants.users, false);
                                    wp7.w1(vg2Var2.C.a).j4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = vg2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (z31.a) {
                                            w50.q(vg2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        q28.f(vg2Var2.C.a).k(q28.x2, Long.valueOf(vg2Var2.c), Long.valueOf(vg2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                vg2 vg2Var3 = vg2Var;
                                if (!z) {
                                    vg2Var3.getClass();
                                    break;
                                } else {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    vg2Var3.b = groupcall.call;
                                    wp7.w1(vg2Var3.C.a).q4(groupcall.users, false);
                                    wp7.w1(vg2Var3.C.a).j4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    vg2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
