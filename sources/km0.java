// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class km0 {
    public static volatile km0[] f = new km0[4];
    public static final Object[] g = new Object[4];
    public final int a;
    public long b;
    public im0 c;
    public final Set d;
    public boolean e;

    static {
        for (int i = 0; i < 4; i++) {
            g[i] = new Object();
        }
    }

    public km0(int i) {
        km0 km0Var;
        Exception exc;
        jm0 jm0Var;
        this.a = i;
        SharedPreferences sharedPreferences = cq7.w1(i).d4;
        this.b = sharedPreferences.getLong("bday_check", 0L);
        jm0 jm0Var2 = null;
        String string = sharedPreferences.getString("bday_contacts", null);
        if (string != null) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.v(string));
                int readInt32 = serializedData.readInt32(true);
                if (readInt32 != 290452237) {
                    try {
                        int i2 = jm0.b;
                    } catch (Exception e) {
                        exc = e;
                        km0Var = this;
                        rk4.g(exc, true);
                        km0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                } else {
                    try {
                        jm0Var2 = new jm0();
                    } catch (Exception e2) {
                        km0Var = this;
                        exc = e2;
                        rk4.g(exc, true);
                        km0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                }
                jm0Var = (jm0) TLObject.TLdeserialize(jm0.class, jm0Var2, serializedData, readInt32, true);
            } catch (Exception e3) {
                e = e3;
                km0Var = this;
            }
            if (jm0Var != null && !jm0Var.a.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < jm0Var.a.size(); i3++) {
                    arrayList.add(Long.valueOf(((TL_account.TL_contactBirthday) jm0Var.a.get(i3)).contact_id));
                }
                km0Var = this;
                try {
                    qs7.a0(i).a.b(new g27((Object) km0Var, i, (Object) arrayList, (Object) jm0Var, (byte) 6));
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    rk4.g(exc, true);
                    km0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                }
                km0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
            }
        }
        km0Var = this;
        km0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
    }

    public static km0 a(int i) {
        km0 km0Var;
        km0 km0Var2 = f[i];
        if (km0Var2 != null) {
            return km0Var2;
        }
        synchronized (g[i]) {
            km0Var = f[i];
            if (km0Var == null) {
                km0[] km0VarArr = f;
                km0 km0Var3 = new km0(i);
                km0VarArr[i] = km0Var3;
                km0Var = km0Var3;
            }
        }
        return km0Var;
    }

    public static boolean d(TLRPC.UserFull userFull) {
        return (userFull == null || !e(userFull.birthday) || lvc.c(userFull)) ? false : true;
    }

    public static boolean e(TL_account.TL_birthday tL_birthday) {
        if (tL_birthday == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        return tL_birthday.day == calendar.get(5) && tL_birthday.month == calendar.get(2) + 1;
    }

    public final im0 b() {
        im0 im0Var = this.c;
        if (im0Var == null || this.d.contains(im0Var.a)) {
            return null;
        }
        return this.c;
    }

    public final boolean c(long j) {
        im0 im0Var = this.c;
        if (im0Var != null && im0Var.a(j)) {
            return true;
        }
        TLRPC.UserFull c2 = cq7.w1(this.a).c2(j);
        return (c2 == null || !e(c2.birthday) || lvc.c(c2)) ? false : true;
    }
}
