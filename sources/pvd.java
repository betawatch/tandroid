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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class pvd {
    public static void a(a9c a9cVar) {
        fec fecVar = a9cVar.media;
        if (fecVar != null) {
            a9cVar.ttl = fecVar.ttl_seconds;
            if (TextUtils.isEmpty(fecVar.captionLegacy)) {
                return;
            }
            a9cVar.message = a9cVar.media.captionLegacy;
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
    public static void b(a9c a9cVar, AbstractSerializedData abstractSerializedData, long j) {
        boolean z;
        boolean z2;
        ylc ylcVar;
        fec fecVar = a9cVar.media;
        boolean z3 = (fecVar == null || (fecVar instanceof nec) || (fecVar instanceof ifc)) ? false : true;
        if (!TextUtils.isEmpty(a9cVar.message)) {
            fec fecVar2 = a9cVar.media;
            if (((fecVar2 instanceof TLRPC.TL_messageMediaPhoto_old) || (fecVar2 instanceof TLRPC.TL_messageMediaPhoto_layer68) || (fecVar2 instanceof TLRPC.TL_messageMediaPhoto_layer74) || (fecVar2 instanceof TLRPC.TL_messageMediaDocument_old) || (fecVar2 instanceof TLRPC.TL_messageMediaDocument_layer68) || (fecVar2 instanceof TLRPC.TL_messageMediaDocument_layer74)) && a9cVar.message.startsWith("-1")) {
                z = true;
                if (!a9cVar.out) {
                    ylc ylcVar2 = a9cVar.peer_id;
                    if (ylcVar2 != null && (ylcVar = a9cVar.from_id) != null) {
                        long j2 = ylcVar2.user_id;
                        if (j2 != 0) {
                            long j3 = ylcVar.user_id;
                            if (j2 == j3) {
                            }
                        }
                    }
                }
                if (a9cVar.id >= 0) {
                    if (!z3) {
                    }
                }
                if (z3 && z) {
                    if (a9cVar.message.length() > 6 && a9cVar.message.charAt(2) == '_') {
                        HashMap<String, String> hashMap = new HashMap<>();
                        a9cVar.params = hashMap;
                        hashMap.put("ve", a9cVar.message);
                    }
                    if (a9cVar.params == null || a9cVar.message.length() == 2) {
                        a9cVar.message = "";
                    }
                }
                if (abstractSerializedData.remaining() > 0) {
                    String readString = abstractSerializedData.readString(false);
                    a9cVar.attachPath = readString;
                    if (readString != null) {
                        if (readString.startsWith("poll_with_media=")) {
                            a9cVar.attachPath = a9cVar.attachPath.substring(16);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((a9cVar.id < 0 || a9cVar.send_state == 3 || a9cVar.legacy || z2) && a9cVar.attachPath.startsWith("||")) {
                            String[] split = a9cVar.attachPath.split("\\|\\|");
                            if (split.length > 0) {
                                if (a9cVar.params == null) {
                                    a9cVar.params = new HashMap<>();
                                }
                                for (int i = 1; i < split.length - 1; i++) {
                                    String[] split2 = split[i].split("\\|=\\|");
                                    if (split2.length == 2) {
                                        String str = split2[0];
                                        String str2 = split2[1];
                                        if (z2 && str.startsWith("poll_attach_path_at_")) {
                                            try {
                                                i88.i0(a9cVar, str2, Integer.parseInt(str.substring(20)));
                                            } catch (Throwable unused) {
                                            }
                                        } else {
                                            a9cVar.params.put(str, str2);
                                        }
                                    }
                                }
                                a9cVar.attachPath = split[split.length - 1].trim();
                                if (a9cVar.legacy) {
                                    a9cVar.layer = Utilities.A(a9cVar.params.get("legacy_layer")).intValue();
                                }
                            }
                        } else {
                            a9cVar.attachPath = a9cVar.attachPath.trim();
                        }
                    }
                }
                if ((a9cVar.flags & 4) != 0 || a9cVar.id >= 0) {
                }
                a9cVar.fwd_msg_id = abstractSerializedData.readInt32(false);
                return;
            }
        }
        z = false;
        if (!a9cVar.out) {
        }
        if (a9cVar.id >= 0) {
        }
        if (z3) {
            if (a9cVar.message.length() > 6) {
                HashMap<String, String> hashMap2 = new HashMap<>();
                a9cVar.params = hashMap2;
                hashMap2.put("ve", a9cVar.message);
            }
            if (a9cVar.params == null) {
            }
            a9cVar.message = "";
        }
        if (abstractSerializedData.remaining() > 0) {
        }
        if ((a9cVar.flags & 4) != 0) {
        }
    }

    public static void c(a9c a9cVar, OutputSerializedData outputSerializedData) {
        HashMap<String, String> hashMap;
        HashMap<String, String> hashMap2;
        a.l();
        boolean z = true;
        if ((a9cVar instanceof TLRPC.TL_message_secret) || (a9cVar instanceof TLRPC.TL_message_secret_layer72)) {
            String str = a9cVar.attachPath;
            if (str == null) {
                str = "";
            }
            if (a9cVar.send_state == 1 && (hashMap = a9cVar.params) != null && hashMap.size() > 0) {
                for (Map.Entry<String, String> entry : a9cVar.params.entrySet()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(entry.getKey());
                    sb.append("|=|");
                    str = tm6.r(entry.getValue(), "||", str, sb);
                }
                str = "||".concat(str);
            }
            outputSerializedData.writeString(str);
            return;
        }
        String str2 = !TextUtils.isEmpty(a9cVar.attachPath) ? a9cVar.attachPath : " ";
        if (a9cVar.legacy) {
            HashMap<String, String> hashMap3 = a9cVar.params;
            if (hashMap3 == null) {
                hashMap3 = new HashMap<>();
                a9cVar.params = hashMap3;
            }
            a9cVar.layer = 240;
            hashMap3.put("legacy_layer", "240");
        }
        SparseArray<String> sparseArray = a9cVar.pollMediaAttachPaths;
        if (sparseArray == null || sparseArray.size() <= 0 || !(a9cVar.media instanceof bfc)) {
            z = false;
        } else {
            if (a9cVar.params == null) {
                a9cVar.params = new HashMap<>();
            }
            int size = a9cVar.pollMediaAttachPaths.size();
            for (int i = 0; i < size; i++) {
                int keyAt = a9cVar.pollMediaAttachPaths.keyAt(i);
                String valueAt = a9cVar.pollMediaAttachPaths.valueAt(i);
                a9cVar.params.put("poll_attach_path_at_" + keyAt, valueAt);
            }
        }
        if ((a9cVar.id < 0 || a9cVar.send_state == 3 || a9cVar.legacy || z) && (hashMap2 = a9cVar.params) != null && hashMap2.size() > 0) {
            for (Map.Entry<String, String> entry2 : a9cVar.params.entrySet()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(entry2.getKey());
                sb2.append("|=|");
                str2 = tm6.r(entry2.getValue(), "||", str2, sb2);
            }
            str2 = b50.i("||", str2);
        }
        if (z) {
            str2 = b50.i("poll_with_media=", str2);
        }
        outputSerializedData.writeString(str2);
        if ((a9cVar.flags & 4) == 0 || a9cVar.id >= 0) {
            return;
        }
        outputSerializedData.writeInt32(a9cVar.fwd_msg_id);
    }
}
