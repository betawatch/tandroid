// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p37 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ pdc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ qdc e;
    public final /* synthetic */ Runnable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Cloneable h;
    public final /* synthetic */ Serializable i;

    public /* synthetic */ p37(x57 x57Var, pdc pdcVar, long j, mv6 mv6Var, boolean z, qdc qdcVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = x57Var;
        this.b = pdcVar;
        this.c = j;
        this.h = mv6Var;
        this.d = z;
        this.e = qdcVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Object obj = this.i;
        qdc qdcVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        pdc pdcVar = this.b;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                x57 x57Var = (x57) obj2;
                mv6 mv6Var = (mv6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) obj;
                qdc.a(pdcVar);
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
                            wz5.T(arrayList);
                            x57Var.o(messages_messages.messages, mv6Var, messages_messages.users, messages_messages.chats, j, false);
                            x57Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                            x57Var.Y1(mv6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    qdc.c(qdcVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    cn.g3(runnable);
                    break;
                }
                break;
            default:
                fqb fqbVar = (fqb) obj2;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) obj;
                int i2 = fqbVar.a;
                qdc.a(pdcVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        fi7 fi7Var = (fi7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 >= size2) {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = fqb.d(fi7Var);
                                fqb.a(i2, j2, fi7Var, tL_storyItemDeleted);
                            } else if (tL_stories_stories.stories.get(i4).id == fqb.d(fi7Var)) {
                                fqb.a(i2, j2, fi7Var, tL_stories_stories.stories.get(i4));
                            } else {
                                i4++;
                            }
                        }
                        if (z) {
                            fqbVar.b.a.b(new rpb(fqbVar, arrayList2, (byte) 4));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        qdc.c(qdcVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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
    public /* synthetic */ p37(fqb fqbVar, pdc pdcVar, ArrayList arrayList, long j, boolean z, qdc qdcVar, int[] iArr, Runnable runnable) {
        this.g = fqbVar;
        this.b = pdcVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = qdcVar;
        this.i = iArr;
        this.f = runnable;
    }
}
