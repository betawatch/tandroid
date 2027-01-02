// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class im9 {
    public static volatile long g;
    public static volatile long h;
    public static final HashSet i = new HashSet(Arrays.asList("audio/mpeg3", "audio/mpeg", "audio/ogg", "audio/m4a"));
    public final long a;
    public final int c;
    public int d;
    public boolean f;
    public String b = null;
    public final ArrayList e = new ArrayList();

    public im9(int i2) {
        this.c = i2;
        this.a = yhf.h(i2).n;
        SharedPreferences d = d();
        try {
            g = d.getLong("hash", 0L);
            h = d.getLong("lastReload", 0L);
        } catch (Exception e) {
            xc4.g(e, true);
        }
        pm.h3(new gm9(this, (byte) 0));
    }

    public final void a(dsb dsbVar) {
        if (dsbVar == null || c(dsbVar.id) != null) {
            return;
        }
        hm9 hm9Var = new hm9();
        hm9Var.a = dsbVar;
        int i2 = this.d;
        this.d = i2 + 1;
        hm9Var.c = i2;
        hm9Var.d = false;
        this.e.add(hm9Var);
        h();
    }

    public final void b() {
        if (!this.f) {
            f(true);
            this.f = true;
        }
        Utilities.e.b(new hf9(this, new ArrayList(this.e), (byte) 9));
    }

    public final dsb c(long j) {
        ArrayList arrayList = this.e;
        if (!this.f) {
            f(true);
            this.f = true;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            try {
                if (arrayList.get(i2) != null && ((hm9) arrayList.get(i2)).a != null && ((hm9) arrayList.get(i2)).a.id == j) {
                    return ((hm9) arrayList.get(i2)).a;
                }
            } catch (Exception e) {
                xc4.g(e, true);
                return null;
            }
        }
        return null;
    }

    public final SharedPreferences d() {
        if (this.b == null) {
            this.b = "ringtones_pref_" + this.a;
        }
        return a.b.getSharedPreferences(this.b, 0);
    }

    public final String e(long j) {
        if (!this.f) {
            f(true);
            this.f = true;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                return "NoSound";
            }
            if (((hm9) arrayList.get(i2)).a != null && ((hm9) arrayList.get(i2)).a.id == j) {
                if (!TextUtils.isEmpty(((hm9) arrayList.get(i2)).b)) {
                    return ((hm9) arrayList.get(i2)).b;
                }
                sc4.I(this.c);
                return sc4.L(((hm9) arrayList.get(i2)).a).toString();
            }
            i2++;
        }
    }

    public final void f(boolean z) {
        byte b;
        SharedPreferences d = d();
        int i2 = 0;
        int i3 = d.getInt("count", 0);
        ArrayList arrayList = this.e;
        arrayList.clear();
        while (true) {
            b = 1;
            if (i2 >= i3) {
                break;
            }
            String string = d.getString("tone_document" + i2, "");
            String string2 = d.getString("tone_local_path" + i2, "");
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                dsb TLdeserialize = dsb.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                hm9 hm9Var = new hm9();
                hm9Var.a = TLdeserialize;
                hm9Var.b = string2;
                int i4 = this.d;
                this.d = i4 + 1;
                hm9Var.c = i4;
                arrayList.add(hm9Var);
            } catch (Throwable th) {
                boolean z2 = i21.a;
                xc4.g(th, true);
            }
            i2++;
        }
        if (z) {
            pm.h3(new gm9(this, b));
        }
    }

    public final void g(boolean z) {
        boolean z2 = z || System.currentTimeMillis() - h > 86400000;
        dxd dxdVar = new dxd();
        dxdVar.hash = g;
        if (z2) {
            ConnectionsManager.getInstance(this.c).sendRequest(dxdVar, new df5(this, (byte) 26));
            return;
        }
        if (!this.f) {
            f(true);
            this.f = true;
        }
        b();
    }

    public final void h() {
        SharedPreferences d = d();
        d.edit().clear().apply();
        SharedPreferences.Editor edit = d.edit();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                edit.putInt("count", i3);
                edit.apply();
                jq7.f(this.c).k(jq7.n5, new Object[0]);
                return;
            }
            if (!((hm9) arrayList.get(i2)).d) {
                i3++;
                dsb dsbVar = ((hm9) arrayList.get(i2)).a;
                String str = ((hm9) arrayList.get(i2)).b;
                SerializedData serializedData = new SerializedData(dsbVar.getObjectSize());
                dsbVar.serializeToStream(serializedData);
                edit.putString("tone_document" + i2, Utilities.f(serializedData.toByteArray()));
                if (str != null) {
                    edit.putString("tone_local_path" + i2, str);
                }
            }
            i2++;
        }
    }
}
