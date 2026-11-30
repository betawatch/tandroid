// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ls6 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ mwb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ nwb e;
    public final /* synthetic */ Runnable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Cloneable h;
    public final /* synthetic */ Serializable i;

    public /* synthetic */ ls6(qu6 qu6Var, mwb mwbVar, long j, ik6 ik6Var, boolean z, nwb nwbVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = qu6Var;
        this.b = mwbVar;
        this.c = j;
        this.h = ik6Var;
        this.d = z;
        this.e = nwbVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Object obj = this.i;
        nwb nwbVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        mwb mwbVar = this.b;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                qu6 qu6Var = (qu6) obj2;
                ik6 ik6Var = (ik6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) obj;
                nwb.a(mwbVar);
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
                            lp5.S(arrayList);
                            qu6Var.n(messages_messages.messages, ik6Var, messages_messages.users, messages_messages.chats, j, false);
                            qu6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                            qu6Var.X1(ik6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    nwb.c(nwbVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    hl.d3(runnable);
                    break;
                }
                break;
            default:
                kab kabVar = (kab) obj2;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) obj;
                int i2 = kabVar.a;
                nwb.a(mwbVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        a77 a77Var = (a77) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 >= size2) {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = kab.d(a77Var);
                                kab.a(i2, j2, a77Var, tL_storyItemDeleted);
                            } else if (tL_stories_stories.stories.get(i4).id == kab.d(a77Var)) {
                                kab.a(i2, j2, a77Var, tL_stories_stories.stories.get(i4));
                            } else {
                                i4++;
                            }
                        }
                        if (z) {
                            kabVar.b.a.c(new u0b(kabVar, arrayList2, (byte) 17));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        nwb.c(nwbVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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
    public /* synthetic */ ls6(kab kabVar, mwb mwbVar, ArrayList arrayList, long j, boolean z, nwb nwbVar, int[] iArr, Runnable runnable) {
        this.g = kabVar;
        this.b = mwbVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = nwbVar;
        this.i = iArr;
        this.f = runnable;
    }
}
