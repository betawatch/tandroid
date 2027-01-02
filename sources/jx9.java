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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jx9 extends ih0 {
    public static volatile jx9[] r = new jx9[4];
    public final ArrayList a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final ArrayList f;
    public final ArrayList h;
    public boolean n;

    public jx9(int i) {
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
        nf3 N = nf3.N(i, z4, bArr, bArr2);
        Utilities.c(nativeByteBuffer.buffer, (byte[]) N.b, (byte[]) N.c, false, false, 24, nativeByteBuffer.limit() - 24);
        int readInt32 = nativeByteBuffer.readInt32(false);
        if (i == 2) {
            int i2 = z4 ? 8 : 0;
            ByteBuffer byteBuffer = nativeByteBuffer.buffer;
            if (!Utilities.d(bArr2, Utilities.q(bArr, i2 + 88, byteBuffer, 24, byteBuffer.limit()), 8)) {
                if (z2) {
                    Utilities.c(nativeByteBuffer.buffer, (byte[]) N.b, (byte[]) N.c, true, false, 24, nativeByteBuffer.limit() - 24);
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
                xc4.g(e, true);
                r6.limit(limit2);
                r6.position(position);
                bArr3 = new byte[20];
            }
            r6 = bArr3.length - 16;
            if (!Utilities.d(bArr2, bArr3, r6)) {
                if (z2) {
                    Utilities.c(nativeByteBuffer.buffer, (byte[]) N.b, (byte[]) N.c, true, false, 24, nativeByteBuffer.limit() - 24);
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

    public static jx9 i(int i) {
        jx9 jx9Var;
        jx9 jx9Var2 = r[i];
        if (jx9Var2 != null) {
            return jx9Var2;
        }
        synchronized (jx9.class) {
            jx9Var = r[i];
            if (jx9Var == null) {
                jx9[] jx9VarArr = r;
                jx9 jx9Var3 = new jx9(i);
                jx9VarArr[i] = jx9Var3;
                jx9Var = jx9Var3;
            }
        }
        return jx9Var;
    }

    public final void A(Activity activity, w8d w8dVar) {
        if (w8dVar == null || activity == null) {
            return;
        }
        if (getMessagesController().B2()) {
            kzg.b(this.currentAccount);
            return;
        }
        this.n = true;
        bf bfVar = new bf(3, null, activity);
        z9e z9eVar = new z9e();
        z9eVar.random_length = 256;
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        z9eVar.version = messagesStorage.x;
        bfVar.setOnCancelListener(new ju0(this, getConnectionsManager().sendRequest(z9eVar, new cv0((Object) this, (Object) activity, (Object) bfVar, (Object) w8dVar, (byte) 17), 2), (byte) 8));
        try {
            bfVar.show();
        } catch (Exception unused) {
        }
    }

    public final void a(eub eubVar, int i) {
        int Z0 = pm.Z0(eubVar.layer);
        if (i <= Z0) {
            return;
        }
        byte b = 0;
        if (eubVar.key_hash.length == 16) {
            try {
                byte[] o = Utilities.o(r1.length, eubVar.auth_key, 0);
                byte[] bArr = new byte[36];
                System.arraycopy(eubVar.key_hash, 0, bArr, 0, 16);
                System.arraycopy(o, 0, bArr, 16, 20);
                eubVar.key_hash = bArr;
                getMessagesStorage().c2(eubVar);
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        eubVar.layer = (eubVar.layer & 65535) | (i << 16);
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ge7(messagesStorage, eubVar, (byte) 2));
        if (Z0 < 151) {
            w(eubVar, null);
        }
        pm.h3(new cx9(this, eubVar, b));
    }

    public final void b(eub eubVar, ArrayList arrayList) {
        boolean z;
        ix9 ix9Var;
        mqb mqbVar;
        int i;
        int i2;
        int i3 = eubVar.id;
        SparseArray sparseArray = this.b;
        ArrayList arrayList2 = (ArrayList) sparseArray.get(i3);
        if (arrayList2 != null) {
            Collections.sort(arrayList2, new et9((byte) 3));
            boolean z2 = false;
            while (true) {
                z = true;
                if (arrayList2.size() <= 0 || !((i = (mqbVar = (ix9Var = (ix9) arrayList2.get(0)).b).out_seq_no) == (i2 = eubVar.seq_in) || i2 == i - 2)) {
                    break;
                }
                this.a(eubVar, mqbVar.layer);
                mqb mqbVar2 = ix9Var.b;
                eubVar.seq_in = mqbVar2.out_seq_no;
                eubVar.in_seq_no = mqbVar2.in_seq_no;
                arrayList2.remove(0);
                if (ix9Var.e == 2) {
                    eubVar.mtproto_seq = Math.min(eubVar.mtproto_seq, eubVar.seq_in);
                }
                jx9 jx9Var = this;
                eub eubVar2 = eubVar;
                a9c l = jx9Var.l(eubVar2, ix9Var.c, ix9Var.a, ix9Var.b.message, ix9Var.d);
                if (l != null) {
                    arrayList.add(l);
                }
                z2 = true;
                this = jx9Var;
                eubVar = eubVar2;
            }
            jx9 jx9Var2 = this;
            eub eubVar3 = eubVar;
            if (arrayList2.isEmpty()) {
                sparseArray.remove(eubVar3.id);
            }
            if (z2) {
                hg7 messagesStorage = jx9Var2.getMessagesStorage();
                messagesStorage.a.b(new pq6((Object) messagesStorage, (Object) eubVar3, z, (byte) 4));
            }
        }
    }

    public final ogc c(int i, int i2, int i3, long j, eub eubVar) {
        ogc ogcVar = new ogc();
        TLRPC.TL_messageEncryptedAction tL_messageEncryptedAction = new TLRPC.TL_messageEncryptedAction();
        ogcVar.action = tL_messageEncryptedAction;
        tL_messageEncryptedAction.encryptedAction = new cqb();
        ogcVar.action.encryptedAction.random_ids.add(Long.valueOf(j));
        ogcVar.id = i;
        ogcVar.local_id = i;
        umc umcVar = new umc();
        ogcVar.from_id = umcVar;
        umcVar.user_id = getUserConfig().e();
        ogcVar.unread = true;
        ogcVar.out = true;
        ogcVar.flags = 256;
        ogcVar.dialog_id = pth.E(eubVar.id);
        ogcVar.send_state = 1;
        ogcVar.seq_in = i3;
        ogcVar.seq_out = i2;
        ogcVar.peer_id = new umc();
        long j2 = eubVar.participant_id;
        long e = getUserConfig().e();
        ylc ylcVar = ogcVar.peer_id;
        if (j2 == e) {
            ylcVar.user_id = eubVar.admin_id;
        } else {
            ylcVar.user_id = eubVar.participant_id;
        }
        ogcVar.date = 0;
        ogcVar.random_id = j;
        return ogcVar;
    }

    public final ogc d(eub eubVar, ypb ypbVar) {
        ogc ogcVar = new ogc();
        TLRPC.TL_messageEncryptedAction tL_messageEncryptedAction = new TLRPC.TL_messageEncryptedAction();
        ogcVar.action = tL_messageEncryptedAction;
        tL_messageEncryptedAction.encryptedAction = ypbVar;
        int i = getUserConfig().i();
        ogcVar.id = i;
        ogcVar.local_id = i;
        umc umcVar = new umc();
        ogcVar.from_id = umcVar;
        umcVar.user_id = getUserConfig().e();
        ogcVar.unread = true;
        ogcVar.out = true;
        ogcVar.flags = 256;
        ogcVar.dialog_id = pth.E(eubVar.id);
        ogcVar.peer_id = new umc();
        ogcVar.send_state = 1;
        long j = eubVar.participant_id;
        long e = getUserConfig().e();
        ylc ylcVar = ogcVar.peer_id;
        if (j == e) {
            ylcVar.user_id = eubVar.admin_id;
        } else {
            ylcVar.user_id = eubVar.participant_id;
        }
        if ((ypbVar instanceof jqb) || (ypbVar instanceof kqb)) {
            ogcVar.date = getConnectionsManager().getCurrentTime();
        } else {
            ogcVar.date = 0;
        }
        getSendMessagesHelper().getClass();
        ogcVar.random_id = u6a.D();
        getUserConfig().u(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(ogcVar);
        getMessagesStorage().p1(arrayList, false, true, true, 0, false, 0, 0L);
        return ogcVar;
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
                tm6.c(nativeByteBuffer, z);
            } catch (Exception e3) {
                e = e3;
                xc4.g(e, true);
                j = getMessagesStorage().B(nativeByteBuffer);
                t8e t8eVar = new t8e();
                t8eVar.chat_id = i;
                t8eVar.delete_history = z;
                getConnectionsManager().sendRequest(t8eVar, new ju2(this, j, (byte) 6));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        }
        t8e t8eVar2 = new t8e();
        t8eVar2.chat_id = i;
        t8eVar2.delete_history = z;
        getConnectionsManager().sendRequest(t8eVar2, new ju2(this, j, (byte) 6));
    }

    public final void f(int i, boolean z) {
        e(i, 0L, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x020e, code lost:
    
        if ((((erb) r12).action instanceof fqb) != false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList g(uub uubVar) {
        boolean z;
        boolean z2;
        byte[] bArr;
        byte b;
        byte b2;
        int i;
        SparseArray sparseArray = this.c;
        SparseArray sparseArray2 = this.b;
        eub d1 = getMessagesController().d1(uubVar.chat_id, true);
        if (d1 == null || (d1 instanceof gub)) {
            return null;
        }
        try {
            try {
                if (d1 instanceof mub) {
                    ArrayList arrayList = (ArrayList) sparseArray.get(d1.id);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        sparseArray.put(d1.id, arrayList);
                    }
                    j5d j5dVar = new j5d();
                    j5dVar.message = uubVar;
                    arrayList.add(j5dVar);
                    return null;
                }
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(uubVar.bytes.length);
                nativeByteBuffer.writeBytes(uubVar.bytes);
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
                            xc4.g(e, z);
                            return null;
                        }
                    }
                    TLObject TLdeserialize = TLClassStore.Instance().TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(false), false);
                    nativeByteBuffer.reuse();
                    if (!z3) {
                        d1.key_use_count_in = (short) (d1.key_use_count_in + 1);
                    }
                    if (TLdeserialize instanceof mqb) {
                        mqb mqbVar = (mqb) TLdeserialize;
                        if (d1.seq_in == 0 && d1.seq_out == 0) {
                            if (d1.admin_id == getUserConfig().e()) {
                                d1.seq_out = 1;
                                d1.seq_in = -2;
                            } else {
                                d1.seq_in = -1;
                            }
                        }
                        if (mqbVar.random_bytes.length < 15) {
                            if (!i21.a) {
                                return null;
                            }
                            xc4.d("got random bytes less than needed");
                            return null;
                        }
                        if (i21.a) {
                            xc4.b("current chat in_seq = " + d1.seq_in + " out_seq = " + d1.seq_out);
                            xc4.b("got message with in_seq = " + mqbVar.in_seq_no + " out_seq = " + mqbVar.out_seq_no);
                        }
                        int i2 = mqbVar.out_seq_no;
                        int i3 = d1.seq_in;
                        if (i2 <= i3) {
                            return null;
                        }
                        if (b2 == 1 && (i = d1.mtproto_seq) != 0 && i2 >= i) {
                            return null;
                        }
                        byte b3 = 4;
                        if (i3 != i2 - b) {
                            if (i21.a) {
                                xc4.d("got hole");
                            }
                            y(d1, d1.seq_in + b, mqbVar.out_seq_no - b, null);
                            ArrayList arrayList2 = (ArrayList) sparseArray2.get(d1.id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                sparseArray2.put(d1.id, arrayList2);
                            }
                            if (arrayList2.size() < 4) {
                                ix9 ix9Var = new ix9();
                                ix9Var.b = mqbVar;
                                ix9Var.c = uubVar.file;
                                ix9Var.a = uubVar.date;
                                ix9Var.d = z3;
                                ix9Var.e = b2;
                                arrayList2.add(ix9Var);
                                return null;
                            }
                            sparseArray2.remove(d1.id);
                            gub gubVar = new gub();
                            gubVar.id = d1.id;
                            gubVar.user_id = d1.user_id;
                            gubVar.auth_key = d1.auth_key;
                            gubVar.key_create_date = d1.key_create_date;
                            gubVar.key_use_count_in = d1.key_use_count_in;
                            gubVar.key_use_count_out = d1.key_use_count_out;
                            gubVar.seq_in = d1.seq_in;
                            gubVar.seq_out = d1.seq_out;
                            pm.h3(new fx9(this, gubVar, (byte) 1));
                            f(d1.id, false);
                            return null;
                        }
                        if (b2 == b) {
                            d1.mtproto_seq = Math.min(d1.mtproto_seq, i3);
                        }
                        a(d1, mqbVar.layer);
                        d1.seq_in = mqbVar.out_seq_no;
                        d1.in_seq_no = mqbVar.in_seq_no;
                        hg7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new pq6((Object) messagesStorage, (Object) d1, true, b3));
                        TLdeserialize = mqbVar.message;
                    } else if (TLdeserialize instanceof erb) {
                    }
                    ArrayList arrayList3 = new ArrayList();
                    a9c l = l(d1, uubVar.file, uubVar.date, TLdeserialize, z3);
                    if (l != null) {
                        arrayList3.add(l);
                    }
                    b(d1, arrayList3);
                    return arrayList3;
                }
                nativeByteBuffer.reuse();
                if (i21.a) {
                    xc4.d(String.format("fingerprint mismatch %x", Long.valueOf(readInt64)));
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

    public final void j(xpb xpbVar, a9c a9cVar, eub eubVar, kzb kzbVar, String str, n57 n57Var) {
        if (xpbVar == null || eubVar.auth_key == null || (eubVar instanceof jub) || (eubVar instanceof mub)) {
            return;
        }
        getSendMessagesHelper().e0(a9cVar, false);
        Utilities.d.b(new lb7((Object) this, (Object) eubVar, (Object) xpbVar, (Object) a9cVar, (Object) kzbVar, (Object) n57Var, (Object) str, (byte) 16));
    }

    public final void k(TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia, k6a k6aVar) {
        for (int i = 0; i < tL_messages_sendEncryptedMultiMedia.files.size(); i++) {
            j(tL_messages_sendEncryptedMultiMedia.messages.get(i), (a9c) k6aVar.z.get(i), k6aVar.n, tL_messages_sendEncryptedMultiMedia.files.get(i), (String) k6aVar.B.get(i), (n57) k6aVar.x.get(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:287:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x07de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a9c l(eub eubVar, qub qubVar, int i, TLObject tLObject, boolean z) {
        iqb iqbVar;
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        long g;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        qnc vncVar;
        byte[] bArr5;
        qnc vncVar2;
        byte[] bArr6;
        if (tLObject != null) {
            long j = eubVar.admin_id;
            if (j == getUserConfig().e()) {
                j = eubVar.participant_id;
            }
            if (eubVar.exchange_id == 0 && eubVar.future_key_fingerprint == 0 && eubVar.key_use_count_in >= 120) {
                o(eubVar);
            }
            long j2 = eubVar.exchange_id;
            Object[] objArr = 0;
            if (j2 == 0 && eubVar.future_key_fingerprint != 0 && !z) {
                eubVar.future_auth_key = new byte[256];
                eubVar.future_key_fingerprint = 0L;
                getMessagesStorage().c2(eubVar);
            } else if (j2 != 0 && z) {
                eubVar.key_fingerprint = eubVar.future_key_fingerprint;
                eubVar.auth_key = eubVar.future_auth_key;
                eubVar.key_create_date = getConnectionsManager().getCurrentTime();
                eubVar.future_auth_key = new byte[256];
                eubVar.future_key_fingerprint = 0L;
                eubVar.key_use_count_in = (short) 0;
                eubVar.key_use_count_out = (short) 0;
                eubVar.exchange_id = 0L;
                getMessagesStorage().c2(eubVar);
            }
            if (tLObject instanceof drb) {
                drb drbVar = (drb) tLObject;
                TLRPC.TL_message_secret tL_message_secret = new TLRPC.TL_message_secret();
                tL_message_secret.ttl = drbVar.ttl;
                tL_message_secret.entities = drbVar.entities;
                tL_message_secret.message = drbVar.message;
                tL_message_secret.date = i;
                int i5 = getUserConfig().i();
                tL_message_secret.id = i5;
                tL_message_secret.local_id = i5;
                tL_message_secret.silent = drbVar.silent;
                getUserConfig().u(false);
                umc umcVar = new umc();
                tL_message_secret.from_id = umcVar;
                umcVar.user_id = j;
                umc umcVar2 = new umc();
                tL_message_secret.peer_id = umcVar2;
                umcVar2.user_id = getUserConfig().e();
                tL_message_secret.random_id = drbVar.random_id;
                tL_message_secret.unread = true;
                tL_message_secret.flags = 768;
                String str = drbVar.via_bot_name;
                if (str != null && str.length() > 0) {
                    tL_message_secret.via_bot_name = drbVar.via_bot_name;
                    tL_message_secret.flags |= 2048;
                }
                long j3 = drbVar.grouped_id;
                if (j3 != 0) {
                    tL_message_secret.grouped_id = j3;
                    tL_message_secret.flags |= 131072;
                }
                tL_message_secret.dialog_id = pth.E(eubVar.id);
                if (drbVar.reply_to_random_id != 0) {
                    bgc bgcVar = new bgc();
                    tL_message_secret.reply_to = bgcVar;
                    bgcVar.reply_to_random_id = drbVar.reply_to_random_id;
                    tL_message_secret.flags |= 8;
                }
                nqb nqbVar = drbVar.media;
                if (nqbVar == null || (nqbVar instanceof uqb)) {
                    tL_message_secret.media = new nec();
                } else if (nqbVar instanceof crb) {
                    ifc ifcVar = new ifc();
                    tL_message_secret.media = ifcVar;
                    ifcVar.webpage = new TLRPC.TL_webPageUrlPending();
                    tL_message_secret.media.webpage.url = drbVar.media.url;
                } else {
                    if (nqbVar instanceof qqb) {
                        gec gecVar = new gec();
                        tL_message_secret.media = gecVar;
                        nqb nqbVar2 = drbVar.media;
                        gecVar.last_name = nqbVar2.last_name;
                        gecVar.first_name = nqbVar2.first_name;
                        gecVar.phone_number = nqbVar2.phone_number;
                        gecVar.user_id = nqbVar2.user_id;
                        gecVar.vcard = "";
                    } else if (nqbVar instanceof wqb) {
                        pec pecVar = new pec();
                        tL_message_secret.media = pecVar;
                        pecVar.geo = new fwb();
                        dwb dwbVar = tL_message_secret.media.geo;
                        nqb nqbVar3 = drbVar.media;
                        dwbVar.lat = nqbVar3.lat;
                        dwbVar._long = nqbVar3._long;
                    } else if (nqbVar instanceof xqb) {
                        byte[] bArr7 = nqbVar.key;
                        if (bArr7 != null && bArr7.length == 32 && (bArr6 = nqbVar.iv) != null && bArr6.length == 32) {
                            zec zecVar = new zec();
                            tL_message_secret.media = zecVar;
                            zecVar.flags |= 3;
                            if (TextUtils.isEmpty(tL_message_secret.message)) {
                                String str2 = drbVar.media.caption;
                                tL_message_secret.message = str2 != null ? str2 : "";
                            }
                            tL_message_secret.media.photo = new TLRPC.TL_photo();
                            TLRPC.Photo photo = tL_message_secret.media.photo;
                            photo.file_reference = new byte[0];
                            photo.date = tL_message_secret.date;
                            nqb nqbVar4 = drbVar.media;
                            byte[] bArr8 = ((xqb) nqbVar4).thumb;
                            if (bArr8 != null && bArr8.length != 0 && bArr8.length <= 6000 && nqbVar4.thumb_w <= 100 && nqbVar4.thumb_h <= 100) {
                                rnc rncVar = new rnc();
                                nqb nqbVar5 = drbVar.media;
                                rncVar.w = nqbVar5.thumb_w;
                                rncVar.h = nqbVar5.thumb_h;
                                rncVar.bytes = bArr8;
                                rncVar.type = "s";
                                rncVar.location = new TLRPC.TL_fileLocationUnavailable();
                                tL_message_secret.media.photo.sizes.add(rncVar);
                            }
                            int i6 = tL_message_secret.ttl;
                            if (i6 != 0) {
                                fec fecVar = tL_message_secret.media;
                                fecVar.ttl_seconds = i6;
                                fecVar.flags |= 4;
                            }
                            ync yncVar = new ync();
                            nqb nqbVar6 = drbVar.media;
                            yncVar.w = nqbVar6.w;
                            yncVar.h = nqbVar6.h;
                            yncVar.type = "x";
                            yncVar.size = (int) qubVar.size;
                            TLRPC.TL_fileEncryptedLocation tL_fileEncryptedLocation = new TLRPC.TL_fileEncryptedLocation();
                            yncVar.location = tL_fileEncryptedLocation;
                            nqb nqbVar7 = drbVar.media;
                            tL_fileEncryptedLocation.key = nqbVar7.key;
                            tL_fileEncryptedLocation.iv = nqbVar7.iv;
                            tL_fileEncryptedLocation.dc_id = qubVar.dc_id;
                            tL_fileEncryptedLocation.volume_id = qubVar.id;
                            tL_fileEncryptedLocation.secret = qubVar.access_hash;
                            tL_fileEncryptedLocation.local_id = qubVar.key_fingerprint;
                            tL_message_secret.media.photo.sizes.add(yncVar);
                        }
                    } else if (nqbVar instanceof arb) {
                        byte[] bArr9 = nqbVar.key;
                        if (bArr9 != null && bArr9.length == 32 && (bArr5 = nqbVar.iv) != null && bArr5.length == 32) {
                            kec kecVar = new kec();
                            tL_message_secret.media = kecVar;
                            kecVar.flags |= 3;
                            kecVar.document = new TLRPC.TL_documentEncrypted();
                            dsb dsbVar = tL_message_secret.media.document;
                            nqb nqbVar8 = drbVar.media;
                            dsbVar.key = nqbVar8.key;
                            dsbVar.iv = nqbVar8.iv;
                            dsbVar.dc_id = qubVar.dc_id;
                            if (TextUtils.isEmpty(tL_message_secret.message)) {
                                String str3 = drbVar.media.caption;
                                tL_message_secret.message = str3 != null ? str3 : "";
                            }
                            dsb dsbVar2 = tL_message_secret.media.document;
                            dsbVar2.date = i;
                            dsbVar2.size = qubVar.size;
                            dsbVar2.id = qubVar.id;
                            dsbVar2.access_hash = qubVar.access_hash;
                            nqb nqbVar9 = drbVar.media;
                            String str4 = nqbVar9.mime_type;
                            dsbVar2.mime_type = str4;
                            if (str4 == null) {
                                dsbVar2.mime_type = "video/mp4";
                            }
                            byte[] bArr10 = ((arb) nqbVar9).thumb;
                            if (bArr10 == null || bArr10.length == 0 || bArr10.length > 6000 || nqbVar9.thumb_w > 100 || nqbVar9.thumb_h > 100) {
                                vncVar2 = new vnc();
                                vncVar2.type = "s";
                            } else {
                                vncVar2 = new rnc();
                                vncVar2.bytes = bArr10;
                                nqb nqbVar10 = drbVar.media;
                                vncVar2.w = nqbVar10.thumb_w;
                                vncVar2.h = nqbVar10.thumb_h;
                                vncVar2.type = "s";
                                vncVar2.location = new TLRPC.TL_fileLocationUnavailable();
                            }
                            tL_message_secret.media.document.thumbs.add(vncVar2);
                            tL_message_secret.media.document.flags |= 1;
                            qsb qsbVar = new qsb((byte) 0);
                            nqb nqbVar11 = drbVar.media;
                            qsbVar.w = nqbVar11.w;
                            qsbVar.h = nqbVar11.h;
                            qsbVar.duration = nqbVar11.duration;
                            qsbVar.supports_streaming = false;
                            tL_message_secret.media.document.attributes.add(qsbVar);
                            int i7 = tL_message_secret.ttl;
                            if (i7 != 0) {
                                fec fecVar2 = tL_message_secret.media;
                                fecVar2.ttl_seconds = i7;
                                fecVar2.flags |= 4;
                                tL_message_secret.ttl = Math.max(drbVar.media.duration + 1, i7);
                            }
                        }
                    } else if (nqbVar instanceof rqb) {
                        byte[] bArr11 = nqbVar.key;
                        if (bArr11 != null && bArr11.length == 32 && (bArr4 = nqbVar.iv) != null && bArr4.length == 32) {
                            kec kecVar2 = new kec();
                            tL_message_secret.media = kecVar2;
                            kecVar2.flags |= 3;
                            if (TextUtils.isEmpty(tL_message_secret.message)) {
                                String str5 = drbVar.media.caption;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                tL_message_secret.message = str5;
                            }
                            tL_message_secret.media.document = new TLRPC.TL_documentEncrypted();
                            dsb dsbVar3 = tL_message_secret.media.document;
                            dsbVar3.id = qubVar.id;
                            dsbVar3.access_hash = qubVar.access_hash;
                            dsbVar3.date = i;
                            nqb nqbVar12 = drbVar.media;
                            dsbVar3.mime_type = nqbVar12.mime_type;
                            if (nqbVar12 instanceof tqb) {
                                jsb jsbVar = new jsb();
                                jsbVar.file_name = drbVar.media.file_name;
                                tL_message_secret.media.document.attributes.add(jsbVar);
                            } else {
                                dsbVar3.attributes = nqbVar12.attributes;
                            }
                            if (tL_message_secret.ttl > 0) {
                                int size = tL_message_secret.media.document.attributes.size();
                                for (int i8 = 0; i8 < size; i8++) {
                                    esb esbVar = tL_message_secret.media.document.attributes.get(i8);
                                    if ((esbVar instanceof gsb) || (esbVar instanceof psb)) {
                                        tL_message_secret.ttl = (int) Math.max(esbVar.duration + 1.0d, tL_message_secret.ttl);
                                        break;
                                    }
                                }
                                tL_message_secret.ttl = Math.max(drbVar.media.duration + 1, tL_message_secret.ttl);
                            }
                            dsb dsbVar4 = tL_message_secret.media.document;
                            long j4 = drbVar.media.size;
                            long j5 = qubVar.size;
                            if (j4 != 0) {
                                j5 = Math.min(j4, j5);
                            }
                            dsbVar4.size = j5;
                            dsb dsbVar5 = tL_message_secret.media.document;
                            nqb nqbVar13 = drbVar.media;
                            dsbVar5.key = nqbVar13.key;
                            dsbVar5.iv = nqbVar13.iv;
                            String str6 = dsbVar5.mime_type;
                            if (str6 == null) {
                                dsbVar5.mime_type = "";
                            } else if ("application/x-tgsticker".equals(str6) || "application/x-tgsdice".equals(tL_message_secret.media.document.mime_type)) {
                                tL_message_secret.media.document.mime_type = "application/x-bad_tgsticker";
                            }
                            byte[] bArr12 = ((rqb) drbVar.media).thumb;
                            if (bArr12 == null || bArr12.length == 0 || bArr12.length > 20000) {
                                vncVar = new vnc();
                                vncVar.type = "s";
                            } else {
                                vncVar = new rnc();
                                vncVar.bytes = bArr12;
                                nqb nqbVar14 = drbVar.media;
                                vncVar.w = nqbVar14.thumb_w;
                                vncVar.h = nqbVar14.thumb_h;
                                vncVar.type = "s";
                                vncVar.location = new TLRPC.TL_fileLocationUnavailable();
                            }
                            tL_message_secret.media.document.thumbs.add(vncVar);
                            dsb dsbVar6 = tL_message_secret.media.document;
                            dsbVar6.flags |= 1;
                            dsbVar6.dc_id = qubVar.dc_id;
                            if (n57.f5(tL_message_secret) || n57.w4(tL_message_secret)) {
                                tL_message_secret.media_unread = true;
                            }
                        }
                    } else if (nqbVar instanceof vqb) {
                        kec kecVar3 = new kec();
                        tL_message_secret.media = kecVar3;
                        kecVar3.flags |= 3;
                        tL_message_secret.message = "";
                        kecVar3.document = new rsb();
                        dsb dsbVar7 = tL_message_secret.media.document;
                        nqb nqbVar15 = drbVar.media;
                        dsbVar7.id = nqbVar15.id;
                        dsbVar7.access_hash = nqbVar15.access_hash;
                        dsbVar7.file_reference = new byte[0];
                        dsbVar7.date = nqbVar15.date;
                        dsbVar7.attributes = nqbVar15.attributes;
                        dsbVar7.mime_type = nqbVar15.mime_type;
                        dsbVar7.dc_id = nqbVar15.dc_id;
                        dsbVar7.size = nqbVar15.size;
                        dsbVar7.thumbs.add(((vqb) nqbVar15).thumb);
                        dsb dsbVar8 = tL_message_secret.media.document;
                        dsbVar8.flags |= 1;
                        if (dsbVar8.mime_type == null) {
                            dsbVar8.mime_type = "";
                        }
                        if (n57.X2(tL_message_secret)) {
                            tL_message_secret.stickerVerified = 0;
                            getMediaDataController().r2(tL_message_secret, true);
                        }
                    } else if (nqbVar instanceof oqb) {
                        byte[] bArr13 = nqbVar.key;
                        if (bArr13 != null && bArr13.length == 32 && (bArr3 = nqbVar.iv) != null && bArr3.length == 32) {
                            kec kecVar4 = new kec();
                            tL_message_secret.media = kecVar4;
                            kecVar4.flags |= 3;
                            kecVar4.document = new TLRPC.TL_documentEncrypted();
                            dsb dsbVar9 = tL_message_secret.media.document;
                            nqb nqbVar16 = drbVar.media;
                            dsbVar9.key = nqbVar16.key;
                            dsbVar9.iv = nqbVar16.iv;
                            dsbVar9.id = qubVar.id;
                            dsbVar9.access_hash = qubVar.access_hash;
                            dsbVar9.date = i;
                            dsbVar9.size = qubVar.size;
                            dsbVar9.dc_id = qubVar.dc_id;
                            dsbVar9.mime_type = nqbVar16.mime_type;
                            if (TextUtils.isEmpty(tL_message_secret.message)) {
                                String str7 = drbVar.media.caption;
                                tL_message_secret.message = str7 != null ? str7 : "";
                            }
                            dsb dsbVar10 = tL_message_secret.media.document;
                            if (dsbVar10.mime_type == null) {
                                dsbVar10.mime_type = "audio/ogg";
                            }
                            gsb gsbVar = new gsb();
                            gsbVar.duration = drbVar.media.duration;
                            gsbVar.voice = true;
                            tL_message_secret.media.document.attributes.add(gsbVar);
                            int i9 = tL_message_secret.ttl;
                            if (i9 != 0) {
                                tL_message_secret.ttl = Math.max(drbVar.media.duration + 1, i9);
                            }
                            if (tL_message_secret.media.document.thumbs.isEmpty()) {
                                vnc vncVar3 = new vnc();
                                vncVar3.type = "s";
                                tL_message_secret.media.document.thumbs.add(vncVar3);
                            }
                        }
                    } else if (nqbVar instanceof zqb) {
                        gfc gfcVar = new gfc();
                        tL_message_secret.media = gfcVar;
                        gfcVar.geo = new fwb();
                        fec fecVar3 = tL_message_secret.media;
                        dwb dwbVar2 = fecVar3.geo;
                        nqb nqbVar17 = drbVar.media;
                        dwbVar2.lat = nqbVar17.lat;
                        dwbVar2._long = nqbVar17._long;
                        fecVar3.title = nqbVar17.title;
                        fecVar3.address = nqbVar17.address;
                        fecVar3.provider = nqbVar17.provider;
                        fecVar3.venue_id = nqbVar17.venue_id;
                        fecVar3.venue_type = "";
                    }
                }
                int i10 = tL_message_secret.ttl;
                if (i10 != 0) {
                    fec fecVar4 = tL_message_secret.media;
                    if (fecVar4.ttl_seconds == 0) {
                        fecVar4.ttl_seconds = i10;
                        fecVar4.flags |= 4;
                    }
                }
                String str8 = tL_message_secret.message;
                if (str8 != null) {
                    tL_message_secret.message = str8.replace((char) 8238, ' ');
                }
                return tL_message_secret;
            }
            if (tLObject instanceof erb) {
                erb erbVar = (erb) tLObject;
                ypb ypbVar = erbVar.action;
                if ((ypbVar instanceof kqb) || (ypbVar instanceof jqb)) {
                    ogc ogcVar = new ogc();
                    ypb ypbVar2 = erbVar.action;
                    if (ypbVar2 instanceof kqb) {
                        kqb kqbVar = (kqb) ypbVar2;
                        TLRPC.TL_messageEncryptedAction tL_messageEncryptedAction = new TLRPC.TL_messageEncryptedAction();
                        ogcVar.action = tL_messageEncryptedAction;
                        int i11 = kqbVar.ttl_seconds;
                        if (i11 < 0 || i11 > 31536000) {
                            kqbVar.ttl_seconds = 31536000;
                            i11 = 31536000;
                        }
                        eubVar.ttl = i11;
                        tL_messageEncryptedAction.encryptedAction = erbVar.action;
                        hg7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new ge7(messagesStorage, eubVar, (byte) 1));
                    } else {
                        TLRPC.TL_messageEncryptedAction tL_messageEncryptedAction2 = new TLRPC.TL_messageEncryptedAction();
                        ogcVar.action = tL_messageEncryptedAction2;
                        tL_messageEncryptedAction2.encryptedAction = erbVar.action;
                    }
                    int i12 = getUserConfig().i();
                    ogcVar.id = i12;
                    ogcVar.local_id = i12;
                    getUserConfig().u(false);
                    ogcVar.unread = true;
                    ogcVar.flags = 256;
                    ogcVar.date = i;
                    umc umcVar3 = new umc();
                    ogcVar.from_id = umcVar3;
                    umcVar3.user_id = j;
                    umc umcVar4 = new umc();
                    ogcVar.peer_id = umcVar4;
                    umcVar4.user_id = getUserConfig().e();
                    ogcVar.dialog_id = pth.E(eubVar.id);
                    return ogcVar;
                }
                if (ypbVar instanceof dqb) {
                    pm.h3(new dx9(this, pth.E(eubVar.id), objArr == true ? 1 : 0));
                    return null;
                }
                if (ypbVar instanceof cqb) {
                    if (!ypbVar.random_ids.isEmpty()) {
                        this.h.addAll(erbVar.action.random_ids);
                        return null;
                    }
                } else if (!(ypbVar instanceof gqb)) {
                    if (ypbVar instanceof fqb) {
                        a(eubVar, ((fqb) ypbVar).layer);
                        return null;
                    }
                    if (ypbVar instanceof hqb) {
                        long j6 = eubVar.exchange_id;
                        if (j6 != 0) {
                            if (j6 <= ypbVar.exchange_id) {
                                p(eubVar, null, j6);
                            } else if (i21.a) {
                                xc4.b("we already have request key with higher exchange_id");
                                return null;
                            }
                        }
                        byte[] bArr14 = new byte[256];
                        Utilities.b.nextBytes(bArr14);
                        hg7 messagesStorage2 = getMessagesStorage();
                        messagesStorage2.K();
                        BigInteger bigInteger = new BigInteger(1, messagesStorage2.y);
                        getMessagesStorage().K();
                        BigInteger modPow = BigInteger.valueOf(r5.H).modPow(new BigInteger(1, bArr14), bigInteger);
                        BigInteger bigInteger2 = new BigInteger(1, ((hqb) erbVar.action).g_a);
                        if (!Utilities.x(bigInteger2, bigInteger)) {
                            p(eubVar, null, erbVar.action.exchange_id);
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
                            eubVar.exchange_id = erbVar.action.exchange_id;
                            eubVar.future_auth_key = byteArray2;
                            eubVar.future_key_fingerprint = Utilities.g(bArr16);
                            eubVar.g_a_or_b = byteArray;
                            getMessagesStorage().c2(eubVar);
                            q(eubVar, null);
                            return null;
                        }
                        bArr2 = new byte[256];
                        System.arraycopy(byteArray2, byteArray2.length - 256, bArr2, 0, 256);
                        byteArray2 = bArr2;
                        byte[] n2 = Utilities.n(byteArray2);
                        byte[] bArr162 = new byte[8];
                        System.arraycopy(n2, n2.length - 8, bArr162, 0, 8);
                        eubVar.exchange_id = erbVar.action.exchange_id;
                        eubVar.future_auth_key = byteArray2;
                        eubVar.future_key_fingerprint = Utilities.g(bArr162);
                        eubVar.g_a_or_b = byteArray;
                        getMessagesStorage().c2(eubVar);
                        q(eubVar, null);
                        return null;
                    }
                    if (ypbVar instanceof aqb) {
                        if (eubVar.exchange_id != ypbVar.exchange_id) {
                            eubVar.future_auth_key = new byte[256];
                            eubVar.future_key_fingerprint = 0L;
                            eubVar.exchange_id = 0L;
                            getMessagesStorage().c2(eubVar);
                            p(eubVar, null, erbVar.action.exchange_id);
                            return null;
                        }
                        hg7 messagesStorage3 = getMessagesStorage();
                        messagesStorage3.K();
                        BigInteger bigInteger3 = new BigInteger(1, messagesStorage3.y);
                        BigInteger bigInteger4 = new BigInteger(1, ((aqb) erbVar.action).g_b);
                        if (!Utilities.x(bigInteger4, bigInteger3)) {
                            eubVar.future_auth_key = new byte[256];
                            eubVar.future_key_fingerprint = 0L;
                            eubVar.exchange_id = 0L;
                            getMessagesStorage().c2(eubVar);
                            p(eubVar, null, erbVar.action.exchange_id);
                            return null;
                        }
                        byte[] byteArray3 = bigInteger4.modPow(new BigInteger(1, eubVar.a_or_b), bigInteger3).toByteArray();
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
                            if (erbVar.action.key_fingerprint != g) {
                                eubVar.future_auth_key = byteArray3;
                                eubVar.future_key_fingerprint = g;
                                getMessagesStorage().c2(eubVar);
                                s(eubVar, null);
                                return null;
                            }
                            eubVar.future_auth_key = new byte[256];
                            eubVar.future_key_fingerprint = 0L;
                            eubVar.exchange_id = 0L;
                            getMessagesStorage().c2(eubVar);
                            p(eubVar, null, erbVar.action.exchange_id);
                            return null;
                        }
                        bArr = new byte[256];
                        System.arraycopy(byteArray3, byteArray3.length - 256, bArr, 0, 256);
                        byteArray3 = bArr;
                        byte[] n32 = Utilities.n(byteArray3);
                        byte[] bArr172 = new byte[8];
                        System.arraycopy(n32, n32.length - 8, bArr172, 0, 8);
                        g = Utilities.g(bArr172);
                        if (erbVar.action.key_fingerprint != g) {
                        }
                    } else {
                        if (ypbVar instanceof bqb) {
                            if (eubVar.exchange_id == ypbVar.exchange_id) {
                                long j7 = eubVar.future_key_fingerprint;
                                if (j7 == ypbVar.key_fingerprint) {
                                    long j8 = eubVar.key_fingerprint;
                                    byte[] bArr18 = eubVar.auth_key;
                                    eubVar.key_fingerprint = j7;
                                    eubVar.auth_key = eubVar.future_auth_key;
                                    eubVar.key_create_date = getConnectionsManager().getCurrentTime();
                                    eubVar.future_auth_key = bArr18;
                                    eubVar.future_key_fingerprint = j8;
                                    eubVar.key_use_count_in = (short) 0;
                                    eubVar.key_use_count_out = (short) 0;
                                    eubVar.exchange_id = 0L;
                                    getMessagesStorage().c2(eubVar);
                                    v(eubVar, null);
                                    return null;
                                }
                            }
                            eubVar.future_auth_key = new byte[256];
                            eubVar.future_key_fingerprint = 0L;
                            eubVar.exchange_id = 0L;
                            getMessagesStorage().c2(eubVar);
                            p(eubVar, null, erbVar.action.exchange_id);
                            return null;
                        }
                        if (ypbVar instanceof zpb) {
                            if (eubVar.exchange_id == ypbVar.exchange_id) {
                                eubVar.future_auth_key = new byte[256];
                                eubVar.future_key_fingerprint = 0L;
                                eubVar.exchange_id = 0L;
                                getMessagesStorage().c2(eubVar);
                                return null;
                            }
                        } else if (!(ypbVar instanceof eqb) && (ypbVar instanceof iqb) && (i2 = (iqbVar = (iqb) ypbVar).end_seq_no) >= (i3 = eubVar.in_seq_no) && i2 >= (i4 = iqbVar.start_seq_no)) {
                            if (i4 < i3) {
                                iqbVar.start_seq_no = i3;
                            } else {
                                i3 = i4;
                            }
                            long j9 = i3;
                            long j10 = i2;
                            long j11 = j10 - j9;
                            if (j9 >= 0 && j10 >= 0 && j10 < 2147483647L && j11 >= 0 && j11 <= 10000) {
                                getMessagesStorage().a.b(new j50((Object) this, j9, (TLObject) eubVar, j10, (byte) 15));
                                return null;
                            }
                        }
                    }
                } else if (!ypbVar.random_ids.isEmpty()) {
                    int currentTime = getConnectionsManager().getCurrentTime();
                    hg7 messagesStorage4 = getMessagesStorage();
                    messagesStorage4.a.b(new ee7(messagesStorage4, eubVar.id, erbVar.action.random_ids, 1, currentTime, currentTime));
                    return null;
                }
            } else if (i21.a) {
                xc4.d("unknown message " + tLObject);
                return null;
            }
        } else if (i21.a) {
            xc4.d("unknown TLObject");
        }
        return null;
    }

    public final void m() {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return;
        }
        pm.h3(new hx9(this, new ArrayList(arrayList), (byte) 1));
        ArrayList arrayList2 = new ArrayList(arrayList);
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        if (!arrayList2.isEmpty()) {
            messagesStorage.a.b(new q51(messagesStorage, arrayList2, (byte) 2));
        }
        arrayList.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(g4d g4dVar, ConcurrentHashMap concurrentHashMap) {
        jx9 jx9Var;
        long j;
        eub eubVar;
        byte[] bArr;
        byte[] bArr2;
        eub eubVar2 = g4dVar.chat;
        long E = pth.E(eubVar2.id);
        byte b = 0;
        eub d1 = getMessagesController().d1(eubVar2.id, false);
        if ((eubVar2 instanceof jub) && d1 == null) {
            long j2 = eubVar2.participant_id;
            if (j2 == getUserConfig().e()) {
                j2 = eubVar2.admin_id;
            }
            w8d b2 = getMessagesController().b2(Long.valueOf(j2));
            if (b2 == null) {
                b2 = (w8d) concurrentHashMap.get(Long.valueOf(j2));
            }
            eubVar2.user_id = j2;
            yrb yrbVar = new yrb();
            yrbVar.id = E;
            yrbVar.folder_id = ((jub) eubVar2).folder_id;
            yrbVar.unread_count = 0;
            yrbVar.top_message = 0;
            yrbVar.last_message_date = g4dVar.date;
            getMessagesController().k4(eubVar2, false);
            jx9Var = this;
            j = E;
            pm.h3(new ge2((Object) this, (Object) yrbVar, E, (byte) 7));
            hg7 messagesStorage = jx9Var.getMessagesStorage();
            eubVar = eubVar2;
            messagesStorage.a.b(new az6(messagesStorage, eubVar, b2, yrbVar, (byte) 11));
            int i = eubVar.id;
            SparseArray sparseArray = jx9Var.e;
            if (sparseArray.get(i) == null) {
                sparseArray.put(eubVar.id, eubVar);
                z9e z9eVar = new z9e();
                z9eVar.random_length = 256;
                hg7 messagesStorage2 = jx9Var.getMessagesStorage();
                messagesStorage2.K();
                z9eVar.version = messagesStorage2.x;
                jx9Var.getConnectionsManager().sendRequest(z9eVar, new ex9(jx9Var, eubVar, b));
            }
        } else {
            jx9Var = this;
            j = E;
            eubVar = eubVar2;
            if (eubVar instanceof fub) {
                if (d1 instanceof mub) {
                    byte[] bArr3 = d1.auth_key;
                    byte b3 = 1;
                    if (bArr3 == null || bArr3.length == 1) {
                        eubVar.a_or_b = d1.a_or_b;
                        eubVar.user_id = d1.user_id;
                        hg7 messagesStorage3 = jx9Var.getMessagesStorage();
                        messagesStorage3.K();
                        BigInteger bigInteger = new BigInteger(1, messagesStorage3.y);
                        BigInteger bigInteger2 = new BigInteger(1, eubVar.g_a_or_b);
                        if (Utilities.x(bigInteger2, bigInteger)) {
                            byte[] byteArray = bigInteger2.modPow(new BigInteger(1, eubVar.a_or_b), bigInteger).toByteArray();
                            if (byteArray.length > 256) {
                                bArr = new byte[256];
                                System.arraycopy(byteArray, byteArray.length - 256, bArr, 0, 256);
                            } else {
                                if (byteArray.length < 256) {
                                    bArr = new byte[256];
                                    System.arraycopy(byteArray, 0, bArr, 256 - byteArray.length, byteArray.length);
                                    for (int i2 = 0; i2 < 256 - byteArray.length; i2++) {
                                        bArr[i2] = 0;
                                    }
                                }
                                byte[] n = Utilities.n(byteArray);
                                bArr2 = new byte[8];
                                System.arraycopy(n, n.length - 8, bArr2, 0, 8);
                                if (eubVar.key_fingerprint != Utilities.g(bArr2)) {
                                    eubVar.auth_key = byteArray;
                                    eubVar.key_create_date = jx9Var.getConnectionsManager().getCurrentTime();
                                    eubVar.seq_in = -2;
                                    eubVar.seq_out = 1;
                                    jx9Var.getMessagesStorage().c2(eubVar);
                                    jx9Var.getMessagesController().k4(eubVar, false);
                                    int i3 = eubVar.id;
                                    SparseArray sparseArray2 = jx9Var.c;
                                    ArrayList arrayList = (ArrayList) sparseArray2.get(i3);
                                    if (arrayList != null) {
                                        jx9Var.getMessagesController().c4(arrayList, null, null, false, 0);
                                        sparseArray2.remove(eubVar.id);
                                    }
                                    pm.h3(new cx9(jx9Var, eubVar, b3));
                                } else {
                                    gub gubVar = new gub();
                                    gubVar.id = eubVar.id;
                                    gubVar.user_id = eubVar.user_id;
                                    gubVar.auth_key = eubVar.auth_key;
                                    gubVar.key_create_date = eubVar.key_create_date;
                                    gubVar.key_use_count_in = eubVar.key_use_count_in;
                                    gubVar.key_use_count_out = eubVar.key_use_count_out;
                                    gubVar.seq_in = eubVar.seq_in;
                                    gubVar.seq_out = eubVar.seq_out;
                                    gubVar.admin_id = eubVar.admin_id;
                                    gubVar.mtproto_seq = eubVar.mtproto_seq;
                                    jx9Var.getMessagesStorage().c2(gubVar);
                                    pm.h3(new fx9(jx9Var, gubVar, b));
                                    jx9Var.f(eubVar.id, false);
                                }
                            }
                            byteArray = bArr;
                            byte[] n2 = Utilities.n(byteArray);
                            bArr2 = new byte[8];
                            System.arraycopy(n2, n2.length - 8, bArr2, 0, 8);
                            if (eubVar.key_fingerprint != Utilities.g(bArr2)) {
                            }
                        } else {
                            jx9Var.f(eubVar.id, false);
                        }
                    }
                }
                if (d1 == null && jx9Var.n) {
                    jx9Var.f.add(g4dVar);
                }
            } else {
                if (d1 != null) {
                    eubVar.user_id = d1.user_id;
                    eubVar.auth_key = d1.auth_key;
                    eubVar.key_create_date = d1.key_create_date;
                    eubVar.key_use_count_in = d1.key_use_count_in;
                    eubVar.key_use_count_out = d1.key_use_count_out;
                    eubVar.ttl = d1.ttl;
                    eubVar.seq_in = d1.seq_in;
                    eubVar.seq_out = d1.seq_out;
                    eubVar.admin_id = d1.admin_id;
                    eubVar.mtproto_seq = d1.mtproto_seq;
                }
                pm.h3(new qv8(jx9Var, d1, eubVar, (byte) 24));
            }
        }
        if ((eubVar instanceof gub) && ((gub) eubVar).history_deleted) {
            pm.h3(new dx9(jx9Var, j, (byte) 3));
        }
    }

    public final void o(eub eubVar) {
        byte[] bArr = new byte[256];
        Utilities.b.nextBytes(bArr);
        getMessagesStorage().K();
        BigInteger valueOf = BigInteger.valueOf(r2.H);
        BigInteger bigInteger = new BigInteger(1, bArr);
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage.y)).toByteArray();
        if (byteArray.length > 256) {
            byte[] bArr2 = new byte[256];
            System.arraycopy(byteArray, 1, bArr2, 0, 256);
            byteArray = bArr2;
        }
        getSendMessagesHelper().getClass();
        eubVar.exchange_id = u6a.D();
        eubVar.a_or_b = bArr;
        eubVar.g_a = byteArray;
        getMessagesStorage().c2(eubVar);
        x(eubVar, null);
    }

    public final void p(eub eubVar, a9c a9cVar, long j) {
        if (eubVar instanceof fub) {
            erb erbVar = new erb();
            if (a9cVar != null) {
                erbVar.action = a9cVar.action.encryptedAction;
            } else {
                zpb zpbVar = new zpb();
                erbVar.action = zpbVar;
                zpbVar.exchange_id = j;
                a9cVar = d(eubVar, zpbVar);
            }
            a9c a9cVar2 = a9cVar;
            erbVar.random_id = a9cVar2.random_id;
            j(erbVar, a9cVar2, eubVar, null, null, null);
        }
    }

    public final void q(eub eubVar, a9c a9cVar) {
        if (eubVar instanceof fub) {
            xpb erbVar = new erb();
            if (a9cVar != null) {
                erbVar.action = a9cVar.action.encryptedAction;
            } else {
                aqb aqbVar = new aqb();
                aqbVar.exchange_id = eubVar.exchange_id;
                aqbVar.key_fingerprint = eubVar.future_key_fingerprint;
                aqbVar.g_b = eubVar.g_a_or_b;
                erbVar.action = aqbVar;
                a9cVar = d(eubVar, aqbVar);
            }
            a9c a9cVar2 = a9cVar;
            erbVar.random_id = a9cVar2.random_id;
            j(erbVar, a9cVar2, eubVar, null, null, null);
        }
    }

    public final void r(eub eubVar, a9c a9cVar) {
        if (eubVar instanceof fub) {
            erb erbVar = new erb();
            if (a9cVar != null) {
                erbVar.action = a9cVar.action.encryptedAction;
            } else {
                dqb dqbVar = new dqb();
                erbVar.action = dqbVar;
                a9cVar = d(eubVar, dqbVar);
            }
            a9c a9cVar2 = a9cVar;
            erbVar.random_id = a9cVar2.random_id;
            j(erbVar, a9cVar2, eubVar, null, null, null);
        }
    }

    public final void s(eub eubVar, a9c a9cVar) {
        if (eubVar instanceof fub) {
            erb erbVar = new erb();
            if (a9cVar != null) {
                erbVar.action = a9cVar.action.encryptedAction;
            } else {
                bqb bqbVar = new bqb();
                erbVar.action = bqbVar;
                bqbVar.exchange_id = eubVar.exchange_id;
                bqbVar.key_fingerprint = eubVar.future_key_fingerprint;
                a9cVar = d(eubVar, bqbVar);
            }
            a9c a9cVar2 = a9cVar;
            erbVar.random_id = a9cVar2.random_id;
            j(erbVar, a9cVar2, eubVar, null, null, null);
        }
    }

    public final void t(eub eubVar, ArrayList arrayList, a9c a9cVar) {
        if (eubVar instanceof fub) {
            erb erbVar = new erb();
            if (a9cVar != null) {
                erbVar.action = a9cVar.action.encryptedAction;
            } else {
                cqb cqbVar = new cqb();
                erbVar.action = cqbVar;
                cqbVar.random_ids = arrayList;
                a9cVar = d(eubVar, cqbVar);
            }
            a9c a9cVar2 = a9cVar;
            erbVar.random_id = a9cVar2.random_id;
            j(erbVar, a9cVar2, eubVar, null, null, null);
        }
    }

    public final void u(eub eubVar, ArrayList arrayList, a9c a9cVar) {
        if (eubVar instanceof fub) {
            erb erbVar = new erb();
            if (a9cVar != null) {
                erbVar.action = a9cVar.action.encryptedAction;
            } else {
                gqb gqbVar = new gqb();
                erbVar.action = gqbVar;
                gqbVar.random_ids = arrayList;
                a9cVar = d(eubVar, gqbVar);
            }
            a9c a9cVar2 = a9cVar;
            erbVar.random_id = a9cVar2.random_id;
            j(erbVar, a9cVar2, eubVar, null, null, null);
        }
    }

    public final void v(eub eubVar, a9c a9cVar) {
        if (eubVar instanceof fub) {
            erb erbVar = new erb();
            if (a9cVar != null) {
                erbVar.action = a9cVar.action.encryptedAction;
            } else {
                eqb eqbVar = new eqb();
                erbVar.action = eqbVar;
                a9cVar = d(eubVar, eqbVar);
            }
            a9c a9cVar2 = a9cVar;
            erbVar.random_id = a9cVar2.random_id;
            j(erbVar, a9cVar2, eubVar, null, null, null);
        }
    }

    public final void w(eub eubVar, a9c a9cVar) {
        if (eubVar instanceof fub) {
            Integer valueOf = Integer.valueOf(eubVar.id);
            ArrayList arrayList = this.a;
            if (arrayList.contains(valueOf)) {
                return;
            }
            arrayList.add(Integer.valueOf(eubVar.id));
            xpb erbVar = new erb();
            if (a9cVar != null) {
                erbVar.action = a9cVar.action.encryptedAction;
            } else {
                fqb fqbVar = new fqb();
                fqbVar.layer = jq7.g2;
                erbVar.action = fqbVar;
                a9cVar = d(eubVar, fqbVar);
            }
            a9c a9cVar2 = a9cVar;
            erbVar.random_id = a9cVar2.random_id;
            j(erbVar, a9cVar2, eubVar, null, null, null);
        }
    }

    public final void x(eub eubVar, a9c a9cVar) {
        if (eubVar instanceof fub) {
            xpb erbVar = new erb();
            if (a9cVar != null) {
                erbVar.action = a9cVar.action.encryptedAction;
            } else {
                hqb hqbVar = new hqb();
                hqbVar.exchange_id = eubVar.exchange_id;
                hqbVar.g_a = eubVar.g_a;
                erbVar.action = hqbVar;
                a9cVar = d(eubVar, hqbVar);
            }
            a9c a9cVar2 = a9cVar;
            erbVar.random_id = a9cVar2.random_id;
            j(erbVar, a9cVar2, eubVar, null, null, null);
        }
    }

    public final void y(eub eubVar, int i, int i2, a9c a9cVar) {
        if (eubVar instanceof fub) {
            int i3 = eubVar.id;
            SparseArray sparseArray = this.d;
            SparseIntArray sparseIntArray = (SparseIntArray) sparseArray.get(i3);
            if (sparseIntArray == null) {
                sparseIntArray = new SparseIntArray();
                sparseArray.put(eubVar.id, sparseIntArray);
            } else if (sparseIntArray.indexOfKey(i) >= 0) {
                return;
            }
            sparseIntArray.put(i, i2);
            xpb erbVar = new erb();
            if (a9cVar != null) {
                erbVar.action = a9cVar.action.encryptedAction;
            } else {
                iqb iqbVar = new iqb();
                iqbVar.start_seq_no = i;
                iqbVar.end_seq_no = i2;
                erbVar.action = iqbVar;
                a9cVar = d(eubVar, iqbVar);
            }
            a9c a9cVar2 = a9cVar;
            erbVar.random_id = a9cVar2.random_id;
            j(erbVar, a9cVar2, eubVar, null, null, null);
        }
    }

    public final void z(eub eubVar, a9c a9cVar) {
        if (eubVar instanceof fub) {
            xpb erbVar = new erb();
            if (a9cVar != null) {
                erbVar.action = a9cVar.action.encryptedAction;
            } else {
                kqb kqbVar = new kqb();
                kqbVar.ttl_seconds = eubVar.ttl;
                erbVar.action = kqbVar;
                a9cVar = d(eubVar, kqbVar);
                n57 n57Var = new n57(this.currentAccount, a9cVar, false, false);
                n57Var.k.send_state = 1;
                n57Var.Y1 = true;
                getMessagesController().E5(0, a9cVar.dialog_id, tm6.u(n57Var));
                getNotificationCenter().k(jq7.r, new Object[0]);
            }
            a9c a9cVar2 = a9cVar;
            erbVar.random_id = a9cVar2.random_id;
            j(erbVar, a9cVar2, eubVar, null, null, null);
        }
    }
}
