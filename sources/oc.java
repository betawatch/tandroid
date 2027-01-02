// default package

import android.os.SystemClock;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oc {
    public static final String[] i = {"fast", "medium", "expert", "ultra"};
    public final int a;
    public int b;
    public int c;
    public long d;
    public boolean e;
    public long f;
    public Object g;
    public Object h;

    public oc(int i2) {
        this.g = new ArrayList();
        this.b = -1;
        this.c = -1;
        this.a = i2;
        String string = rd7.w1(i2).d4.getString("agentSettings", null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            this.h = dgd.a(serializedData, serializedData.readInt32(false), false);
            serializedData.cleanup();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public static oc c(int i2) {
        return rd7.w1(i2).E0();
    }

    public final void a(dgd dgdVar) {
        String str;
        this.h = dgdVar;
        if (dgdVar != null) {
            SerializedData serializedData = new SerializedData(dgdVar.getObjectSize());
            ((dgd) this.h).serializeToStream(serializedData);
            str = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
        } else {
            str = null;
        }
        rd7.w1(this.a).d4.edit().putString("agentSettings", str).apply();
        i();
    }

    public final String b() {
        dgd dgdVar = (dgd) this.h;
        return (dgdVar == null || TextUtils.isEmpty(dgdVar.effort)) ? "medium" : ((dgd) this.h).effort;
    }

    public final yfd d(String str) {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (TextUtils.equals(((yfd) arrayList.get(i2)).id, str)) {
                return (yfd) arrayList.get(i2);
            }
        }
        return null;
    }

    public final ArrayList e(String str) {
        wfd wfdVar;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            String string = rd7.w1(this.a).d4.getString("agentRecentModels_" + str, null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.w(string));
                    int readInt32 = serializedData.readInt32(false);
                    for (int i2 = 0; i2 < readInt32; i2++) {
                        int readInt322 = serializedData.readInt32(false);
                        if (-707511254 != readInt322) {
                            int i3 = wfd.a;
                            wfdVar = null;
                        } else {
                            wfdVar = new wfd();
                        }
                        wfd wfdVar2 = (wfd) TLObject.TLdeserialize("agentModel", wfdVar, (InputSerializedData) serializedData, readInt322, false);
                        if (wfdVar2 != null && !TextUtils.isEmpty(wfdVar2.id)) {
                            arrayList.add(wfdVar2);
                        }
                    }
                    serializedData.cleanup();
                    return arrayList;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    public final boolean f(long j) {
        return ((Set) rd7.w1(this.a).r4.I0.g).contains(Long.valueOf(j));
    }

    public final void g() {
        if (this.b < 0) {
            if (((ArrayList) this.g).isEmpty() || System.currentTimeMillis() - this.f >= 1800000) {
                zzd zzdVar = new zzd();
                zzdVar.hash = this.d;
                this.b = ConnectionsManager.getInstance(this.a).sendRequestTyped(zzdVar, new mc((byte) 0), new nc(this, (byte) 1));
            }
        }
    }

    public final void h() {
        if (this.c >= 0) {
            return;
        }
        this.c = ConnectionsManager.getInstance(this.a).sendRequestTyped(new jwd((byte) 15), new mc((byte) 0), new nc(this, (byte) 0));
    }

    public final void i() {
        jq7.f(this.a).k(jq7.g4, new Object[0]);
    }

    public final void j() {
        mb0 mb0Var = (mb0) this.h;
        reb rebVar = (reb) mb0Var.f;
        m64 m64Var = (m64) mb0Var.a;
        if (!m64Var.j()) {
            if (this.e) {
                rebVar.i(2);
            }
            this.e = false;
            return;
        }
        dze y0 = m64Var.y0();
        Object l = y0.p() ? null : y0.l(m64Var.A());
        int k0 = m64Var.k0();
        int L = m64Var.L();
        long l2 = m64Var.l();
        if (l != null && k0 == -1) {
            l2 -= ojf.n0(y0.g(l, (aze) mb0Var.e).e);
        }
        ((peb) mb0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i2 = this.a;
        if (z && Objects.equals(l, this.g) && k0 == this.b && L == this.c && l2 == this.d) {
            if (elapsedRealtime - this.f >= i2) {
                ((g64) mb0Var.c).a.w1(new v54(2, new lbb(2, i2), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.g = l;
        this.b = k0;
        this.c = L;
        this.d = l2;
        rebVar.i(2);
        rebVar.k(2, i2);
    }

    public oc(mb0 mb0Var, int i2) {
        this.h = mb0Var;
        this.a = i2;
    }
}
