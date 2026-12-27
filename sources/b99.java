// default package

import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b99 {
    public final int a;
    public boolean b;
    public boolean c;
    public int e;
    public long f;
    public int g;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public b99(int i) {
        this.a = i;
    }

    public final void a() {
        int i = 0;
        this.b = false;
        this.c = true;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        arrayList.clear();
    }

    public final void b(TLRPC.UserFull userFull) {
        ArrayList arrayList = this.d;
        if (userFull == null || (userFull.flags2 & 64) == 0) {
            this.e++;
            this.c = true;
            arrayList.clear();
            a();
            return;
        }
        long j = userFull.personal_channel_id;
        int i = userFull.personal_channel_message;
        if (this.c || this.b) {
            if (this.f == j && this.g == i) {
                return;
            }
            this.c = false;
            arrayList.clear();
        }
        int i2 = this.e + 1;
        this.e = i2;
        this.b = true;
        this.f = j;
        this.g = i;
        int i3 = this.a;
        long e = aee.h(i3).e();
        ms7 b0 = ms7.b0(i3);
        b0.a.b(new wm7(this, i, b0, j, e, i2));
    }

    public final /* synthetic */ void c(TLObject tLObject, ms7 ms7Var, long j, int i, ArrayList arrayList) {
        if (!(tLObject instanceof TLRPC.messages_Messages)) {
            if (i != this.e) {
                return;
            }
            a();
            return;
        }
        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
        int i2 = this.a;
        wp7.w1(i2).q4(messages_messages.users, false);
        wp7.w1(i2).j4(messages_messages.chats, false);
        ms7Var.r1(messages_messages.users, messages_messages.chats, true, true);
        ms7Var.m1(3, 0, 0, -j, 0L, messages_messages, false);
        if (i != this.e || messages_messages.messages.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new ho((byte) 10)));
        TLRPC.Message message = (TLRPC.Message) w50.g(1, messages_messages.messages);
        long j2 = message.grouped_id;
        if (j2 != 0) {
            ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.Message message2 = arrayList3.get(i3);
                i3++;
                TLRPC.Message message3 = message2;
                if (message3.grouped_id == j2) {
                    arrayList2.add(new hh7(i2, message3, false, true));
                }
            }
        } else {
            arrayList2.add(new hh7(i2, message, false, true));
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        a();
    }

    public final /* synthetic */ void d(int i, int i2, long j, ms7 ms7Var, ArrayList arrayList) {
        if (i != this.e) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        int i3 = this.a;
        if (!isEmpty) {
            ArrayList arrayList2 = this.d;
            arrayList2.clear();
            Collections.sort(arrayList, Comparator$-CC.comparingInt(new ho((byte) 9)));
            TLRPC.Message message = (TLRPC.Message) arrayList.get(arrayList.size() - 1);
            long j2 = message.grouped_id;
            if (j2 != 0) {
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    TLRPC.Message message2 = (TLRPC.Message) obj;
                    if (message2.grouped_id == j2) {
                        arrayList2.add(new hh7(i3, message2, false, true));
                    }
                }
            } else {
                arrayList2.add(new hh7(i3, message, false, true));
            }
            if (!arrayList2.isEmpty()) {
                a();
                return;
            }
        }
        mxc mxcVar = new mxc();
        mxcVar.channel = wp7.w1(i3).j1(j);
        for (int i5 = 10; i5 >= 0; i5--) {
            int i6 = i2 - i5;
            if (i6 >= 0) {
                mxcVar.id.add(wp7.l1(i6));
            }
        }
        ConnectionsManager.getInstance(i3).sendRequest(mxcVar, new mo7(this, ms7Var, j, i, arrayList));
    }
}
