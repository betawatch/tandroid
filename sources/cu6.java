// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class cu6 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ nyb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ oyb e;
    public final /* synthetic */ Runnable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Cloneable h;
    public final /* synthetic */ Serializable i;

    public /* synthetic */ cu6(hw6 hw6Var, nyb nybVar, long j, am6 am6Var, boolean z, oyb oybVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = hw6Var;
        this.b = nybVar;
        this.c = j;
        this.h = am6Var;
        this.d = z;
        this.e = oybVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Object obj = this.i;
        oyb oybVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        nyb nybVar = this.b;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                hw6 hw6Var = (hw6) obj2;
                am6 am6Var = (am6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) obj;
                oyb.a(nybVar);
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
                            cr5.T(arrayList);
                            hw6Var.n(messages_messages.messages, am6Var, messages_messages.users, messages_messages.chats, j, false);
                            hw6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                            hw6Var.X1(am6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    oyb.c(oybVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    ol.d3(runnable);
                    break;
                }
                break;
            default:
                icb icbVar = (icb) obj2;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) obj;
                int i2 = icbVar.a;
                oyb.a(nybVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        t87 t87Var = (t87) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 >= size2) {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = icb.d(t87Var);
                                icb.a(i2, j2, t87Var, tL_storyItemDeleted);
                            } else if (tL_stories_stories.stories.get(i4).id == icb.d(t87Var)) {
                                icb.a(i2, j2, t87Var, tL_stories_stories.stories.get(i4));
                            } else {
                                i4++;
                            }
                        }
                        if (z) {
                            icbVar.b.a.c(new p2b((Object) icbVar, (Object) arrayList2, (byte) 18));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        oyb.c(oybVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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
    public /* synthetic */ cu6(icb icbVar, nyb nybVar, ArrayList arrayList, long j, boolean z, oyb oybVar, int[] iArr, Runnable runnable) {
        this.g = icbVar;
        this.b = nybVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = oybVar;
        this.i = iArr;
        this.f = runnable;
    }
}
