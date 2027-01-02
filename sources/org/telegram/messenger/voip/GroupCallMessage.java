package org.telegram.messenger.voip;

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class GroupCallMessage {
    private static final int FLAG_IS_OUT = 1;
    private static final int FLAG_SEND_CONFIRMED = 8;
    private static final int FLAG_SEND_DELAYED = 2;
    private static final int FLAG_SEND_ERROR = 4;
    public final int currentAccount;
    private int flags;
    public final long fromId;
    private final ArrayList<Runnable> listeners = new ArrayList<>();
    public final h1d message;
    public final long randomId;
    public final long reactionAnimatedEmojiId;
    public final a69 visibleReaction;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GroupCallMessage(int i, long j, long j2, h1d h1dVar) {
        long j3;
        tfb tfbVar;
        a69 b;
        this.currentAccount = i;
        this.fromId = j;
        this.randomId = j2;
        this.message = h1dVar;
        ArrayList<wcc> arrayList = h1dVar.entities;
        if (arrayList != null && arrayList.size() == 1) {
            wcc wccVar = h1dVar.entities.get(0);
            if (wccVar instanceof fdc) {
                j3 = ((fdc) wccVar).document_id;
                if (j3 == 0) {
                    b = new a69();
                    b.g = j3;
                    b.h = j3;
                } else {
                    ArrayList<wcc> arrayList2 = h1dVar.entities;
                    b = ((arrayList2 == null || arrayList2.isEmpty()) && (tfbVar = (tfb) ut6.e0(i).r.get(h1dVar.text)) != null) ? a69.b(tfbVar) : null;
                }
                this.reactionAnimatedEmojiId = j3;
                this.visibleReaction = b;
            }
        }
        j3 = 0;
        if (j3 == 0) {
        }
        this.reactionAnimatedEmojiId = j3;
        this.visibleReaction = b;
    }

    public boolean isOut() {
        return h3h.a(this.flags, 1);
    }

    public boolean isSendConfirmed() {
        return h3h.a(this.flags, 8);
    }

    public boolean isSendDelayed() {
        return h3h.a(this.flags, 2);
    }

    public boolean isSendError() {
        return h3h.a(this.flags, 4);
    }

    public void notifyStateUpdate() {
        ArrayList<Runnable> arrayList = this.listeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Runnable runnable = arrayList.get(i);
            i++;
            runnable.run();
        }
    }

    public void setIsOut(boolean z) {
        this.flags = h3h.b(this.flags, 1, z);
    }

    public void setIsSendConfirmed(boolean z) {
        this.flags = h3h.b(this.flags, 8, z);
    }

    public void setIsSendDelayed(boolean z) {
        this.flags = h3h.b(this.flags, 2, z);
    }

    public void setIsSendError(boolean z) {
        this.flags = h3h.b(this.flags, 4, z);
    }

    public void subscribeToStateUpdates(Runnable runnable) {
        this.listeners.add(runnable);
    }

    public void unsubscribeFromStateUpdates(Runnable runnable) {
        this.listeners.remove(runnable);
    }
}
