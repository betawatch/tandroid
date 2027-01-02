// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class el0 {
    public static volatile el0[] f = new el0[4];
    public static final Object[] g = new Object[4];
    public final int a;
    public long b;
    public m7g c;
    public final Set d;
    public boolean e;

    static {
        for (int i = 0; i < 4; i++) {
            g[i] = new Object();
        }
    }

    public el0(int i) {
        el0 el0Var;
        Exception exc;
        dl0 dl0Var;
        this.a = i;
        SharedPreferences sharedPreferences = rd7.w1(i).d4;
        this.b = sharedPreferences.getLong("bday_check", 0L);
        dl0 dl0Var2 = null;
        String string = sharedPreferences.getString("bday_contacts", null);
        if (string != null) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.w(string));
                int readInt32 = serializedData.readInt32(true);
                if (readInt32 != 290452237) {
                    try {
                        int i2 = dl0.b;
                    } catch (Exception e) {
                        exc = e;
                        el0Var = this;
                        xc4.g(exc, true);
                        el0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                } else {
                    try {
                        dl0Var2 = new dl0();
                    } catch (Exception e2) {
                        el0Var = this;
                        exc = e2;
                        xc4.g(exc, true);
                        el0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                }
                dl0Var = (dl0) TLObject.TLdeserialize((Class<dl0>) dl0.class, dl0Var2, (InputSerializedData) serializedData, readInt32, true);
            } catch (Exception e3) {
                e = e3;
                el0Var = this;
            }
            if (dl0Var != null && !dl0Var.a.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < dl0Var.a.size(); i3++) {
                    arrayList.add(Long.valueOf(((qpb) dl0Var.a.get(i3)).contact_id));
                }
                el0Var = this;
                try {
                    hg7.c0(i).a.b(new er6((Object) el0Var, i, (Object) arrayList, (Object) dl0Var, (byte) 6));
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    xc4.g(exc, true);
                    el0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                }
                el0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
            }
        }
        el0Var = this;
        el0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
    }

    public static el0 a(int i) {
        el0 el0Var;
        el0 el0Var2 = f[i];
        if (el0Var2 != null) {
            return el0Var2;
        }
        synchronized (g[i]) {
            el0Var = f[i];
            if (el0Var == null) {
                el0[] el0VarArr = f;
                el0 el0Var3 = new el0(i);
                el0VarArr[i] = el0Var3;
                el0Var = el0Var3;
            }
        }
        return el0Var;
    }

    public static boolean d(wfb wfbVar) {
        if (wfbVar == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        return wfbVar.day == calendar.get(5) && wfbVar.month == calendar.get(2) + 1;
    }

    public static boolean e(x8d x8dVar) {
        return (x8dVar == null || !d(x8dVar.birthday) || hif.c(x8dVar)) ? false : true;
    }

    public final m7g b() {
        m7g m7gVar = this.c;
        if (m7gVar == null) {
            return null;
        }
        if (this.d.contains((String) m7gVar.b)) {
            return null;
        }
        return this.c;
    }

    public final boolean c(long j) {
        m7g m7gVar = this.c;
        if (m7gVar != null && m7gVar.q(j)) {
            return true;
        }
        x8d c2 = rd7.w1(this.a).c2(j);
        return (c2 == null || !d(c2.birthday) || hif.c(c2)) ? false : true;
    }
}
