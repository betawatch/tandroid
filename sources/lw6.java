// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lw6 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ z2c b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ a3c e;
    public final /* synthetic */ Runnable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Cloneable h;
    public final /* synthetic */ Serializable i;

    public /* synthetic */ lw6(qy6 qy6Var, z2c z2cVar, long j, uo6 uo6Var, boolean z, a3c a3cVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = qy6Var;
        this.b = z2cVar;
        this.c = j;
        this.h = uo6Var;
        this.d = z;
        this.e = a3cVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Object obj = this.i;
        a3c a3cVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        z2c z2cVar = this.b;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                qy6 qy6Var = (qy6) obj2;
                uo6 uo6Var = (uo6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) obj;
                a3c.a(z2cVar);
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
                            st5.T(arrayList);
                            qy6Var.n(messages_messages.messages, uo6Var, messages_messages.users, messages_messages.chats, j, false);
                            qy6Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                            qy6Var.X1(uo6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    a3c.c(a3cVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            default:
                ngb ngbVar = (ngb) obj2;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) obj;
                int i2 = ngbVar.a;
                a3c.a(z2cVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        bb7 bb7Var = (bb7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 >= size2) {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = ngb.d(bb7Var);
                                ngb.a(i2, j2, bb7Var, tL_storyItemDeleted);
                            } else if (tL_stories_stories.stories.get(i4).id == ngb.d(bb7Var)) {
                                ngb.a(i2, j2, bb7Var, tL_stories_stories.stories.get(i4));
                            } else {
                                i4++;
                            }
                        }
                        if (z) {
                            ngbVar.b.a.b(new teb((Object) ngbVar, (Object) arrayList2, (byte) 10));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        a3c.c(a3cVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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
    public /* synthetic */ lw6(ngb ngbVar, z2c z2cVar, ArrayList arrayList, long j, boolean z, a3c a3cVar, int[] iArr, Runnable runnable) {
        this.g = ngbVar;
        this.b = z2cVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = a3cVar;
        this.i = iArr;
        this.f = runnable;
    }
}
