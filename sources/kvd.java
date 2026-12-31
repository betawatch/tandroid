// default package

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.AbstractSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class kvd {
    public static void a(fac facVar) {
        mfc mfcVar = facVar.media;
        if (mfcVar != null) {
            facVar.ttl = mfcVar.ttl_seconds;
            if (TextUtils.isEmpty(mfcVar.captionLegacy)) {
                return;
            }
            facVar.message = facVar.media.captionLegacy;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0067, code lost:
    
        if (r11.send_state != 3) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005d, code lost:
    
        if (r9 == r13) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006b, code lost:
    
        if (r11.legacy != false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(fac facVar, AbstractSerializedData abstractSerializedData, long j) {
        boolean z;
        boolean z2;
        bnc bncVar;
        mfc mfcVar = facVar.media;
        boolean z3 = (mfcVar == null || (mfcVar instanceof vfc) || (mfcVar instanceof ogc)) ? false : true;
        if (!TextUtils.isEmpty(facVar.message)) {
            mfc mfcVar2 = facVar.media;
            if (((mfcVar2 instanceof TLRPC.TL_messageMediaPhoto_old) || (mfcVar2 instanceof TLRPC.TL_messageMediaPhoto_layer68) || (mfcVar2 instanceof TLRPC.TL_messageMediaPhoto_layer74) || (mfcVar2 instanceof TLRPC.TL_messageMediaDocument_old) || (mfcVar2 instanceof TLRPC.TL_messageMediaDocument_layer68) || (mfcVar2 instanceof TLRPC.TL_messageMediaDocument_layer74)) && facVar.message.startsWith("-1")) {
                z = true;
                if (!facVar.out) {
                    bnc bncVar2 = facVar.peer_id;
                    if (bncVar2 != null && (bncVar = facVar.from_id) != null) {
                        long j2 = bncVar2.user_id;
                        if (j2 != 0) {
                            long j3 = bncVar.user_id;
                            if (j2 == j3) {
                            }
                        }
                    }
                }
                if (facVar.id >= 0) {
                    if (!z3) {
                    }
                }
                if (z3 && z) {
                    if (facVar.message.length() > 6 && facVar.message.charAt(2) == '_') {
                        HashMap<String, String> hashMap = new HashMap<>();
                        facVar.params = hashMap;
                        hashMap.put("ve", facVar.message);
                    }
                    if (facVar.params == null || facVar.message.length() == 2) {
                        facVar.message = "";
                    }
                }
                if (abstractSerializedData.remaining() > 0) {
                    String readString = abstractSerializedData.readString(false);
                    facVar.attachPath = readString;
                    if (readString != null) {
                        if (readString.startsWith("poll_with_media=")) {
                            facVar.attachPath = facVar.attachPath.substring(16);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((facVar.id < 0 || facVar.send_state == 3 || facVar.legacy || z2) && facVar.attachPath.startsWith("||")) {
                            String[] split = facVar.attachPath.split("\\|\\|");
                            if (split.length > 0) {
                                if (facVar.params == null) {
                                    facVar.params = new HashMap<>();
                                }
                                for (int i = 1; i < split.length - 1; i++) {
                                    String[] split2 = split[i].split("\\|=\\|");
                                    if (split2.length == 2) {
                                        String str = split2[0];
                                        String str2 = split2[1];
                                        if (z2 && str.startsWith("poll_attach_path_at_")) {
                                            try {
                                                sm8.j(facVar, str2, Integer.parseInt(str.substring(20)));
                                            } catch (Throwable unused) {
                                            }
                                        } else {
                                            facVar.params.put(str, str2);
                                        }
                                    }
                                }
                                facVar.attachPath = split[split.length - 1].trim();
                                if (facVar.legacy) {
                                    facVar.layer = Utilities.A(facVar.params.get("legacy_layer")).intValue();
                                }
                            }
                        } else {
                            facVar.attachPath = facVar.attachPath.trim();
                        }
                    }
                }
                if ((facVar.flags & 4) != 0 || facVar.id >= 0) {
                }
                facVar.fwd_msg_id = abstractSerializedData.readInt32(false);
                return;
            }
        }
        z = false;
        if (!facVar.out) {
        }
        if (facVar.id >= 0) {
        }
        if (z3) {
            if (facVar.message.length() > 6) {
                HashMap<String, String> hashMap2 = new HashMap<>();
                facVar.params = hashMap2;
                hashMap2.put("ve", facVar.message);
            }
            if (facVar.params == null) {
            }
            facVar.message = "";
        }
        if (abstractSerializedData.remaining() > 0) {
        }
        if ((facVar.flags & 4) != 0) {
        }
    }

    public static void c(fac facVar, OutputSerializedData outputSerializedData) {
        HashMap<String, String> hashMap;
        HashMap<String, String> hashMap2;
        a.l();
        boolean z = true;
        if ((facVar instanceof TLRPC.TL_message_secret) || (facVar instanceof TLRPC.TL_message_secret_layer72)) {
            String str = facVar.attachPath;
            if (str == null) {
                str = "";
            }
            if (facVar.send_state == 1 && (hashMap = facVar.params) != null && hashMap.size() > 0) {
                for (Map.Entry<String, String> entry : facVar.params.entrySet()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(entry.getKey());
                    sb.append("|=|");
                    str = zo6.q(entry.getValue(), "||", str, sb);
                }
                str = "||".concat(str);
            }
            outputSerializedData.writeString(str);
            return;
        }
        String str2 = !TextUtils.isEmpty(facVar.attachPath) ? facVar.attachPath : " ";
        if (facVar.legacy) {
            HashMap<String, String> hashMap3 = facVar.params;
            if (hashMap3 == null) {
                hashMap3 = new HashMap<>();
                facVar.params = hashMap3;
            }
            facVar.layer = 240;
            hashMap3.put("legacy_layer", "240");
        }
        SparseArray<String> sparseArray = facVar.pollMediaAttachPaths;
        if (sparseArray == null || sparseArray.size() <= 0 || !(facVar.media instanceof hgc)) {
            z = false;
        } else {
            if (facVar.params == null) {
                facVar.params = new HashMap<>();
            }
            int size = facVar.pollMediaAttachPaths.size();
            for (int i = 0; i < size; i++) {
                int keyAt = facVar.pollMediaAttachPaths.keyAt(i);
                String valueAt = facVar.pollMediaAttachPaths.valueAt(i);
                facVar.params.put("poll_attach_path_at_" + keyAt, valueAt);
            }
        }
        if ((facVar.id < 0 || facVar.send_state == 3 || facVar.legacy || z) && (hashMap2 = facVar.params) != null && hashMap2.size() > 0) {
            for (Map.Entry<String, String> entry2 : facVar.params.entrySet()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(entry2.getKey());
                sb2.append("|=|");
                str2 = zo6.q(entry2.getValue(), "||", str2, sb2);
            }
            str2 = c50.i("||", str2);
        }
        if (z) {
            str2 = c50.i("poll_with_media=", str2);
        }
        outputSerializedData.writeString(str2);
        if ((facVar.flags & 4) == 0 || facVar.id >= 0) {
            return;
        }
        outputSerializedData.writeInt32(facVar.fwd_msg_id);
    }
}
