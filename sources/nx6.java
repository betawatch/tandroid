// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nx6 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ r5c b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ s5c e;
    public final /* synthetic */ Runnable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Cloneable h;
    public final /* synthetic */ Serializable i;

    public /* synthetic */ nx6(uz6 uz6Var, r5c r5cVar, long j, kp6 kp6Var, boolean z, s5c s5cVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = uz6Var;
        this.b = r5cVar;
        this.c = j;
        this.h = kp6Var;
        this.d = z;
        this.e = s5cVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Object obj = this.i;
        s5c s5cVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        r5c r5cVar = this.b;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                uz6 uz6Var = (uz6) obj2;
                kp6 kp6Var = (kp6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) obj;
                s5c.a(r5cVar);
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
                            fu5.T(arrayList);
                            uz6Var.o(messages_messages.messages, kp6Var, messages_messages.users, messages_messages.chats, j, false);
                            uz6Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                            uz6Var.Y1(kp6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    s5c.c(s5cVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    bm.g3(runnable);
                    break;
                }
                break;
            default:
                jib jibVar = (jib) obj2;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) obj;
                int i2 = jibVar.a;
                s5c.a(r5cVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        fc7 fc7Var = (fc7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 >= size2) {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = jib.d(fc7Var);
                                jib.a(i2, j2, fc7Var, tL_storyItemDeleted);
                            } else if (tL_stories_stories.stories.get(i4).id == jib.d(fc7Var)) {
                                jib.a(i2, j2, fc7Var, tL_stories_stories.stories.get(i4));
                            } else {
                                i4++;
                            }
                        }
                        if (z) {
                            jibVar.b.a.b(new c7b((Object) jibVar, (Object) arrayList2, (byte) 20));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        s5c.c(s5cVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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
    public /* synthetic */ nx6(jib jibVar, r5c r5cVar, ArrayList arrayList, long j, boolean z, s5c s5cVar, int[] iArr, Runnable runnable) {
        this.g = jibVar;
        this.b = r5cVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = s5cVar;
        this.i = iArr;
        this.f = runnable;
    }
}
