// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u27 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ gvd b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ hvd e;
    public final /* synthetic */ Runnable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Cloneable h;
    public final /* synthetic */ Serializable i;

    public /* synthetic */ u27(c57 c57Var, gvd gvdVar, long j, dv6 dv6Var, boolean z, hvd hvdVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = c57Var;
        this.b = gvdVar;
        this.c = j;
        this.h = dv6Var;
        this.d = z;
        this.e = hvdVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Object obj = this.i;
        hvd hvdVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        gvd gvdVar = this.b;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                c57 c57Var = (c57) obj2;
                dv6 dv6Var = (dv6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) obj;
                hvd.a(gvdVar);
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
                            lz5.T(arrayList);
                            c57Var.o(messages_messages.messages, dv6Var, messages_messages.users, messages_messages.chats, j, false);
                            c57Var.getMessagesStorage().r1(messages_messages.users, messages_messages.chats, true, true);
                            c57Var.Y1(dv6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    hvd.c(hvdVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    an.h3(runnable);
                    break;
                }
                break;
            default:
                zob zobVar = (zob) obj2;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) obj;
                int i2 = zobVar.a;
                hvd.a(gvdVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hh7 hh7Var = (hh7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 >= size2) {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = zob.d(hh7Var);
                                zob.a(i2, j2, hh7Var, tL_storyItemDeleted);
                            } else if (tL_stories_stories.stories.get(i4).id == zob.d(hh7Var)) {
                                zob.a(i2, j2, hh7Var, tL_stories_stories.stories.get(i4));
                            } else {
                                i4++;
                            }
                        }
                        if (z) {
                            zobVar.b.a.b(new uab((Object) zobVar, (Object) arrayList2, (byte) 28));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        hvd.c(hvdVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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
    public /* synthetic */ u27(zob zobVar, gvd gvdVar, ArrayList arrayList, long j, boolean z, hvd hvdVar, int[] iArr, Runnable runnable) {
        this.g = zobVar;
        this.b = gvdVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = hvdVar;
        this.i = iArr;
        this.f = runnable;
    }
}
