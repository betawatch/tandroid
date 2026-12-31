package org.telegram.messenger.voip;

import android.util.LongSparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class GroupCallMessagesController extends jh0 {
    private static volatile GroupCallMessagesController[] Instance = new GroupCallMessagesController[4];
    private final LongSparseArray<MessagesList> callMessagesList;
    private final LongSparseArray<List<CallMessageListener>> callMessagesListeners;
    private final Set<String> sentMessageIds;

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public interface CallMessageListener {
        void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage);

        void onPopGroupCallMessage();
    }

    private GroupCallMessagesController(int i) {
        super(i);
        this.callMessagesListeners = new LongSparseArray<>();
        this.callMessagesList = new LongSparseArray<>();
        this.sentMessageIds = ConcurrentHashMap.newKeySet();
    }

    public static GroupCallMessagesController getInstance(int i) {
        GroupCallMessagesController groupCallMessagesController;
        GroupCallMessagesController groupCallMessagesController2 = Instance[i];
        if (groupCallMessagesController2 != null) {
            return groupCallMessagesController2;
        }
        synchronized (GroupCallMessagesController.class) {
            groupCallMessagesController = Instance[i];
            if (groupCallMessagesController == null) {
                GroupCallMessagesController[] groupCallMessagesControllerArr = Instance;
                GroupCallMessagesController groupCallMessagesController3 = new GroupCallMessagesController(i);
                groupCallMessagesControllerArr[i] = groupCallMessagesController3;
                groupCallMessagesController = groupCallMessagesController3;
            }
        }
        return groupCallMessagesController;
    }

    private byte[] groupCallMessageDecrypt(long j, long j2, byte[] bArr) {
        ConferenceCall conferenceCall;
        tyb tybVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.getAccount() != this.currentAccount || (conferenceCall = sharedInstance.conference) == null || (tybVar = conferenceCall.groupCall) == null || tybVar.id != j) {
            return null;
        }
        long callId = conferenceCall.getCallId();
        if (callId == -1) {
            return null;
        }
        return groupCallMessageDecryptImpl(callId, j2, bArr);
    }

    private static native byte[] groupCallMessageDecryptImpl(long j, long j2, byte[] bArr);

    private static native byte[] groupCallMessageEncryptImpl(long j, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$processUpdate$3(long j, long j2, byte[] bArr) {
        long j3;
        long j4;
        GroupCallMessagesController groupCallMessagesController;
        TLRPC.TL_groupCallMessage_layer216 tL_groupCallMessage_layer216;
        byte[] groupCallMessageDecrypt;
        try {
            groupCallMessageDecrypt = groupCallMessageDecrypt(j, j2, bArr);
            j3 = j2;
            j4 = j;
            groupCallMessagesController = this;
        } catch (Exception | StackOverflowError e) {
            e = e;
            j3 = j2;
            j4 = j;
            groupCallMessagesController = this;
        }
        if (groupCallMessageDecrypt != null) {
            try {
            } catch (Exception e2) {
                e = e2;
                qe4.g(e, true);
                tL_groupCallMessage_layer216 = null;
                if (tL_groupCallMessage_layer216 == null) {
                }
            } catch (StackOverflowError e3) {
                e = e3;
                qe4.g(e, true);
                tL_groupCallMessage_layer216 = null;
                if (tL_groupCallMessage_layer216 == null) {
                }
            }
            if (groupCallMessageDecrypt.length <= 8192) {
                tL_groupCallMessage_layer216 = TLRPC.TL_groupCallMessage_layer216.TLJsonDeserialize(new TLJsonParser(new JSONObject(new String(groupCallMessageDecrypt))));
                if (tL_groupCallMessage_layer216 == null) {
                    pm.h3(new ge5(groupCallMessagesController, j4, new GroupCallMessage(groupCallMessagesController.currentAccount, j3, tL_groupCallMessage_layer216.random_id, tL_groupCallMessage_layer216.message), (byte) 0));
                    return;
                }
                TLRPC.TL_groupCallMessage_layer216 tL_groupCallMessage_layer2162 = new TLRPC.TL_groupCallMessage_layer216();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_groupCallMessage_layer2162.message = tL_textWithEntities;
                tL_textWithEntities.text = rf6.M0(2131749133, null);
                pm.h3(new ge5(groupCallMessagesController, j4, new GroupCallMessage(groupCallMessagesController.currentAccount, j3, 0L, tL_groupCallMessage_layer2162.message), (byte) 1));
                return;
            }
        }
        tL_groupCallMessage_layer216 = null;
        if (tL_groupCallMessage_layer216 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendCallMessage$4(GroupCallMessage groupCallMessage) {
        groupCallMessage.setIsSendDelayed(true);
        groupCallMessage.notifyStateUpdate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendCallMessage$5(String str) {
        this.sentMessageIds.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendCallMessage$6(Runnable runnable, GroupCallMessage groupCallMessage, long j, long j2, TLObject tLObject, jxb jxbVar) {
        m4d m4dVar;
        c2c c2cVar;
        vyb vybVar;
        pm.r(runnable);
        byte b = 0;
        groupCallMessage.setIsSendDelayed(false);
        if (loa.d(flb.b, tLObject)) {
            groupCallMessage.setIsSendConfirmed(true);
        } else if (loa.d(flb.a, tLObject)) {
            groupCallMessage.setIsSendError(true);
        } else if (tLObject instanceof g8d) {
            groupCallMessage.setIsSendConfirmed(true);
            g8d g8dVar = (g8d) tLObject;
            ArrayList arrayList = new ArrayList(g8dVar.updates);
            a2d a2dVar = g8dVar.update;
            if (a2dVar != null) {
                arrayList.add(a2dVar);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a2d a2dVar2 = (a2d) obj;
                if ((a2dVar2 instanceof m4d) && (c2cVar = (m4dVar = (m4d) a2dVar2).call) != null && c2cVar.id == j && (vybVar = m4dVar.message) != null && nth.n(vybVar.from_id) == j2) {
                    String str = j + "_" + m4dVar.message.id;
                    if (this.sentMessageIds.add(str)) {
                        pm.i3(new b85(this, str, (byte) 5), 60000L);
                    }
                }
            }
            getMessagesController().d4(g8dVar, false);
        }
        pm.h3(new ee5(groupCallMessage, b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: popMessageFromList, reason: merged with bridge method [inline-methods] */
    public void lambda$pushMessageToList$7(long j) {
        MessagesList messagesList = this.callMessagesList.get(j);
        if (messagesList != null) {
            messagesList.pop();
            if (messagesList.isEmpty()) {
                this.callMessagesList.remove(j);
            }
            List<CallMessageListener> list = this.callMessagesListeners.get(j);
            if (list != null) {
                Iterator<CallMessageListener> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onPopGroupCallMessage();
                }
            }
            List<CallMessageListener> list2 = this.callMessagesListeners.get(0L);
            if (list2 != null) {
                Iterator<CallMessageListener> it2 = list2.iterator();
                while (it2.hasNext()) {
                    it2.next().onPopGroupCallMessage();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pushMessageToList, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$processUpdate$2(long j, GroupCallMessage groupCallMessage) {
        MessagesList messagesList = this.callMessagesList.get(j);
        if (messagesList == null) {
            messagesList = new MessagesList(0);
            this.callMessagesList.put(j, messagesList);
        }
        if (messagesList.push(groupCallMessage)) {
            List<CallMessageListener> list = this.callMessagesListeners.get(j);
            if (list != null) {
                Iterator<CallMessageListener> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onNewGroupCallMessage(j, groupCallMessage);
                }
            }
            List<CallMessageListener> list2 = this.callMessagesListeners.get(0L);
            if (list2 != null) {
                Iterator<CallMessageListener> it2 = list2.iterator();
                while (it2.hasNext()) {
                    it2.next().onNewGroupCallMessage(j, groupCallMessage);
                }
            }
            pm.i3(new uu((Object) this, j, (byte) 17), getAppGlobalConfig().J.g(TimeUnit.MILLISECONDS));
        }
    }

    public List<GroupCallMessage> getCallMessages(long j) {
        MessagesList messagesList = this.callMessagesList.get(j);
        return messagesList != null ? new ArrayList(messagesList.messages) : new ArrayList();
    }

    public void processUpdate(m4d m4dVar) {
        long j = m4dVar.call.id;
        long n = nth.n(m4dVar.message.from_id);
        long j2 = m4dVar.message.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if ((sharedInstance != null && sharedInstance.getAccount() == this.currentAccount && sharedInstance.isConference()) || getUserConfig().n == n) {
            return;
        }
        if (this.sentMessageIds.contains(j + "_" + j2)) {
            return;
        }
        pm.h3(new ge5(this, j, new GroupCallMessage(this.currentAccount, n, j2, m4dVar.message.message), (byte) 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean sendCallMessage(long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, c2c c2cVar) {
        rke rkeVar;
        tyb tybVar;
        byte[] groupCallMessageEncryptImpl;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.getAccount() != this.currentAccount) {
            return false;
        }
        getSendMessagesHelper().getClass();
        long D = hba.D();
        if (sharedInstance.isConference()) {
            ConferenceCall conferenceCall = sharedInstance.conference;
            if (conferenceCall == null || (tybVar = conferenceCall.groupCall) == null || tybVar.id != j2) {
                return false;
            }
            long callId = conferenceCall.getCallId();
            if (callId == -1) {
                return false;
            }
            TLRPC.TL_groupCallMessage_layer216 tL_groupCallMessage_layer216 = new TLRPC.TL_groupCallMessage_layer216();
            tL_groupCallMessage_layer216.message = tL_textWithEntities;
            tL_groupCallMessage_layer216.random_id = D;
            JSONObject serialize = TLJsonBuilder.serialize(tL_groupCallMessage_layer216);
            if (serialize == null || (groupCallMessageEncryptImpl = groupCallMessageEncryptImpl(callId, serialize.toString().getBytes(StandardCharsets.UTF_8))) == null) {
                return false;
            }
            qke qkeVar = new qke();
            qkeVar.call = c2cVar;
            qkeVar.encrypted_message = groupCallMessageEncryptImpl;
            rkeVar = qkeVar;
        } else {
            rke rkeVar2 = new rke();
            rkeVar2.call = c2cVar;
            rkeVar2.message = tL_textWithEntities;
            rkeVar2.random_id = D;
            rkeVar = rkeVar2;
        }
        rke rkeVar3 = rkeVar;
        GroupCallMessage groupCallMessage = new GroupCallMessage(this.currentAccount, j, D, tL_textWithEntities);
        groupCallMessage.setIsOut(true);
        lambda$processUpdate$2(j2, groupCallMessage);
        ee5 ee5Var = new ee5(groupCallMessage, (byte) 1);
        pm.i3(ee5Var, 1000L);
        getConnectionsManager().sendRequest(rkeVar3, new fe5(this, ee5Var, groupCallMessage, j2, j));
        return true;
    }

    public void subscribeToCallMessages(long j, CallMessageListener callMessageListener) {
        List<CallMessageListener> list = this.callMessagesListeners.get(j);
        if (list == null) {
            list = new ArrayList<>();
            this.callMessagesListeners.put(j, list);
        }
        list.add(callMessageListener);
    }

    public void unsubscribeFromCallMessages(long j, CallMessageListener callMessageListener) {
        List<CallMessageListener> list = this.callMessagesListeners.get(j);
        if (list != null) {
            list.remove(callMessageListener);
            if (list.isEmpty()) {
                this.callMessagesListeners.remove(j);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    private static class MessagesList {
        private final List<GroupCallMessage> messages;
        private final Set<Long> randomIds;

        private MessagesList() {
            this.messages = new ArrayList();
            this.randomIds = new HashSet();
        }

        public boolean isEmpty() {
            return this.messages.isEmpty();
        }

        public void pop() {
            if (this.messages.isEmpty()) {
                return;
            }
            long j = this.messages.remove(r0.size() - 1).randomId;
            if (j != 0) {
                this.randomIds.remove(Long.valueOf(j));
            }
        }

        public boolean push(GroupCallMessage groupCallMessage) {
            long j = groupCallMessage.randomId;
            if (j != 0 && !this.randomIds.add(Long.valueOf(j))) {
                return false;
            }
            this.messages.add(0, groupCallMessage);
            return true;
        }

        public /* synthetic */ MessagesList(int i) {
            this();
        }
    }

    public void processUpdate(l4d l4dVar) {
        long j = l4dVar.call.id;
        long n = nth.n(l4dVar.from_id);
        byte[] bArr = l4dVar.encrypted_message;
        if (getUserConfig().n == n) {
            return;
        }
        Utilities.e.b(new k50((Object) this, j, n, (Object) bArr, (byte) 4));
    }
}
