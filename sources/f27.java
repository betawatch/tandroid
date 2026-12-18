// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f27 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ kbc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ lbc e;
    public final /* synthetic */ Runnable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Cloneable h;
    public final /* synthetic */ Serializable i;

    public /* synthetic */ f27(l47 l47Var, kbc kbcVar, long j, cu6 cu6Var, boolean z, lbc lbcVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = l47Var;
        this.b = kbcVar;
        this.c = j;
        this.h = cu6Var;
        this.d = z;
        this.e = lbcVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Object obj = this.i;
        lbc lbcVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        kbc kbcVar = this.b;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                l47 l47Var = (l47) obj2;
                cu6 cu6Var = (cu6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) obj;
                lbc.a(kbcVar);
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
                            py5.T(arrayList);
                            l47Var.n(messages_messages.messages, cu6Var, messages_messages.users, messages_messages.chats, j, false);
                            l47Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                            l47Var.X1(cu6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    lbc.c(lbcVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    cm.f3(runnable);
                    break;
                }
                break;
            default:
                gob gobVar = (gob) obj2;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) obj;
                int i2 = gobVar.a;
                lbc.a(kbcVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        ug7 ug7Var = (ug7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 >= size2) {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = gob.d(ug7Var);
                                gob.a(i2, j2, ug7Var, tL_storyItemDeleted);
                            } else if (tL_stories_stories.stories.get(i4).id == gob.d(ug7Var)) {
                                gob.a(i2, j2, ug7Var, tL_stories_stories.stories.get(i4));
                            } else {
                                i4++;
                            }
                        }
                        if (z) {
                            gobVar.b.a.b(new gab((Object) gobVar, (Object) arrayList2, (byte) 25));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        lbc.c(lbcVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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
    public /* synthetic */ f27(gob gobVar, kbc kbcVar, ArrayList arrayList, long j, boolean z, lbc lbcVar, int[] iArr, Runnable runnable) {
        this.g = gobVar;
        this.b = kbcVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = lbcVar;
        this.i = iArr;
        this.f = runnable;
    }
}
