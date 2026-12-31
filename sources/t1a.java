// default package

import android.app.Activity;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseIntArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLClassStore;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class t1a extends jh0 {
    public static volatile t1a[] r = new t1a[4];
    public final ArrayList a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final ArrayList f;
    public final ArrayList h;
    public boolean n;

    public t1a(int i) {
        super(i);
        this.a = new ArrayList();
        this.b = new SparseArray();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x010a, code lost:
    
        if (r0 > 1024) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x010f, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x010d, code lost:
    
        if (r0 > 15) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010d  */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.security.MessageDigest] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.nio.Buffer, java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r6v8, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean h(NativeByteBuffer nativeByteBuffer, byte[] bArr, byte[] bArr2, int i, boolean z, boolean z2) {
        byte[] bArr3;
        boolean z3 = false;
        boolean z4 = i == 1 ? false : z;
        oj3 m = oj3.m(i, z4, bArr, bArr2);
        Utilities.c(nativeByteBuffer.buffer, (byte[]) m.b, (byte[]) m.c, false, false, 24, nativeByteBuffer.limit() - 24);
        int readInt32 = nativeByteBuffer.readInt32(false);
        if (i == 2) {
            int i2 = z4 ? 8 : 0;
            ByteBuffer byteBuffer = nativeByteBuffer.buffer;
            if (!Utilities.d(bArr2, Utilities.q(bArr, i2 + 88, byteBuffer, 24, byteBuffer.limit()), 8)) {
                if (z2) {
                    Utilities.c(nativeByteBuffer.buffer, (byte[]) m.b, (byte[]) m.c, true, false, 24, nativeByteBuffer.limit() - 24);
                    nativeByteBuffer.position(24);
                }
                z3 = true;
            }
            if (readInt32 <= 0) {
                z3 = true;
            }
            if (readInt32 > nativeByteBuffer.limit() - 28) {
                z3 = true;
            }
            int limit = (nativeByteBuffer.limit() - 28) - readInt32;
            if (i != 2) {
                if (limit < 12) {
                    z3 = true;
                }
            }
            return !z3;
        }
        int i3 = readInt32 + 28;
        if (i3 < nativeByteBuffer.buffer.limit() - 15 || i3 > nativeByteBuffer.buffer.limit()) {
            i3 = nativeByteBuffer.buffer.limit();
        }
        ?? r6 = nativeByteBuffer.buffer;
        int position = r6.position();
        int limit2 = r6.limit();
        try {
            try {
                ?? messageDigest = MessageDigest.getInstance("SHA-1");
                r6.position(24);
                r6.limit(i3);
                messageDigest.update(r6);
                bArr3 = messageDigest.digest();
            } catch (Exception e) {
                qe4.g(e, true);
                r6.limit(limit2);
                r6.position(position);
                bArr3 = new byte[20];
            }
            r6 = bArr3.length - 16;
            if (!Utilities.d(bArr2, bArr3, r6)) {
                if (z2) {
                    Utilities.c(nativeByteBuffer.buffer, (byte[]) m.b, (byte[]) m.c, true, false, 24, nativeByteBuffer.limit() - 24);
                    nativeByteBuffer.position(24);
                }
                z3 = true;
            }
            if (readInt32 <= 0) {
            }
            if (readInt32 > nativeByteBuffer.limit() - 28) {
            }
            int limit3 = (nativeByteBuffer.limit() - 28) - readInt32;
            if (i != 2) {
            }
            return !z3;
        } finally {
            r6.limit(limit2);
            r6.position(position);
        }
    }

    public static t1a i(int i) {
        t1a t1aVar;
        t1a t1aVar2 = r[i];
        if (t1aVar2 != null) {
            return t1aVar2;
        }
        synchronized (t1a.class) {
            t1aVar = r[i];
            if (t1aVar == null) {
                t1a[] t1aVarArr = r;
                t1a t1aVar3 = new t1a(i);
                t1aVarArr[i] = t1aVar3;
                t1aVar = t1aVar3;
            }
        }
        return t1aVar;
    }

    public final void A(Activity activity, s8d s8dVar) {
        if (s8dVar == null || activity == null) {
            return;
        }
        if (getMessagesController().B2()) {
            rzg.b(this.currentAccount);
            return;
        }
        this.n = true;
        bf bfVar = new bf(3, null, activity);
        u9e u9eVar = new u9e();
        u9eVar.random_length = 256;
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        u9eVar.version = messagesStorage.x;
        bfVar.setOnCancelListener(new mu0(this, getConnectionsManager().sendRequest(u9eVar, new gv0((Object) this, (Object) activity, (Object) bfVar, (Object) s8dVar, (byte) 18), 2), (byte) 8));
        try {
            bfVar.show();
        } catch (Exception unused) {
        }
    }

    public final void a(TLRPC.EncryptedChat encryptedChat, int i) {
        int Z0 = pm.Z0(encryptedChat.layer);
        if (i <= Z0) {
            return;
        }
        if (encryptedChat.key_hash.length == 16) {
            try {
                byte[] o = Utilities.o(r1.length, encryptedChat.auth_key, 0);
                byte[] bArr = new byte[36];
                System.arraycopy(encryptedChat.key_hash, 0, bArr, 0, 16);
                System.arraycopy(o, 0, bArr, 16, 20);
                encryptedChat.key_hash = bArr;
                getMessagesStorage().c2(encryptedChat);
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        encryptedChat.layer = (encryptedChat.layer & 65535) | (i << 16);
        wi7 messagesStorage = getMessagesStorage();
        byte b = 2;
        messagesStorage.a.b(new ug7(messagesStorage, encryptedChat, b));
        if (Z0 < 151) {
            w(encryptedChat, null);
        }
        pm.h3(new n1a(this, encryptedChat, b));
    }

    public final void b(TLRPC.EncryptedChat encryptedChat, ArrayList arrayList) {
        boolean z;
        s1a s1aVar;
        TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer;
        int i;
        int i2;
        int i3 = encryptedChat.id;
        SparseArray sparseArray = this.b;
        ArrayList arrayList2 = (ArrayList) sparseArray.get(i3);
        if (arrayList2 != null) {
            byte b = 4;
            Collections.sort(arrayList2, new mx9((byte) 4));
            boolean z2 = false;
            while (true) {
                z = true;
                if (arrayList2.size() <= 0 || !((i = (tL_decryptedMessageLayer = (s1aVar = (s1a) arrayList2.get(0)).b).out_seq_no) == (i2 = encryptedChat.seq_in) || i2 == i - 2)) {
                    break;
                }
                this.a(encryptedChat, tL_decryptedMessageLayer.layer);
                TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer2 = s1aVar.b;
                encryptedChat.seq_in = tL_decryptedMessageLayer2.out_seq_no;
                encryptedChat.in_seq_no = tL_decryptedMessageLayer2.in_seq_no;
                arrayList2.remove(0);
                if (s1aVar.e == 2) {
                    encryptedChat.mtproto_seq = Math.min(encryptedChat.mtproto_seq, encryptedChat.seq_in);
                }
                t1a t1aVar = this;
                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                fac l = t1aVar.l(encryptedChat2, s1aVar.c, s1aVar.a, s1aVar.b.message, s1aVar.d);
                if (l != null) {
                    arrayList.add(l);
                }
                z2 = true;
                this = t1aVar;
                encryptedChat = encryptedChat2;
            }
            t1a t1aVar2 = this;
            TLRPC.EncryptedChat encryptedChat3 = encryptedChat;
            if (arrayList2.isEmpty()) {
                sparseArray.remove(encryptedChat3.id);
            }
            if (z2) {
                wi7 messagesStorage = t1aVar2.getMessagesStorage();
                messagesStorage.a.b(new pv6(messagesStorage, encryptedChat3, z, b));
            }
        }
    }

    public final whc c(int i, int i2, int i3, long j, TLRPC.EncryptedChat encryptedChat) {
        whc whcVar = new whc();
        TLRPC.TL_messageEncryptedAction tL_messageEncryptedAction = new TLRPC.TL_messageEncryptedAction();
        whcVar.action = tL_messageEncryptedAction;
        tL_messageEncryptedAction.encryptedAction = new TLRPC.TL_decryptedMessageActionDeleteMessages();
        whcVar.action.encryptedAction.random_ids.add(Long.valueOf(j));
        whcVar.id = i;
        whcVar.local_id = i;
        wnc wncVar = new wnc();
        whcVar.from_id = wncVar;
        wncVar.user_id = getUserConfig().e();
        whcVar.unread = true;
        whcVar.out = true;
        whcVar.flags = 256;
        whcVar.dialog_id = nth.E(encryptedChat.id);
        whcVar.send_state = 1;
        whcVar.seq_in = i3;
        whcVar.seq_out = i2;
        whcVar.peer_id = new wnc();
        long j2 = encryptedChat.participant_id;
        long e = getUserConfig().e();
        bnc bncVar = whcVar.peer_id;
        if (j2 == e) {
            bncVar.user_id = encryptedChat.admin_id;
        } else {
            bncVar.user_id = encryptedChat.participant_id;
        }
        whcVar.date = 0;
        whcVar.random_id = j;
        return whcVar;
    }

    public final whc d(TLRPC.EncryptedChat encryptedChat, TLRPC.DecryptedMessageAction decryptedMessageAction) {
        whc whcVar = new whc();
        TLRPC.TL_messageEncryptedAction tL_messageEncryptedAction = new TLRPC.TL_messageEncryptedAction();
        whcVar.action = tL_messageEncryptedAction;
        tL_messageEncryptedAction.encryptedAction = decryptedMessageAction;
        int i = getUserConfig().i();
        whcVar.id = i;
        whcVar.local_id = i;
        wnc wncVar = new wnc();
        whcVar.from_id = wncVar;
        wncVar.user_id = getUserConfig().e();
        whcVar.unread = true;
        whcVar.out = true;
        whcVar.flags = 256;
        whcVar.dialog_id = nth.E(encryptedChat.id);
        whcVar.peer_id = new wnc();
        whcVar.send_state = 1;
        long j = encryptedChat.participant_id;
        long e = getUserConfig().e();
        bnc bncVar = whcVar.peer_id;
        if (j == e) {
            bncVar.user_id = encryptedChat.admin_id;
        } else {
            bncVar.user_id = encryptedChat.participant_id;
        }
        if ((decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) || (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
            whcVar.date = getConnectionsManager().getCurrentTime();
        } else {
            whcVar.date = 0;
        }
        getSendMessagesHelper().getClass();
        whcVar.random_id = hba.D();
        getUserConfig().u(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(whcVar);
        getMessagesStorage().p1(arrayList, false, true, true, 0, false, 0, 0L);
        return whcVar;
    }

    public final void e(int i, long j, boolean z) {
        NativeByteBuffer nativeByteBuffer;
        Exception e;
        if (j == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(12);
            } catch (Exception e2) {
                nativeByteBuffer = null;
                e = e2;
            }
            try {
                nativeByteBuffer.writeInt32(100);
                nativeByteBuffer.writeInt32(i);
                nativeByteBuffer.writeBool(z);
            } catch (Exception e3) {
                e = e3;
                qe4.g(e, true);
                j = getMessagesStorage().B(nativeByteBuffer);
                o8e o8eVar = new o8e();
                o8eVar.chat_id = i;
                o8eVar.delete_history = z;
                getConnectionsManager().sendRequest(o8eVar, new hv2(this, j, (byte) 6));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        }
        o8e o8eVar2 = new o8e();
        o8eVar2.chat_id = i;
        o8eVar2.delete_history = z;
        getConnectionsManager().sendRequest(o8eVar2, new hv2(this, j, (byte) 6));
    }

    public final void f(int i, boolean z) {
        e(i, 0L, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x020e, code lost:
    
        if ((((org.telegram.tgnet.TLRPC.TL_decryptedMessageService) r12).action instanceof org.telegram.tgnet.TLRPC.TL_decryptedMessageActionNotifyLayer) != false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList g(cxb cxbVar) {
        boolean z;
        boolean z2;
        byte[] bArr;
        byte b;
        byte b2;
        int i;
        SparseArray sparseArray = this.c;
        SparseArray sparseArray2 = this.b;
        TLRPC.EncryptedChat d1 = getMessagesController().d1(cxbVar.chat_id, true);
        if (d1 == null || (d1 instanceof TLRPC.TL_encryptedChatDiscarded)) {
            return null;
        }
        try {
            try {
                if (d1 instanceof TLRPC.TL_encryptedChatWaiting) {
                    ArrayList arrayList = (ArrayList) sparseArray.get(d1.id);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        sparseArray.put(d1.id, arrayList);
                    }
                    f5d f5dVar = new f5d();
                    f5dVar.message = cxbVar;
                    arrayList.add(f5dVar);
                    return null;
                }
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(cxbVar.bytes.length);
                nativeByteBuffer.writeBytes(cxbVar.bytes);
                nativeByteBuffer.position(0);
                long readInt64 = nativeByteBuffer.readInt64(false);
                if (d1.key_fingerprint == readInt64) {
                    bArr = d1.auth_key;
                    z2 = false;
                } else {
                    long j = d1.future_key_fingerprint;
                    if (j == 0 || j != readInt64) {
                        z2 = false;
                        bArr = null;
                    } else {
                        bArr = d1.future_auth_key;
                        z2 = true;
                    }
                }
                if (bArr != null) {
                    byte[] readData = nativeByteBuffer.readData(16, false);
                    boolean z3 = z2;
                    boolean z4 = d1.admin_id == getUserConfig().e();
                    boolean z5 = d1.mtproto_seq == 0;
                    byte[] bArr2 = bArr;
                    if (h(nativeByteBuffer, bArr2, readData, 2, z4, z5)) {
                        b = 2;
                        b2 = 2;
                    } else {
                        if (!z5) {
                            return null;
                        }
                        b = 2;
                        try {
                            if (!h(nativeByteBuffer, bArr2, readData, 1, z4, false)) {
                                return null;
                            }
                            b2 = 1;
                        } catch (Exception e) {
                            e = e;
                            z = true;
                            qe4.g(e, z);
                            return null;
                        }
                    }
                    TLObject TLdeserialize = TLClassStore.Instance().TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(false), false);
                    nativeByteBuffer.reuse();
                    if (!z3) {
                        d1.key_use_count_in = (short) (d1.key_use_count_in + 1);
                    }
                    if (TLdeserialize instanceof TLRPC.TL_decryptedMessageLayer) {
                        TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = (TLRPC.TL_decryptedMessageLayer) TLdeserialize;
                        if (d1.seq_in == 0 && d1.seq_out == 0) {
                            if (d1.admin_id == getUserConfig().e()) {
                                d1.seq_out = 1;
                                d1.seq_in = -2;
                            } else {
                                d1.seq_in = -1;
                            }
                        }
                        if (tL_decryptedMessageLayer.random_bytes.length < 15) {
                            if (!n21.a) {
                                return null;
                            }
                            qe4.d("got random bytes less than needed");
                            return null;
                        }
                        if (n21.a) {
                            qe4.b("current chat in_seq = " + d1.seq_in + " out_seq = " + d1.seq_out);
                            qe4.b("got message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
                        }
                        int i2 = tL_decryptedMessageLayer.out_seq_no;
                        int i3 = d1.seq_in;
                        if (i2 <= i3) {
                            return null;
                        }
                        if (b2 == 1 && (i = d1.mtproto_seq) != 0 && i2 >= i) {
                            return null;
                        }
                        byte b3 = 4;
                        if (i3 != i2 - b) {
                            if (n21.a) {
                                qe4.d("got hole");
                            }
                            y(d1, d1.seq_in + b, tL_decryptedMessageLayer.out_seq_no - b, null);
                            ArrayList arrayList2 = (ArrayList) sparseArray2.get(d1.id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                sparseArray2.put(d1.id, arrayList2);
                            }
                            if (arrayList2.size() < 4) {
                                s1a s1aVar = new s1a();
                                s1aVar.b = tL_decryptedMessageLayer;
                                s1aVar.c = cxbVar.file;
                                s1aVar.a = cxbVar.date;
                                s1aVar.d = z3;
                                s1aVar.e = b2;
                                arrayList2.add(s1aVar);
                                return null;
                            }
                            sparseArray2.remove(d1.id);
                            TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = new TLRPC.TL_encryptedChatDiscarded();
                            tL_encryptedChatDiscarded.id = d1.id;
                            tL_encryptedChatDiscarded.user_id = d1.user_id;
                            tL_encryptedChatDiscarded.auth_key = d1.auth_key;
                            tL_encryptedChatDiscarded.key_create_date = d1.key_create_date;
                            tL_encryptedChatDiscarded.key_use_count_in = d1.key_use_count_in;
                            tL_encryptedChatDiscarded.key_use_count_out = d1.key_use_count_out;
                            tL_encryptedChatDiscarded.seq_in = d1.seq_in;
                            tL_encryptedChatDiscarded.seq_out = d1.seq_out;
                            pm.h3(new o1a(this, tL_encryptedChatDiscarded, (byte) 1));
                            f(d1.id, false);
                            return null;
                        }
                        if (b2 == b) {
                            d1.mtproto_seq = Math.min(d1.mtproto_seq, i3);
                        }
                        a(d1, tL_decryptedMessageLayer.layer);
                        d1.seq_in = tL_decryptedMessageLayer.out_seq_no;
                        d1.in_seq_no = tL_decryptedMessageLayer.in_seq_no;
                        wi7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new pv6((Object) messagesStorage, (Object) d1, true, b3));
                        TLdeserialize = tL_decryptedMessageLayer.message;
                    } else if (TLdeserialize instanceof TLRPC.TL_decryptedMessageService) {
                    }
                    ArrayList arrayList3 = new ArrayList();
                    fac l = l(d1, cxbVar.file, cxbVar.date, TLdeserialize, z3);
                    if (l != null) {
                        arrayList3.add(l);
                    }
                    b(d1, arrayList3);
                    return arrayList3;
                }
                nativeByteBuffer.reuse();
                if (n21.a) {
                    qe4.d(String.format("fingerprint mismatch %x", Long.valueOf(readInt64)));
                    return null;
                }
                return null;
            } catch (Exception e2) {
                e = e2;
                z = true;
            }
        } catch (Exception e3) {
            e = e3;
            z = true;
        }
    }

    public final void j(TLRPC.DecryptedMessage decryptedMessage, fac facVar, TLRPC.EncryptedChat encryptedChat, f1c f1cVar, String str, z77 z77Var) {
        if (decryptedMessage == null || encryptedChat.auth_key == null || (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) || (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting)) {
            return;
        }
        getSendMessagesHelper().e0(facVar, false);
        Utilities.d.b(new yd7((Object) this, (Object) encryptedChat, (Object) decryptedMessage, (Object) facVar, (Object) f1cVar, (Object) z77Var, (Object) str, (byte) 16));
    }

    public final void k(TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia, waa waaVar) {
        for (int i = 0; i < tL_messages_sendEncryptedMultiMedia.files.size(); i++) {
            j(tL_messages_sendEncryptedMultiMedia.messages.get(i), (fac) waaVar.z.get(i), waaVar.n, tL_messages_sendEncryptedMultiMedia.files.get(i), (String) waaVar.B.get(i), (z77) waaVar.x.get(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:287:0x07c9  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x07d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fac l(TLRPC.EncryptedChat encryptedChat, ywb ywbVar, int i, TLObject tLObject, boolean z) {
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        long g;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        TLRPC.PhotoSize tL_photoSizeEmpty;
        byte[] bArr5;
        TLRPC.PhotoSize tL_photoSizeEmpty2;
        byte[] bArr6;
        if (tLObject != null) {
            long j = encryptedChat.admin_id;
            if (j == getUserConfig().e()) {
                j = encryptedChat.participant_id;
            }
            if (encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0 && encryptedChat.key_use_count_in >= 120) {
                o(encryptedChat);
            }
            long j2 = encryptedChat.exchange_id;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (j2 == 0 && encryptedChat.future_key_fingerprint != 0 && !z) {
                encryptedChat.future_auth_key = new byte[256];
                encryptedChat.future_key_fingerprint = 0L;
                getMessagesStorage().c2(encryptedChat);
            } else if (j2 != 0 && z) {
                encryptedChat.key_fingerprint = encryptedChat.future_key_fingerprint;
                encryptedChat.auth_key = encryptedChat.future_auth_key;
                encryptedChat.key_create_date = getConnectionsManager().getCurrentTime();
                encryptedChat.future_auth_key = new byte[256];
                encryptedChat.future_key_fingerprint = 0L;
                encryptedChat.key_use_count_in = (short) 0;
                encryptedChat.key_use_count_out = (short) 0;
                encryptedChat.exchange_id = 0L;
                getMessagesStorage().c2(encryptedChat);
            }
            if (tLObject instanceof TLRPC.TL_decryptedMessage) {
                TLRPC.TL_decryptedMessage tL_decryptedMessage = (TLRPC.TL_decryptedMessage) tLObject;
                TLRPC.TL_message_secret tL_message_secret = new TLRPC.TL_message_secret();
                tL_message_secret.ttl = tL_decryptedMessage.ttl;
                tL_message_secret.entities = tL_decryptedMessage.entities;
                tL_message_secret.message = tL_decryptedMessage.message;
                tL_message_secret.date = i;
                int i5 = getUserConfig().i();
                tL_message_secret.id = i5;
                tL_message_secret.local_id = i5;
                tL_message_secret.silent = tL_decryptedMessage.silent;
                getUserConfig().u(false);
                wnc wncVar = new wnc();
                tL_message_secret.from_id = wncVar;
                wncVar.user_id = j;
                wnc wncVar2 = new wnc();
                tL_message_secret.peer_id = wncVar2;
                wncVar2.user_id = getUserConfig().e();
                tL_message_secret.random_id = tL_decryptedMessage.random_id;
                tL_message_secret.unread = true;
                tL_message_secret.flags = 768;
                String str = tL_decryptedMessage.via_bot_name;
                if (str != null && str.length() > 0) {
                    tL_message_secret.via_bot_name = tL_decryptedMessage.via_bot_name;
                    tL_message_secret.flags |= 2048;
                }
                long j3 = tL_decryptedMessage.grouped_id;
                if (j3 != 0) {
                    tL_message_secret.grouped_id = j3;
                    tL_message_secret.flags |= 131072;
                }
                tL_message_secret.dialog_id = nth.E(encryptedChat.id);
                if (tL_decryptedMessage.reply_to_random_id != 0) {
                    jhc jhcVar = new jhc();
                    tL_message_secret.reply_to = jhcVar;
                    jhcVar.reply_to_random_id = tL_decryptedMessage.reply_to_random_id;
                    tL_message_secret.flags |= 8;
                }
                TLRPC.DecryptedMessageMedia decryptedMessageMedia = tL_decryptedMessage.media;
                if (decryptedMessageMedia == null || (decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaEmpty)) {
                    tL_message_secret.media = new vfc();
                } else if (decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaWebPage) {
                    ogc ogcVar = new ogc();
                    tL_message_secret.media = ogcVar;
                    ogcVar.webpage = new TLRPC.TL_webPageUrlPending();
                    tL_message_secret.media.webpage.url = tL_decryptedMessage.media.url;
                } else {
                    if (decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaContact) {
                        nfc nfcVar = new nfc();
                        tL_message_secret.media = nfcVar;
                        TLRPC.DecryptedMessageMedia decryptedMessageMedia2 = tL_decryptedMessage.media;
                        nfcVar.last_name = decryptedMessageMedia2.last_name;
                        nfcVar.first_name = decryptedMessageMedia2.first_name;
                        nfcVar.phone_number = decryptedMessageMedia2.phone_number;
                        nfcVar.user_id = decryptedMessageMedia2.user_id;
                        nfcVar.vcard = "";
                    } else if (decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaGeoPoint) {
                        xfc xfcVar = new xfc();
                        tL_message_secret.media = xfcVar;
                        xfcVar.geo = new nyb();
                        lyb lybVar = tL_message_secret.media.geo;
                        TLRPC.DecryptedMessageMedia decryptedMessageMedia3 = tL_decryptedMessage.media;
                        lybVar.lat = decryptedMessageMedia3.lat;
                        lybVar._long = decryptedMessageMedia3._long;
                    } else if (decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaPhoto) {
                        byte[] bArr7 = decryptedMessageMedia.key;
                        if (bArr7 != null && bArr7.length == 32 && (bArr6 = decryptedMessageMedia.iv) != null && bArr6.length == 32) {
                            fgc fgcVar = new fgc();
                            tL_message_secret.media = fgcVar;
                            fgcVar.flags |= 3;
                            if (TextUtils.isEmpty(tL_message_secret.message)) {
                                String str2 = tL_decryptedMessage.media.caption;
                                tL_message_secret.message = str2 != null ? str2 : "";
                            }
                            tL_message_secret.media.photo = new TLRPC.TL_photo();
                            TLRPC.Photo photo = tL_message_secret.media.photo;
                            photo.file_reference = new byte[0];
                            photo.date = tL_message_secret.date;
                            TLRPC.DecryptedMessageMedia decryptedMessageMedia4 = tL_decryptedMessage.media;
                            byte[] bArr8 = ((TLRPC.TL_decryptedMessageMediaPhoto) decryptedMessageMedia4).thumb;
                            if (bArr8 != null && bArr8.length != 0 && bArr8.length <= 6000 && decryptedMessageMedia4.thumb_w <= 100 && decryptedMessageMedia4.thumb_h <= 100) {
                                TLRPC.TL_photoCachedSize tL_photoCachedSize = new TLRPC.TL_photoCachedSize();
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia5 = tL_decryptedMessage.media;
                                tL_photoCachedSize.w = decryptedMessageMedia5.thumb_w;
                                tL_photoCachedSize.h = decryptedMessageMedia5.thumb_h;
                                tL_photoCachedSize.bytes = bArr8;
                                tL_photoCachedSize.type = "s";
                                tL_photoCachedSize.location = new TLRPC.TL_fileLocationUnavailable();
                                tL_message_secret.media.photo.sizes.add(tL_photoCachedSize);
                            }
                            int i6 = tL_message_secret.ttl;
                            if (i6 != 0) {
                                mfc mfcVar = tL_message_secret.media;
                                mfcVar.ttl_seconds = i6;
                                mfcVar.flags |= 4;
                            }
                            TLRPC.TL_photoSize_layer127 tL_photoSize_layer127 = new TLRPC.TL_photoSize_layer127();
                            TLRPC.DecryptedMessageMedia decryptedMessageMedia6 = tL_decryptedMessage.media;
                            tL_photoSize_layer127.w = decryptedMessageMedia6.w;
                            tL_photoSize_layer127.h = decryptedMessageMedia6.h;
                            tL_photoSize_layer127.type = "x";
                            tL_photoSize_layer127.size = (int) ywbVar.size;
                            TLRPC.TL_fileEncryptedLocation tL_fileEncryptedLocation = new TLRPC.TL_fileEncryptedLocation();
                            tL_photoSize_layer127.location = tL_fileEncryptedLocation;
                            TLRPC.DecryptedMessageMedia decryptedMessageMedia7 = tL_decryptedMessage.media;
                            tL_fileEncryptedLocation.key = decryptedMessageMedia7.key;
                            tL_fileEncryptedLocation.iv = decryptedMessageMedia7.iv;
                            tL_fileEncryptedLocation.dc_id = ywbVar.dc_id;
                            tL_fileEncryptedLocation.volume_id = ywbVar.id;
                            tL_fileEncryptedLocation.secret = ywbVar.access_hash;
                            tL_fileEncryptedLocation.local_id = ywbVar.key_fingerprint;
                            tL_message_secret.media.photo.sizes.add(tL_photoSize_layer127);
                        }
                    } else if (decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaVideo) {
                        byte[] bArr9 = decryptedMessageMedia.key;
                        if (bArr9 != null && bArr9.length == 32 && (bArr5 = decryptedMessageMedia.iv) != null && bArr5.length == 32) {
                            rfc rfcVar = new rfc();
                            tL_message_secret.media = rfcVar;
                            rfcVar.flags |= 3;
                            rfcVar.document = new TLRPC.TL_documentEncrypted();
                            TLRPC.Document document = tL_message_secret.media.document;
                            TLRPC.DecryptedMessageMedia decryptedMessageMedia8 = tL_decryptedMessage.media;
                            document.key = decryptedMessageMedia8.key;
                            document.iv = decryptedMessageMedia8.iv;
                            document.dc_id = ywbVar.dc_id;
                            if (TextUtils.isEmpty(tL_message_secret.message)) {
                                String str3 = tL_decryptedMessage.media.caption;
                                tL_message_secret.message = str3 != null ? str3 : "";
                            }
                            TLRPC.Document document2 = tL_message_secret.media.document;
                            document2.date = i;
                            document2.size = ywbVar.size;
                            document2.id = ywbVar.id;
                            document2.access_hash = ywbVar.access_hash;
                            TLRPC.DecryptedMessageMedia decryptedMessageMedia9 = tL_decryptedMessage.media;
                            String str4 = decryptedMessageMedia9.mime_type;
                            document2.mime_type = str4;
                            if (str4 == null) {
                                document2.mime_type = "video/mp4";
                            }
                            byte[] bArr10 = ((TLRPC.TL_decryptedMessageMediaVideo) decryptedMessageMedia9).thumb;
                            if (bArr10 == null || bArr10.length == 0 || bArr10.length > 6000 || decryptedMessageMedia9.thumb_w > 100 || decryptedMessageMedia9.thumb_h > 100) {
                                tL_photoSizeEmpty2 = new TLRPC.TL_photoSizeEmpty();
                                tL_photoSizeEmpty2.type = "s";
                            } else {
                                tL_photoSizeEmpty2 = new TLRPC.TL_photoCachedSize();
                                tL_photoSizeEmpty2.bytes = bArr10;
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia10 = tL_decryptedMessage.media;
                                tL_photoSizeEmpty2.w = decryptedMessageMedia10.thumb_w;
                                tL_photoSizeEmpty2.h = decryptedMessageMedia10.thumb_h;
                                tL_photoSizeEmpty2.type = "s";
                                tL_photoSizeEmpty2.location = new TLRPC.TL_fileLocationUnavailable();
                            }
                            tL_message_secret.media.document.thumbs.add(tL_photoSizeEmpty2);
                            tL_message_secret.media.document.flags |= 1;
                            TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                            TLRPC.DecryptedMessageMedia decryptedMessageMedia11 = tL_decryptedMessage.media;
                            tL_documentAttributeVideo_layer159.w = decryptedMessageMedia11.w;
                            tL_documentAttributeVideo_layer159.h = decryptedMessageMedia11.h;
                            tL_documentAttributeVideo_layer159.duration = decryptedMessageMedia11.duration;
                            tL_documentAttributeVideo_layer159.supports_streaming = false;
                            tL_message_secret.media.document.attributes.add(tL_documentAttributeVideo_layer159);
                            int i7 = tL_message_secret.ttl;
                            if (i7 != 0) {
                                mfc mfcVar2 = tL_message_secret.media;
                                mfcVar2.ttl_seconds = i7;
                                mfcVar2.flags |= 4;
                                tL_message_secret.ttl = Math.max(tL_decryptedMessage.media.duration + 1, i7);
                            }
                        }
                    } else if (decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaDocument) {
                        byte[] bArr11 = decryptedMessageMedia.key;
                        if (bArr11 != null && bArr11.length == 32 && (bArr4 = decryptedMessageMedia.iv) != null && bArr4.length == 32) {
                            rfc rfcVar2 = new rfc();
                            tL_message_secret.media = rfcVar2;
                            rfcVar2.flags |= 3;
                            if (TextUtils.isEmpty(tL_message_secret.message)) {
                                String str5 = tL_decryptedMessage.media.caption;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                tL_message_secret.message = str5;
                            }
                            tL_message_secret.media.document = new TLRPC.TL_documentEncrypted();
                            TLRPC.Document document3 = tL_message_secret.media.document;
                            document3.id = ywbVar.id;
                            document3.access_hash = ywbVar.access_hash;
                            document3.date = i;
                            TLRPC.DecryptedMessageMedia decryptedMessageMedia12 = tL_decryptedMessage.media;
                            document3.mime_type = decryptedMessageMedia12.mime_type;
                            if (decryptedMessageMedia12 instanceof TLRPC.TL_decryptedMessageMediaDocument_layer8) {
                                mvb mvbVar = new mvb();
                                mvbVar.file_name = tL_decryptedMessage.media.file_name;
                                tL_message_secret.media.document.attributes.add(mvbVar);
                            } else {
                                document3.attributes = decryptedMessageMedia12.attributes;
                            }
                            if (tL_message_secret.ttl > 0) {
                                int size = tL_message_secret.media.document.attributes.size();
                                for (int i8 = 0; i8 < size; i8++) {
                                    jvb jvbVar = tL_message_secret.media.document.attributes.get(i8);
                                    if ((jvbVar instanceof TLRPC.TL_documentAttributeAudio) || (jvbVar instanceof qvb)) {
                                        tL_message_secret.ttl = (int) Math.max(jvbVar.duration + 1.0d, tL_message_secret.ttl);
                                        break;
                                    }
                                }
                                tL_message_secret.ttl = Math.max(tL_decryptedMessage.media.duration + 1, tL_message_secret.ttl);
                            }
                            TLRPC.Document document4 = tL_message_secret.media.document;
                            long j4 = tL_decryptedMessage.media.size;
                            long j5 = ywbVar.size;
                            if (j4 != 0) {
                                j5 = Math.min(j4, j5);
                            }
                            document4.size = j5;
                            TLRPC.Document document5 = tL_message_secret.media.document;
                            TLRPC.DecryptedMessageMedia decryptedMessageMedia13 = tL_decryptedMessage.media;
                            document5.key = decryptedMessageMedia13.key;
                            document5.iv = decryptedMessageMedia13.iv;
                            String str6 = document5.mime_type;
                            if (str6 == null) {
                                document5.mime_type = "";
                            } else if ("application/x-tgsticker".equals(str6) || "application/x-tgsdice".equals(tL_message_secret.media.document.mime_type)) {
                                tL_message_secret.media.document.mime_type = "application/x-bad_tgsticker";
                            }
                            byte[] bArr12 = ((TLRPC.TL_decryptedMessageMediaDocument) tL_decryptedMessage.media).thumb;
                            if (bArr12 == null || bArr12.length == 0 || bArr12.length > 20000) {
                                tL_photoSizeEmpty = new TLRPC.TL_photoSizeEmpty();
                                tL_photoSizeEmpty.type = "s";
                            } else {
                                tL_photoSizeEmpty = new TLRPC.TL_photoCachedSize();
                                tL_photoSizeEmpty.bytes = bArr12;
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia14 = tL_decryptedMessage.media;
                                tL_photoSizeEmpty.w = decryptedMessageMedia14.thumb_w;
                                tL_photoSizeEmpty.h = decryptedMessageMedia14.thumb_h;
                                tL_photoSizeEmpty.type = "s";
                                tL_photoSizeEmpty.location = new TLRPC.TL_fileLocationUnavailable();
                            }
                            tL_message_secret.media.document.thumbs.add(tL_photoSizeEmpty);
                            TLRPC.Document document6 = tL_message_secret.media.document;
                            document6.flags |= 1;
                            document6.dc_id = ywbVar.dc_id;
                            if (z77.f5(tL_message_secret) || z77.w4(tL_message_secret)) {
                                tL_message_secret.media_unread = true;
                            }
                        }
                    } else if (decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaExternalDocument) {
                        rfc rfcVar3 = new rfc();
                        tL_message_secret.media = rfcVar3;
                        rfcVar3.flags |= 3;
                        tL_message_secret.message = "";
                        rfcVar3.document = new TLRPC.TL_document();
                        TLRPC.Document document7 = tL_message_secret.media.document;
                        TLRPC.DecryptedMessageMedia decryptedMessageMedia15 = tL_decryptedMessage.media;
                        document7.id = decryptedMessageMedia15.id;
                        document7.access_hash = decryptedMessageMedia15.access_hash;
                        document7.file_reference = new byte[0];
                        document7.date = decryptedMessageMedia15.date;
                        document7.attributes = decryptedMessageMedia15.attributes;
                        document7.mime_type = decryptedMessageMedia15.mime_type;
                        document7.dc_id = decryptedMessageMedia15.dc_id;
                        document7.size = decryptedMessageMedia15.size;
                        document7.thumbs.add(((TLRPC.TL_decryptedMessageMediaExternalDocument) decryptedMessageMedia15).thumb);
                        TLRPC.Document document8 = tL_message_secret.media.document;
                        document8.flags |= 1;
                        if (document8.mime_type == null) {
                            document8.mime_type = "";
                        }
                        if (z77.X2(tL_message_secret)) {
                            tL_message_secret.stickerVerified = 0;
                            getMediaDataController().r2(tL_message_secret, true);
                        }
                    } else if (decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaAudio) {
                        byte[] bArr13 = decryptedMessageMedia.key;
                        if (bArr13 != null && bArr13.length == 32 && (bArr3 = decryptedMessageMedia.iv) != null && bArr3.length == 32) {
                            rfc rfcVar4 = new rfc();
                            tL_message_secret.media = rfcVar4;
                            rfcVar4.flags |= 3;
                            rfcVar4.document = new TLRPC.TL_documentEncrypted();
                            TLRPC.Document document9 = tL_message_secret.media.document;
                            TLRPC.DecryptedMessageMedia decryptedMessageMedia16 = tL_decryptedMessage.media;
                            document9.key = decryptedMessageMedia16.key;
                            document9.iv = decryptedMessageMedia16.iv;
                            document9.id = ywbVar.id;
                            document9.access_hash = ywbVar.access_hash;
                            document9.date = i;
                            document9.size = ywbVar.size;
                            document9.dc_id = ywbVar.dc_id;
                            document9.mime_type = decryptedMessageMedia16.mime_type;
                            if (TextUtils.isEmpty(tL_message_secret.message)) {
                                String str7 = tL_decryptedMessage.media.caption;
                                tL_message_secret.message = str7 != null ? str7 : "";
                            }
                            TLRPC.Document document10 = tL_message_secret.media.document;
                            if (document10.mime_type == null) {
                                document10.mime_type = "audio/ogg";
                            }
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                            tL_documentAttributeAudio.duration = tL_decryptedMessage.media.duration;
                            tL_documentAttributeAudio.voice = true;
                            tL_message_secret.media.document.attributes.add(tL_documentAttributeAudio);
                            int i9 = tL_message_secret.ttl;
                            if (i9 != 0) {
                                tL_message_secret.ttl = Math.max(tL_decryptedMessage.media.duration + 1, i9);
                            }
                            if (tL_message_secret.media.document.thumbs.isEmpty()) {
                                TLRPC.TL_photoSizeEmpty tL_photoSizeEmpty3 = new TLRPC.TL_photoSizeEmpty();
                                tL_photoSizeEmpty3.type = "s";
                                tL_message_secret.media.document.thumbs.add(tL_photoSizeEmpty3);
                            }
                        }
                    } else if (decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaVenue) {
                        mgc mgcVar = new mgc();
                        tL_message_secret.media = mgcVar;
                        mgcVar.geo = new nyb();
                        mfc mfcVar3 = tL_message_secret.media;
                        lyb lybVar2 = mfcVar3.geo;
                        TLRPC.DecryptedMessageMedia decryptedMessageMedia17 = tL_decryptedMessage.media;
                        lybVar2.lat = decryptedMessageMedia17.lat;
                        lybVar2._long = decryptedMessageMedia17._long;
                        mfcVar3.title = decryptedMessageMedia17.title;
                        mfcVar3.address = decryptedMessageMedia17.address;
                        mfcVar3.provider = decryptedMessageMedia17.provider;
                        mfcVar3.venue_id = decryptedMessageMedia17.venue_id;
                        mfcVar3.venue_type = "";
                    }
                }
                int i10 = tL_message_secret.ttl;
                if (i10 != 0) {
                    mfc mfcVar4 = tL_message_secret.media;
                    if (mfcVar4.ttl_seconds == 0) {
                        mfcVar4.ttl_seconds = i10;
                        mfcVar4.flags |= 4;
                    }
                }
                String str8 = tL_message_secret.message;
                if (str8 != null) {
                    tL_message_secret.message = str8.replace((char) 8238, ' ');
                }
                return tL_message_secret;
            }
            if (tLObject instanceof TLRPC.TL_decryptedMessageService) {
                TLRPC.TL_decryptedMessageService tL_decryptedMessageService = (TLRPC.TL_decryptedMessageService) tLObject;
                TLRPC.DecryptedMessageAction decryptedMessageAction = tL_decryptedMessageService.action;
                if ((decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) || (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages)) {
                    whc whcVar = new whc();
                    if (tL_decryptedMessageService.action instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                        TLRPC.TL_messageEncryptedAction tL_messageEncryptedAction = new TLRPC.TL_messageEncryptedAction();
                        whcVar.action = tL_messageEncryptedAction;
                        TLRPC.DecryptedMessageAction decryptedMessageAction2 = tL_decryptedMessageService.action;
                        int i11 = decryptedMessageAction2.ttl_seconds;
                        if (i11 < 0 || i11 > 31536000) {
                            decryptedMessageAction2.ttl_seconds = 31536000;
                            i11 = 31536000;
                        }
                        encryptedChat.ttl = i11;
                        tL_messageEncryptedAction.encryptedAction = decryptedMessageAction2;
                        wi7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new ug7(messagesStorage, encryptedChat, objArr == true ? 1 : 0));
                    } else {
                        TLRPC.TL_messageEncryptedAction tL_messageEncryptedAction2 = new TLRPC.TL_messageEncryptedAction();
                        whcVar.action = tL_messageEncryptedAction2;
                        tL_messageEncryptedAction2.encryptedAction = tL_decryptedMessageService.action;
                    }
                    int i12 = getUserConfig().i();
                    whcVar.id = i12;
                    whcVar.local_id = i12;
                    getUserConfig().u(false);
                    whcVar.unread = true;
                    whcVar.flags = 256;
                    whcVar.date = i;
                    wnc wncVar3 = new wnc();
                    whcVar.from_id = wncVar3;
                    wncVar3.user_id = j;
                    wnc wncVar4 = new wnc();
                    whcVar.peer_id = wncVar4;
                    wncVar4.user_id = getUserConfig().e();
                    whcVar.dialog_id = nth.E(encryptedChat.id);
                    return whcVar;
                }
                if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionFlushHistory) {
                    pm.h3(new m1a(this, nth.E(encryptedChat.id), objArr2 == true ? 1 : 0));
                    return null;
                }
                if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionDeleteMessages) {
                    if (!decryptedMessageAction.random_ids.isEmpty()) {
                        this.h.addAll(tL_decryptedMessageService.action.random_ids);
                        return null;
                    }
                } else if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionReadMessages)) {
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNotifyLayer) {
                        a(encryptedChat, decryptedMessageAction.layer);
                        return null;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionRequestKey) {
                        long j6 = encryptedChat.exchange_id;
                        if (j6 != 0) {
                            if (j6 <= decryptedMessageAction.exchange_id) {
                                p(encryptedChat, null, j6);
                            } else if (n21.a) {
                                qe4.b("we already have request key with higher exchange_id");
                                return null;
                            }
                        }
                        byte[] bArr14 = new byte[256];
                        Utilities.b.nextBytes(bArr14);
                        wi7 messagesStorage2 = getMessagesStorage();
                        messagesStorage2.K();
                        BigInteger bigInteger = new BigInteger(1, messagesStorage2.y);
                        getMessagesStorage().K();
                        BigInteger modPow = BigInteger.valueOf(r5.H).modPow(new BigInteger(1, bArr14), bigInteger);
                        BigInteger bigInteger2 = new BigInteger(1, tL_decryptedMessageService.action.g_a);
                        if (!Utilities.x(bigInteger2, bigInteger)) {
                            p(encryptedChat, null, tL_decryptedMessageService.action.exchange_id);
                            return null;
                        }
                        byte[] byteArray = modPow.toByteArray();
                        if (byteArray.length > 256) {
                            byte[] bArr15 = new byte[256];
                            System.arraycopy(byteArray, 1, bArr15, 0, 256);
                            byteArray = bArr15;
                        }
                        byte[] byteArray2 = bigInteger2.modPow(new BigInteger(1, bArr14), bigInteger).toByteArray();
                        if (byteArray2.length <= 256) {
                            if (byteArray2.length < 256) {
                                bArr2 = new byte[256];
                                System.arraycopy(byteArray2, 0, bArr2, 256 - byteArray2.length, byteArray2.length);
                                for (int i13 = 0; i13 < 256 - byteArray2.length; i13++) {
                                    bArr2[i13] = 0;
                                }
                            }
                            byte[] n = Utilities.n(byteArray2);
                            byte[] bArr16 = new byte[8];
                            System.arraycopy(n, n.length - 8, bArr16, 0, 8);
                            encryptedChat.exchange_id = tL_decryptedMessageService.action.exchange_id;
                            encryptedChat.future_auth_key = byteArray2;
                            encryptedChat.future_key_fingerprint = Utilities.g(bArr16);
                            encryptedChat.g_a_or_b = byteArray;
                            getMessagesStorage().c2(encryptedChat);
                            q(encryptedChat, null);
                            return null;
                        }
                        bArr2 = new byte[256];
                        System.arraycopy(byteArray2, byteArray2.length - 256, bArr2, 0, 256);
                        byteArray2 = bArr2;
                        byte[] n2 = Utilities.n(byteArray2);
                        byte[] bArr162 = new byte[8];
                        System.arraycopy(n2, n2.length - 8, bArr162, 0, 8);
                        encryptedChat.exchange_id = tL_decryptedMessageService.action.exchange_id;
                        encryptedChat.future_auth_key = byteArray2;
                        encryptedChat.future_key_fingerprint = Utilities.g(bArr162);
                        encryptedChat.g_a_or_b = byteArray;
                        getMessagesStorage().c2(encryptedChat);
                        q(encryptedChat, null);
                        return null;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAcceptKey) {
                        if (encryptedChat.exchange_id != decryptedMessageAction.exchange_id) {
                            encryptedChat.future_auth_key = new byte[256];
                            encryptedChat.future_key_fingerprint = 0L;
                            encryptedChat.exchange_id = 0L;
                            getMessagesStorage().c2(encryptedChat);
                            p(encryptedChat, null, tL_decryptedMessageService.action.exchange_id);
                            return null;
                        }
                        wi7 messagesStorage3 = getMessagesStorage();
                        messagesStorage3.K();
                        BigInteger bigInteger3 = new BigInteger(1, messagesStorage3.y);
                        BigInteger bigInteger4 = new BigInteger(1, tL_decryptedMessageService.action.g_b);
                        if (!Utilities.x(bigInteger4, bigInteger3)) {
                            encryptedChat.future_auth_key = new byte[256];
                            encryptedChat.future_key_fingerprint = 0L;
                            encryptedChat.exchange_id = 0L;
                            getMessagesStorage().c2(encryptedChat);
                            p(encryptedChat, null, tL_decryptedMessageService.action.exchange_id);
                            return null;
                        }
                        byte[] byteArray3 = bigInteger4.modPow(new BigInteger(1, encryptedChat.a_or_b), bigInteger3).toByteArray();
                        if (byteArray3.length <= 256) {
                            if (byteArray3.length < 256) {
                                bArr = new byte[256];
                                System.arraycopy(byteArray3, 0, bArr, 256 - byteArray3.length, byteArray3.length);
                                for (int i14 = 0; i14 < 256 - byteArray3.length; i14++) {
                                    bArr[i14] = 0;
                                }
                            }
                            byte[] n3 = Utilities.n(byteArray3);
                            byte[] bArr17 = new byte[8];
                            System.arraycopy(n3, n3.length - 8, bArr17, 0, 8);
                            g = Utilities.g(bArr17);
                            if (tL_decryptedMessageService.action.key_fingerprint != g) {
                                encryptedChat.future_auth_key = byteArray3;
                                encryptedChat.future_key_fingerprint = g;
                                getMessagesStorage().c2(encryptedChat);
                                s(encryptedChat, null);
                                return null;
                            }
                            encryptedChat.future_auth_key = new byte[256];
                            encryptedChat.future_key_fingerprint = 0L;
                            encryptedChat.exchange_id = 0L;
                            getMessagesStorage().c2(encryptedChat);
                            p(encryptedChat, null, tL_decryptedMessageService.action.exchange_id);
                            return null;
                        }
                        bArr = new byte[256];
                        System.arraycopy(byteArray3, byteArray3.length - 256, bArr, 0, 256);
                        byteArray3 = bArr;
                        byte[] n32 = Utilities.n(byteArray3);
                        byte[] bArr172 = new byte[8];
                        System.arraycopy(n32, n32.length - 8, bArr172, 0, 8);
                        g = Utilities.g(bArr172);
                        if (tL_decryptedMessageService.action.key_fingerprint != g) {
                        }
                    } else {
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionCommitKey) {
                            if (encryptedChat.exchange_id == decryptedMessageAction.exchange_id) {
                                long j7 = encryptedChat.future_key_fingerprint;
                                if (j7 == decryptedMessageAction.key_fingerprint) {
                                    long j8 = encryptedChat.key_fingerprint;
                                    byte[] bArr18 = encryptedChat.auth_key;
                                    encryptedChat.key_fingerprint = j7;
                                    encryptedChat.auth_key = encryptedChat.future_auth_key;
                                    encryptedChat.key_create_date = getConnectionsManager().getCurrentTime();
                                    encryptedChat.future_auth_key = bArr18;
                                    encryptedChat.future_key_fingerprint = j8;
                                    encryptedChat.key_use_count_in = (short) 0;
                                    encryptedChat.key_use_count_out = (short) 0;
                                    encryptedChat.exchange_id = 0L;
                                    getMessagesStorage().c2(encryptedChat);
                                    v(encryptedChat, null);
                                    return null;
                                }
                            }
                            encryptedChat.future_auth_key = new byte[256];
                            encryptedChat.future_key_fingerprint = 0L;
                            encryptedChat.exchange_id = 0L;
                            getMessagesStorage().c2(encryptedChat);
                            p(encryptedChat, null, tL_decryptedMessageService.action.exchange_id);
                            return null;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAbortKey) {
                            if (encryptedChat.exchange_id == decryptedMessageAction.exchange_id) {
                                encryptedChat.future_auth_key = new byte[256];
                                encryptedChat.future_key_fingerprint = 0L;
                                encryptedChat.exchange_id = 0L;
                                getMessagesStorage().c2(encryptedChat);
                                return null;
                            }
                        } else if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNoop) && (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionResend) && (i2 = decryptedMessageAction.end_seq_no) >= (i3 = encryptedChat.in_seq_no) && i2 >= (i4 = decryptedMessageAction.start_seq_no)) {
                            if (i4 < i3) {
                                decryptedMessageAction.start_seq_no = i3;
                            } else {
                                i3 = i4;
                            }
                            long j9 = i3;
                            long j10 = i2;
                            long j11 = j10 - j9;
                            if (j9 >= 0 && j10 >= 0 && j10 < 2147483647L && j11 >= 0 && j11 <= 10000) {
                                getMessagesStorage().a.b(new k50((Object) this, j9, (TLObject) encryptedChat, j10, (byte) 15));
                                return null;
                            }
                        }
                    }
                } else if (!decryptedMessageAction.random_ids.isEmpty()) {
                    int currentTime = getConnectionsManager().getCurrentTime();
                    wi7 messagesStorage4 = getMessagesStorage();
                    messagesStorage4.a.b(new tg7(messagesStorage4, encryptedChat.id, tL_decryptedMessageService.action.random_ids, 1, currentTime, currentTime));
                    return null;
                }
            } else if (n21.a) {
                qe4.d("unknown message " + tLObject);
                return null;
            }
        } else if (n21.a) {
            qe4.d("unknown TLObject");
        }
        return null;
    }

    public final void m() {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return;
        }
        pm.h3(new r1a(this, new ArrayList(arrayList), (byte) 1));
        ArrayList arrayList2 = new ArrayList(arrayList);
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        if (!arrayList2.isEmpty()) {
            messagesStorage.a.b(new w51(messagesStorage, arrayList2, (byte) 2));
        }
        arrayList.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(c4d c4dVar, ConcurrentHashMap concurrentHashMap) {
        t1a t1aVar;
        long j;
        TLRPC.EncryptedChat encryptedChat;
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        TLRPC.EncryptedChat encryptedChat2 = c4dVar.chat;
        long E = nth.E(encryptedChat2.id);
        byte b = 0;
        TLRPC.EncryptedChat d1 = getMessagesController().d1(encryptedChat2.id, false);
        if ((encryptedChat2 instanceof TLRPC.TL_encryptedChatRequested) && d1 == null) {
            long j2 = encryptedChat2.participant_id;
            if (j2 == getUserConfig().e()) {
                j2 = encryptedChat2.admin_id;
            }
            s8d b2 = getMessagesController().b2(Long.valueOf(j2));
            if (b2 == null) {
                b2 = (s8d) concurrentHashMap.get(Long.valueOf(j2));
            }
            encryptedChat2.user_id = j2;
            evb evbVar = new evb();
            evbVar.id = E;
            evbVar.folder_id = encryptedChat2.folder_id;
            evbVar.unread_count = 0;
            evbVar.top_message = 0;
            evbVar.last_message_date = c4dVar.date;
            getMessagesController().k4(encryptedChat2, false);
            t1aVar = this;
            j = E;
            pm.h3(new bf2((Object) this, (Object) evbVar, E, (byte) 7));
            wi7 messagesStorage = t1aVar.getMessagesStorage();
            encryptedChat = encryptedChat2;
            messagesStorage.a.b(new h17(messagesStorage, encryptedChat, b2, evbVar, (byte) 11));
            int i = encryptedChat.id;
            SparseArray sparseArray = t1aVar.e;
            if (sparseArray.get(i) == null) {
                sparseArray.put(encryptedChat.id, encryptedChat);
                u9e u9eVar = new u9e();
                u9eVar.random_length = 256;
                wi7 messagesStorage2 = t1aVar.getMessagesStorage();
                messagesStorage2.K();
                u9eVar.version = messagesStorage2.x;
                t1aVar.getConnectionsManager().sendRequest(u9eVar, new p1a(t1aVar, encryptedChat, b));
            }
        } else {
            t1aVar = this;
            j = E;
            encryptedChat = encryptedChat2;
            if (!(encryptedChat instanceof TLRPC.TL_encryptedChat)) {
                if (d1 != null) {
                    encryptedChat.user_id = d1.user_id;
                    encryptedChat.auth_key = d1.auth_key;
                    encryptedChat.key_create_date = d1.key_create_date;
                    encryptedChat.key_use_count_in = d1.key_use_count_in;
                    encryptedChat.key_use_count_out = d1.key_use_count_out;
                    encryptedChat.ttl = d1.ttl;
                    encryptedChat.seq_in = d1.seq_in;
                    encryptedChat.seq_out = d1.seq_out;
                    encryptedChat.admin_id = d1.admin_id;
                    encryptedChat.mtproto_seq = d1.mtproto_seq;
                }
                pm.h3(new yy8(t1aVar, d1, encryptedChat, (byte) 24));
            } else if ((d1 instanceof TLRPC.TL_encryptedChatWaiting) && ((bArr = d1.auth_key) == null || bArr.length == 1)) {
                encryptedChat.a_or_b = d1.a_or_b;
                encryptedChat.user_id = d1.user_id;
                wi7 messagesStorage3 = t1aVar.getMessagesStorage();
                messagesStorage3.K();
                BigInteger bigInteger = new BigInteger(1, messagesStorage3.y);
                BigInteger bigInteger2 = new BigInteger(1, encryptedChat.g_a_or_b);
                if (Utilities.x(bigInteger2, bigInteger)) {
                    byte[] byteArray = bigInteger2.modPow(new BigInteger(1, encryptedChat.a_or_b), bigInteger).toByteArray();
                    if (byteArray.length > 256) {
                        bArr2 = new byte[256];
                        System.arraycopy(byteArray, byteArray.length - 256, bArr2, 0, 256);
                    } else {
                        if (byteArray.length < 256) {
                            bArr2 = new byte[256];
                            System.arraycopy(byteArray, 0, bArr2, 256 - byteArray.length, byteArray.length);
                            for (int i2 = 0; i2 < 256 - byteArray.length; i2++) {
                                bArr2[i2] = 0;
                            }
                        }
                        byte[] n = Utilities.n(byteArray);
                        bArr3 = new byte[8];
                        System.arraycopy(n, n.length - 8, bArr3, 0, 8);
                        if (encryptedChat.key_fingerprint != Utilities.g(bArr3)) {
                            encryptedChat.auth_key = byteArray;
                            encryptedChat.key_create_date = t1aVar.getConnectionsManager().getCurrentTime();
                            encryptedChat.seq_in = -2;
                            encryptedChat.seq_out = 1;
                            t1aVar.getMessagesStorage().c2(encryptedChat);
                            t1aVar.getMessagesController().k4(encryptedChat, false);
                            int i3 = encryptedChat.id;
                            SparseArray sparseArray2 = t1aVar.c;
                            ArrayList arrayList = (ArrayList) sparseArray2.get(i3);
                            if (arrayList != null) {
                                t1aVar.getMessagesController().c4(arrayList, null, null, false, 0);
                                sparseArray2.remove(encryptedChat.id);
                            }
                            pm.h3(new n1a(t1aVar, encryptedChat, b));
                        } else {
                            TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = new TLRPC.TL_encryptedChatDiscarded();
                            tL_encryptedChatDiscarded.id = encryptedChat.id;
                            tL_encryptedChatDiscarded.user_id = encryptedChat.user_id;
                            tL_encryptedChatDiscarded.auth_key = encryptedChat.auth_key;
                            tL_encryptedChatDiscarded.key_create_date = encryptedChat.key_create_date;
                            tL_encryptedChatDiscarded.key_use_count_in = encryptedChat.key_use_count_in;
                            tL_encryptedChatDiscarded.key_use_count_out = encryptedChat.key_use_count_out;
                            tL_encryptedChatDiscarded.seq_in = encryptedChat.seq_in;
                            tL_encryptedChatDiscarded.seq_out = encryptedChat.seq_out;
                            tL_encryptedChatDiscarded.admin_id = encryptedChat.admin_id;
                            tL_encryptedChatDiscarded.mtproto_seq = encryptedChat.mtproto_seq;
                            t1aVar.getMessagesStorage().c2(tL_encryptedChatDiscarded);
                            pm.h3(new o1a(t1aVar, tL_encryptedChatDiscarded, b));
                            t1aVar.f(encryptedChat.id, false);
                        }
                    }
                    byteArray = bArr2;
                    byte[] n2 = Utilities.n(byteArray);
                    bArr3 = new byte[8];
                    System.arraycopy(n2, n2.length - 8, bArr3, 0, 8);
                    if (encryptedChat.key_fingerprint != Utilities.g(bArr3)) {
                    }
                } else {
                    t1aVar.f(encryptedChat.id, false);
                }
            } else if (d1 == null && t1aVar.n) {
                t1aVar.f.add(c4dVar);
            }
        }
        if ((encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) && encryptedChat.history_deleted) {
            pm.h3(new m1a(t1aVar, j, (byte) 3));
        }
    }

    public final void o(TLRPC.EncryptedChat encryptedChat) {
        byte[] bArr = new byte[256];
        Utilities.b.nextBytes(bArr);
        getMessagesStorage().K();
        BigInteger valueOf = BigInteger.valueOf(r2.H);
        BigInteger bigInteger = new BigInteger(1, bArr);
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage.y)).toByteArray();
        if (byteArray.length > 256) {
            byte[] bArr2 = new byte[256];
            System.arraycopy(byteArray, 1, bArr2, 0, 256);
            byteArray = bArr2;
        }
        getSendMessagesHelper().getClass();
        encryptedChat.exchange_id = hba.D();
        encryptedChat.a_or_b = bArr;
        encryptedChat.g_a = byteArray;
        getMessagesStorage().c2(encryptedChat);
        x(encryptedChat, null);
    }

    public final void p(TLRPC.EncryptedChat encryptedChat, fac facVar, long j) {
        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
            TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
            if (facVar != null) {
                tL_decryptedMessageService.action = facVar.action.encryptedAction;
            } else {
                TLRPC.TL_decryptedMessageActionAbortKey tL_decryptedMessageActionAbortKey = new TLRPC.TL_decryptedMessageActionAbortKey();
                tL_decryptedMessageService.action = tL_decryptedMessageActionAbortKey;
                tL_decryptedMessageActionAbortKey.exchange_id = j;
                facVar = d(encryptedChat, tL_decryptedMessageActionAbortKey);
            }
            fac facVar2 = facVar;
            tL_decryptedMessageService.random_id = facVar2.random_id;
            j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
        }
    }

    public final void q(TLRPC.EncryptedChat encryptedChat, fac facVar) {
        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
            TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
            if (facVar != null) {
                tL_decryptedMessageService.action = facVar.action.encryptedAction;
            } else {
                TLRPC.TL_decryptedMessageActionAcceptKey tL_decryptedMessageActionAcceptKey = new TLRPC.TL_decryptedMessageActionAcceptKey();
                tL_decryptedMessageService.action = tL_decryptedMessageActionAcceptKey;
                tL_decryptedMessageActionAcceptKey.exchange_id = encryptedChat.exchange_id;
                tL_decryptedMessageActionAcceptKey.key_fingerprint = encryptedChat.future_key_fingerprint;
                tL_decryptedMessageActionAcceptKey.g_b = encryptedChat.g_a_or_b;
                facVar = d(encryptedChat, tL_decryptedMessageActionAcceptKey);
            }
            fac facVar2 = facVar;
            tL_decryptedMessageService.random_id = facVar2.random_id;
            j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
        }
    }

    public final void r(TLRPC.EncryptedChat encryptedChat, fac facVar) {
        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
            TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
            if (facVar != null) {
                tL_decryptedMessageService.action = facVar.action.encryptedAction;
            } else {
                TLRPC.TL_decryptedMessageActionFlushHistory tL_decryptedMessageActionFlushHistory = new TLRPC.TL_decryptedMessageActionFlushHistory();
                tL_decryptedMessageService.action = tL_decryptedMessageActionFlushHistory;
                facVar = d(encryptedChat, tL_decryptedMessageActionFlushHistory);
            }
            fac facVar2 = facVar;
            tL_decryptedMessageService.random_id = facVar2.random_id;
            j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
        }
    }

    public final void s(TLRPC.EncryptedChat encryptedChat, fac facVar) {
        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
            TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
            if (facVar != null) {
                tL_decryptedMessageService.action = facVar.action.encryptedAction;
            } else {
                TLRPC.TL_decryptedMessageActionCommitKey tL_decryptedMessageActionCommitKey = new TLRPC.TL_decryptedMessageActionCommitKey();
                tL_decryptedMessageService.action = tL_decryptedMessageActionCommitKey;
                tL_decryptedMessageActionCommitKey.exchange_id = encryptedChat.exchange_id;
                tL_decryptedMessageActionCommitKey.key_fingerprint = encryptedChat.future_key_fingerprint;
                facVar = d(encryptedChat, tL_decryptedMessageActionCommitKey);
            }
            fac facVar2 = facVar;
            tL_decryptedMessageService.random_id = facVar2.random_id;
            j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
        }
    }

    public final void t(TLRPC.EncryptedChat encryptedChat, ArrayList arrayList, fac facVar) {
        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
            TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
            if (facVar != null) {
                tL_decryptedMessageService.action = facVar.action.encryptedAction;
            } else {
                TLRPC.TL_decryptedMessageActionDeleteMessages tL_decryptedMessageActionDeleteMessages = new TLRPC.TL_decryptedMessageActionDeleteMessages();
                tL_decryptedMessageService.action = tL_decryptedMessageActionDeleteMessages;
                tL_decryptedMessageActionDeleteMessages.random_ids = arrayList;
                facVar = d(encryptedChat, tL_decryptedMessageActionDeleteMessages);
            }
            fac facVar2 = facVar;
            tL_decryptedMessageService.random_id = facVar2.random_id;
            j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
        }
    }

    public final void u(TLRPC.EncryptedChat encryptedChat, ArrayList arrayList, fac facVar) {
        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
            TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
            if (facVar != null) {
                tL_decryptedMessageService.action = facVar.action.encryptedAction;
            } else {
                TLRPC.TL_decryptedMessageActionReadMessages tL_decryptedMessageActionReadMessages = new TLRPC.TL_decryptedMessageActionReadMessages();
                tL_decryptedMessageService.action = tL_decryptedMessageActionReadMessages;
                tL_decryptedMessageActionReadMessages.random_ids = arrayList;
                facVar = d(encryptedChat, tL_decryptedMessageActionReadMessages);
            }
            fac facVar2 = facVar;
            tL_decryptedMessageService.random_id = facVar2.random_id;
            j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
        }
    }

    public final void v(TLRPC.EncryptedChat encryptedChat, fac facVar) {
        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
            TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
            if (facVar != null) {
                tL_decryptedMessageService.action = facVar.action.encryptedAction;
            } else {
                TLRPC.TL_decryptedMessageActionNoop tL_decryptedMessageActionNoop = new TLRPC.TL_decryptedMessageActionNoop();
                tL_decryptedMessageService.action = tL_decryptedMessageActionNoop;
                facVar = d(encryptedChat, tL_decryptedMessageActionNoop);
            }
            fac facVar2 = facVar;
            tL_decryptedMessageService.random_id = facVar2.random_id;
            j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
        }
    }

    public final void w(TLRPC.EncryptedChat encryptedChat, fac facVar) {
        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
            Integer valueOf = Integer.valueOf(encryptedChat.id);
            ArrayList arrayList = this.a;
            if (arrayList.contains(valueOf)) {
                return;
            }
            arrayList.add(Integer.valueOf(encryptedChat.id));
            TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
            if (facVar != null) {
                tL_decryptedMessageService.action = facVar.action.encryptedAction;
            } else {
                TLRPC.TL_decryptedMessageActionNotifyLayer tL_decryptedMessageActionNotifyLayer = new TLRPC.TL_decryptedMessageActionNotifyLayer();
                tL_decryptedMessageService.action = tL_decryptedMessageActionNotifyLayer;
                tL_decryptedMessageActionNotifyLayer.layer = ws7.g2;
                facVar = d(encryptedChat, tL_decryptedMessageActionNotifyLayer);
            }
            fac facVar2 = facVar;
            tL_decryptedMessageService.random_id = facVar2.random_id;
            j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
        }
    }

    public final void x(TLRPC.EncryptedChat encryptedChat, fac facVar) {
        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
            TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
            if (facVar != null) {
                tL_decryptedMessageService.action = facVar.action.encryptedAction;
            } else {
                TLRPC.TL_decryptedMessageActionRequestKey tL_decryptedMessageActionRequestKey = new TLRPC.TL_decryptedMessageActionRequestKey();
                tL_decryptedMessageService.action = tL_decryptedMessageActionRequestKey;
                tL_decryptedMessageActionRequestKey.exchange_id = encryptedChat.exchange_id;
                tL_decryptedMessageActionRequestKey.g_a = encryptedChat.g_a;
                facVar = d(encryptedChat, tL_decryptedMessageActionRequestKey);
            }
            fac facVar2 = facVar;
            tL_decryptedMessageService.random_id = facVar2.random_id;
            j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
        }
    }

    public final void y(TLRPC.EncryptedChat encryptedChat, int i, int i2, fac facVar) {
        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
            int i3 = encryptedChat.id;
            SparseArray sparseArray = this.d;
            SparseIntArray sparseIntArray = (SparseIntArray) sparseArray.get(i3);
            if (sparseIntArray == null) {
                sparseIntArray = new SparseIntArray();
                sparseArray.put(encryptedChat.id, sparseIntArray);
            } else if (sparseIntArray.indexOfKey(i) >= 0) {
                return;
            }
            sparseIntArray.put(i, i2);
            TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
            if (facVar != null) {
                tL_decryptedMessageService.action = facVar.action.encryptedAction;
            } else {
                TLRPC.TL_decryptedMessageActionResend tL_decryptedMessageActionResend = new TLRPC.TL_decryptedMessageActionResend();
                tL_decryptedMessageService.action = tL_decryptedMessageActionResend;
                tL_decryptedMessageActionResend.start_seq_no = i;
                tL_decryptedMessageActionResend.end_seq_no = i2;
                facVar = d(encryptedChat, tL_decryptedMessageActionResend);
            }
            fac facVar2 = facVar;
            tL_decryptedMessageService.random_id = facVar2.random_id;
            j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
        }
    }

    public final void z(TLRPC.EncryptedChat encryptedChat, fac facVar) {
        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
            TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
            if (facVar != null) {
                tL_decryptedMessageService.action = facVar.action.encryptedAction;
            } else {
                TLRPC.TL_decryptedMessageActionSetMessageTTL tL_decryptedMessageActionSetMessageTTL = new TLRPC.TL_decryptedMessageActionSetMessageTTL();
                tL_decryptedMessageService.action = tL_decryptedMessageActionSetMessageTTL;
                tL_decryptedMessageActionSetMessageTTL.ttl_seconds = encryptedChat.ttl;
                facVar = d(encryptedChat, tL_decryptedMessageActionSetMessageTTL);
                z77 z77Var = new z77(this.currentAccount, facVar, false, false);
                z77Var.k.send_state = 1;
                z77Var.Y1 = true;
                getMessagesController().E5(0, facVar.dialog_id, zo6.t(z77Var));
                getNotificationCenter().k(ws7.r, new Object[0]);
            }
            fac facVar2 = facVar;
            tL_decryptedMessageService.random_id = facVar2.random_id;
            j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
        }
    }
}
