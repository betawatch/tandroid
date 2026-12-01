// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class it6 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ uxb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ vxb e;
    public final /* synthetic */ Runnable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Cloneable h;
    public final /* synthetic */ Serializable i;

    public /* synthetic */ it6(nv6 nv6Var, uxb uxbVar, long j, fl6 fl6Var, boolean z, vxb vxbVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = nv6Var;
        this.b = uxbVar;
        this.c = j;
        this.h = fl6Var;
        this.d = z;
        this.e = vxbVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Object obj = this.i;
        vxb vxbVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        uxb uxbVar = this.b;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                nv6 nv6Var = (nv6) obj2;
                fl6 fl6Var = (fl6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) obj;
                vxb.a(uxbVar);
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    int i = 0;
                    while (true) {
                        int size = messages_messages.messages.size();
                        ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
                        long j = this.c;
                        if (i < size) {
                            TLRPC.Message message = arrayList.get(i);
                            if (message.dialog_id == 0) {
                                message.dialog_id = j;
                            }
                            i++;
                        } else {
                            hq5.S(arrayList);
                            nv6Var.n(messages_messages.messages, fl6Var, messages_messages.users, messages_messages.chats, j, false);
                            nv6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                            nv6Var.X1(fl6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    vxb.c(vxbVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    gl.d3(runnable);
                    break;
                }
                break;
            default:
                qbb qbbVar = (qbb) obj2;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) obj;
                int i2 = qbbVar.a;
                vxb.a(uxbVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        z77 z77Var = (z77) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 >= size2) {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = qbb.d(z77Var);
                                qbb.a(i2, j2, z77Var, tL_storyItemDeleted);
                            } else if (tL_stories_stories.stories.get(i4).id == qbb.d(z77Var)) {
                                qbb.a(i2, j2, z77Var, tL_stories_stories.stories.get(i4));
                            } else {
                                i4++;
                            }
                        }
                        if (z) {
                            qbbVar.b.a.c(new w1b((Object) qbbVar, (Object) arrayList2, (byte) 18));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        vxb.c(vxbVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
                    }
                }
                int i5 = iArr[c] - 1;
                iArr[c] = i5;
                if (i5 == 0) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ it6(qbb qbbVar, uxb uxbVar, ArrayList arrayList, long j, boolean z, vxb vxbVar, int[] iArr, Runnable runnable) {
        this.g = qbbVar;
        this.b = uxbVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = vxbVar;
        this.i = iArr;
        this.f = runnable;
    }
}
