// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class nw6 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ b3c b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ c3c e;
    public final /* synthetic */ Runnable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Cloneable h;
    public final /* synthetic */ Serializable i;

    public /* synthetic */ nw6(sy6 sy6Var, b3c b3cVar, long j, wo6 wo6Var, boolean z, c3c c3cVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = sy6Var;
        this.b = b3cVar;
        this.c = j;
        this.h = wo6Var;
        this.d = z;
        this.e = c3cVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Object obj = this.i;
        c3c c3cVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        b3c b3cVar = this.b;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                sy6 sy6Var = (sy6) obj2;
                wo6 wo6Var = (wo6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) obj;
                c3c.a(b3cVar);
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
                            ut5.T(arrayList);
                            sy6Var.n(messages_messages.messages, wo6Var, messages_messages.users, messages_messages.chats, j, false);
                            sy6Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                            sy6Var.X1(wo6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    c3c.c(c3cVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            default:
                pgb pgbVar = (pgb) obj2;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) obj;
                int i2 = pgbVar.a;
                c3c.a(b3cVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        db7 db7Var = (db7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 >= size2) {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = pgb.d(db7Var);
                                pgb.a(i2, j2, db7Var, tL_storyItemDeleted);
                            } else if (tL_stories_stories.stories.get(i4).id == pgb.d(db7Var)) {
                                pgb.a(i2, j2, db7Var, tL_stories_stories.stories.get(i4));
                            } else {
                                i4++;
                            }
                        }
                        if (z) {
                            pgbVar.b.a.b(new veb((Object) pgbVar, (Object) arrayList2, (byte) 10));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        c3c.c(c3cVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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
    public /* synthetic */ nw6(pgb pgbVar, b3c b3cVar, ArrayList arrayList, long j, boolean z, c3c c3cVar, int[] iArr, Runnable runnable) {
        this.g = pgbVar;
        this.b = b3cVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = c3cVar;
        this.i = iArr;
        this.f = runnable;
    }
}
