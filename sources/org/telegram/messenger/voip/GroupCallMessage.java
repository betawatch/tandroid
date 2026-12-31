package org.telegram.messenger.voip;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
    public final TLRPC.TL_textWithEntities message;
    public final long randomId;
    public final long reactionAnimatedEmojiId;
    public final p99 visibleReaction;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GroupCallMessage(int i, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        long j3;
        blb blbVar;
        p99 b;
        this.currentAccount = i;
        this.fromId = j;
        this.randomId = j2;
        this.message = tL_textWithEntities;
        ArrayList<fec> arrayList = tL_textWithEntities.entities;
        if (arrayList != null && arrayList.size() == 1) {
            fec fecVar = tL_textWithEntities.entities.get(0);
            if (fecVar instanceof nec) {
                j3 = ((nec) fecVar).document_id;
                if (j3 == 0) {
                    b = new p99();
                    b.g = j3;
                    b.h = j3;
                } else {
                    ArrayList<fec> arrayList2 = tL_textWithEntities.entities;
                    b = ((arrayList2 == null || arrayList2.isEmpty()) && (blbVar = (blb) cw6.e0(i).r.get(tL_textWithEntities.text)) != null) ? p99.b(blbVar) : null;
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
        return o3h.a(this.flags, 1);
    }

    public boolean isSendConfirmed() {
        return o3h.a(this.flags, 8);
    }

    public boolean isSendDelayed() {
        return o3h.a(this.flags, 2);
    }

    public boolean isSendError() {
        return o3h.a(this.flags, 4);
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
        this.flags = o3h.b(this.flags, 1, z);
    }

    public void setIsSendConfirmed(boolean z) {
        this.flags = o3h.b(this.flags, 8, z);
    }

    public void setIsSendDelayed(boolean z) {
        this.flags = o3h.b(this.flags, 2, z);
    }

    public void setIsSendError(boolean z) {
        this.flags = o3h.b(this.flags, 4, z);
    }

    public void subscribeToStateUpdates(Runnable runnable) {
        this.listeners.add(runnable);
    }

    public void unsubscribeFromStateUpdates(Runnable runnable) {
        this.listeners.remove(runnable);
    }
}
