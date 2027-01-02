// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.format.TextStyle;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e0f {
    public static volatile e0f[] e = new e0f[4];
    public static final Object[] f = new Object[4];
    public final int a;
    public boolean b;
    public boolean c;
    public final ArrayList d = new ArrayList();

    static {
        for (int i = 0; i < 4; i++) {
            f[i] = new Object();
        }
    }

    public e0f(int i) {
        this.a = i;
    }

    public static e0f b(int i) {
        e0f e0fVar;
        e0f e0fVar2 = e[i];
        if (e0fVar2 != null) {
            return e0fVar2;
        }
        synchronized (f[i]) {
            e0fVar = e[i];
            if (e0fVar == null) {
                e0f[] e0fVarArr = e;
                e0f e0fVar3 = new e0f(i);
                e0fVarArr[i] = e0fVar3;
                e0fVar = e0fVar3;
            }
        }
        return e0fVar;
    }

    public static String d(p1d p1dVar, boolean z) {
        if (p1dVar == null) {
            return null;
        }
        String str = p1dVar.name;
        if (!z) {
            return str;
        }
        return str + ", " + f(p1dVar);
    }

    public static String f(p1d p1dVar) {
        int i = p1dVar.utc_offset;
        if (i == 0) {
            return "GMT";
        }
        String concat = "GMT".concat(i < 0 ? "-" : "+");
        int abs = Math.abs(p1dVar.utc_offset) / 60;
        int i2 = abs / 60;
        int i3 = abs % 60;
        StringBuilder sb = new StringBuilder(concat);
        sb.append(i2 < 10 ? "0" : "");
        sb.append(i2);
        StringBuilder sb2 = new StringBuilder(sb.toString().concat(":"));
        sb2.append(i3 < 10 ? "0" : "");
        sb2.append(i3);
        return sb2.toString();
    }

    public final p1d a(String str) {
        if (str == null) {
            return null;
        }
        g();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return null;
            }
            p1d p1dVar = (p1d) arrayList.get(i);
            if (TextUtils.equals(p1dVar.id, str)) {
                return p1dVar;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0069, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c() {
        ZoneId systemDefault = ZoneId.systemDefault();
        String id = systemDefault != null ? systemDefault.getId() : null;
        if (this.b || !this.c) {
            g();
            return id;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                int totalSeconds = systemDefault != null ? systemDefault.getRules().getOffset(Instant.now()).getTotalSeconds() : 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    p1d p1dVar = (p1d) arrayList.get(i2);
                    if (totalSeconds == p1dVar.utc_offset) {
                        return p1dVar.id;
                    }
                }
                if (!arrayList.isEmpty()) {
                    return ((p1d) arrayList.get(0)).id;
                }
            } else {
                if (TextUtils.equals(((p1d) arrayList.get(i)).id, id)) {
                    break;
                }
                i++;
            }
        }
    }

    public final String e(String str, boolean z) {
        String str2;
        p1d a = a(str);
        if (a != null) {
            return d(a, z);
        }
        ZoneId of = ZoneId.of(str);
        if (of == null) {
            return "";
        }
        if (z) {
            String displayName = of.getRules().getOffset(Instant.now()).getDisplayName(TextStyle.FULL, md6.D0().y);
            str2 = "GMT";
            if (displayName.length() != 1 || displayName.charAt(0) != 'Z') {
                str2 = "GMT".concat(displayName);
            }
        } else {
            str2 = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(of.getId().replace("/", ", ").replace("_", " "));
        sb.append(str2 != null ? ", ".concat(str2) : "");
        return sb.toString();
    }

    public final void g() {
        if (this.b || this.c) {
            return;
        }
        this.b = true;
        int i = this.a;
        SharedPreferences sharedPreferences = rd7.w1(i).d4;
        wkd wkdVar = null;
        String string = sharedPreferences.getString("timezones", null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            wkdVar = wkd.a(serializedData, serializedData.readInt32(false), false);
        }
        ArrayList arrayList = this.d;
        arrayList.clear();
        if (wkdVar != null) {
            arrayList.addAll(wkdVar.timezones);
        }
        jq7.f(i).k(jq7.x3, new Object[0]);
        e7e e7eVar = new e7e();
        e7eVar.hash = wkdVar != null ? wkdVar.hash : 0;
        ConnectionsManager.getInstance(i).sendRequest(e7eVar, new fja(this, sharedPreferences, (byte) 20));
    }
}
