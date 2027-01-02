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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class GroupCallMessagesController extends ih0 {
    private static volatile GroupCallMessagesController[] Instance = new GroupCallMessagesController[4];
    private final LongSparseArray<MessagesList> callMessagesList;
    private final LongSparseArray<List<CallMessageListener>> callMessagesListeners;
    private final Set<String> sentMessageIds;

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        lwb lwbVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.getAccount() != this.currentAccount || (conferenceCall = sharedInstance.conference) == null || (lwbVar = conferenceCall.groupCall) == null || lwbVar.id != j) {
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
                xc4.g(e, true);
                tL_groupCallMessage_layer216 = null;
                if (tL_groupCallMessage_layer216 == null) {
                }
            } catch (StackOverflowError e3) {
                e = e3;
                xc4.g(e, true);
                tL_groupCallMessage_layer216 = null;
                if (tL_groupCallMessage_layer216 == null) {
                }
            }
            if (groupCallMessageDecrypt.length <= 8192) {
                tL_groupCallMessage_layer216 = TLRPC.TL_groupCallMessage_layer216.TLJsonDeserialize(new TLJsonParser(new JSONObject(new String(groupCallMessageDecrypt))));
                if (tL_groupCallMessage_layer216 == null) {
                    pm.h3(new jc5(groupCallMessagesController, j4, new GroupCallMessage(groupCallMessagesController.currentAccount, j3, tL_groupCallMessage_layer216.random_id, tL_groupCallMessage_layer216.message), (byte) 0));
                    return;
                }
                TLRPC.TL_groupCallMessage_layer216 tL_groupCallMessage_layer2162 = new TLRPC.TL_groupCallMessage_layer216();
                h1d h1dVar = new h1d();
                tL_groupCallMessage_layer2162.message = h1dVar;
                h1dVar.text = md6.M0(2131749133, null);
                pm.h3(new jc5(groupCallMessagesController, j4, new GroupCallMessage(groupCallMessagesController.currentAccount, j3, 0L, tL_groupCallMessage_layer2162.message), (byte) 1));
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
    public /* synthetic */ void lambda$sendCallMessage$6(Runnable runnable, GroupCallMessage groupCallMessage, long j, long j2, TLObject tLObject, bvb bvbVar) {
        q4d q4dVar;
        j0c j0cVar;
        nwb nwbVar;
        pm.r(runnable);
        byte b = 0;
        groupCallMessage.setIsSendDelayed(false);
        if (dja.b(xfb.b, tLObject)) {
            groupCallMessage.setIsSendConfirmed(true);
        } else if (dja.b(xfb.a, tLObject)) {
            groupCallMessage.setIsSendError(true);
        } else if (tLObject instanceof k8d) {
            groupCallMessage.setIsSendConfirmed(true);
            k8d k8dVar = (k8d) tLObject;
            ArrayList arrayList = new ArrayList(k8dVar.updates);
            e2d e2dVar = k8dVar.update;
            if (e2dVar != null) {
                arrayList.add(e2dVar);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e2d e2dVar2 = (e2d) obj;
                if ((e2dVar2 instanceof q4d) && (j0cVar = (q4dVar = (q4d) e2dVar2).call) != null && j0cVar.id == j && (nwbVar = q4dVar.message) != null && pth.n(nwbVar.from_id) == j2) {
                    String str = j + "_" + q4dVar.message.id;
                    if (this.sentMessageIds.add(str)) {
                        pm.i3(new f65(this, str, (byte) 5), 60000L);
                    }
                }
            }
            getMessagesController().d4(k8dVar, false);
        }
        pm.h3(new ic5(groupCallMessage, b));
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

    public void processUpdate(q4d q4dVar) {
        long j = q4dVar.call.id;
        long n = pth.n(q4dVar.message.from_id);
        long j2 = q4dVar.message.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if ((sharedInstance != null && sharedInstance.getAccount() == this.currentAccount && sharedInstance.isConference()) || getUserConfig().n == n) {
            return;
        }
        if (this.sentMessageIds.contains(j + "_" + j2)) {
            return;
        }
        pm.h3(new jc5(this, j, new GroupCallMessage(this.currentAccount, n, j2, q4dVar.message.message), (byte) 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean sendCallMessage(long j, h1d h1dVar, long j2, j0c j0cVar) {
        zke zkeVar;
        lwb lwbVar;
        byte[] groupCallMessageEncryptImpl;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.getAccount() != this.currentAccount) {
            return false;
        }
        getSendMessagesHelper().getClass();
        long D = u6a.D();
        if (sharedInstance.isConference()) {
            ConferenceCall conferenceCall = sharedInstance.conference;
            if (conferenceCall == null || (lwbVar = conferenceCall.groupCall) == null || lwbVar.id != j2) {
                return false;
            }
            long callId = conferenceCall.getCallId();
            if (callId == -1) {
                return false;
            }
            TLRPC.TL_groupCallMessage_layer216 tL_groupCallMessage_layer216 = new TLRPC.TL_groupCallMessage_layer216();
            tL_groupCallMessage_layer216.message = h1dVar;
            tL_groupCallMessage_layer216.random_id = D;
            JSONObject serialize = TLJsonBuilder.serialize(tL_groupCallMessage_layer216);
            if (serialize == null || (groupCallMessageEncryptImpl = groupCallMessageEncryptImpl(callId, serialize.toString().getBytes(StandardCharsets.UTF_8))) == null) {
                return false;
            }
            yke ykeVar = new yke();
            ykeVar.call = j0cVar;
            ykeVar.encrypted_message = groupCallMessageEncryptImpl;
            zkeVar = ykeVar;
        } else {
            zke zkeVar2 = new zke();
            zkeVar2.call = j0cVar;
            zkeVar2.message = h1dVar;
            zkeVar2.random_id = D;
            zkeVar = zkeVar2;
        }
        zke zkeVar3 = zkeVar;
        GroupCallMessage groupCallMessage = new GroupCallMessage(this.currentAccount, j, D, h1dVar);
        groupCallMessage.setIsOut(true);
        lambda$processUpdate$2(j2, groupCallMessage);
        ic5 ic5Var = new ic5(groupCallMessage, (byte) 1);
        pm.i3(ic5Var, 1000L);
        getConnectionsManager().sendRequest(zkeVar3, new kc5(this, ic5Var, groupCallMessage, j2, j));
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

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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

    public void processUpdate(p4d p4dVar) {
        long j = p4dVar.call.id;
        long n = pth.n(p4dVar.from_id);
        byte[] bArr = p4dVar.encrypted_message;
        if (getUserConfig().n == n) {
            return;
        }
        Utilities.e.b(new j50((Object) this, j, n, (Object) bArr, (byte) 4));
    }
}
