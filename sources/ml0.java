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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ml0 {
    public static volatile ml0[] f = new ml0[4];
    public static final Object[] g = new Object[4];
    public final int a;
    public long b;
    public zzf c;
    public final Set d;
    public boolean e;

    static {
        for (int i = 0; i < 4; i++) {
            g[i] = new Object();
        }
    }

    public ml0(int i) {
        ml0 ml0Var;
        Exception exc;
        ll0 ll0Var;
        this.a = i;
        SharedPreferences sharedPreferences = mk7.w1(i).d4;
        this.b = sharedPreferences.getLong("bday_check", 0L);
        ll0 ll0Var2 = null;
        String string = sharedPreferences.getString("bday_contacts", null);
        if (string != null) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.w(string));
                int readInt32 = serializedData.readInt32(true);
                if (readInt32 != 290452237) {
                    try {
                        int i2 = ll0.b;
                    } catch (Exception e) {
                        exc = e;
                        ml0Var = this;
                        ug4.g(exc, true);
                        ml0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                } else {
                    try {
                        ll0Var2 = new ll0();
                    } catch (Exception e2) {
                        ml0Var = this;
                        exc = e2;
                        ug4.g(exc, true);
                        ml0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                }
                ll0Var = (ll0) TLObject.TLdeserialize((Class<ll0>) ll0.class, ll0Var2, (InputSerializedData) serializedData, readInt32, true);
            } catch (Exception e3) {
                e = e3;
                ml0Var = this;
            }
            if (ll0Var != null && !ll0Var.a.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < ll0Var.a.size(); i3++) {
                    arrayList.add(Long.valueOf(((a0c) ll0Var.a.get(i3)).contact_id));
                }
                ml0Var = this;
                try {
                    cn7.c0(i).a.b(new ww6((Object) ml0Var, i, (Object) arrayList, (Object) ll0Var, (byte) 6));
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    ug4.g(exc, true);
                    ml0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                }
                ml0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
            }
        }
        ml0Var = this;
        ml0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
    }

    public static ml0 a(int i) {
        ml0 ml0Var;
        ml0 ml0Var2 = f[i];
        if (ml0Var2 != null) {
            return ml0Var2;
        }
        synchronized (g[i]) {
            ml0Var = f[i];
            if (ml0Var == null) {
                ml0[] ml0VarArr = f;
                ml0 ml0Var3 = new ml0(i);
                ml0VarArr[i] = ml0Var3;
                ml0Var = ml0Var3;
            }
        }
        return ml0Var;
    }

    public static boolean d(osb osbVar) {
        if (osbVar == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        return osbVar.day == calendar.get(5) && osbVar.month == calendar.get(2) + 1;
    }

    public static boolean e(l2d l2dVar) {
        return (l2dVar == null || !d(l2dVar.birthday) || faf.c(l2dVar)) ? false : true;
    }

    public final zzf b() {
        zzf zzfVar = this.c;
        if (zzfVar == null) {
            return null;
        }
        if (this.d.contains((String) zzfVar.b)) {
            return null;
        }
        return this.c;
    }

    public final boolean c(long j) {
        zzf zzfVar = this.c;
        if (zzfVar != null && zzfVar.e(j)) {
            return true;
        }
        l2d c2 = mk7.w1(this.a).c2(j);
        return (c2 == null || !d(c2.birthday) || faf.c(c2)) ? false : true;
    }
}
