// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class a29 {
    public static final a29 d;
    public static final jm3 e = new jm3(null, 0, null, true);
    public final /* synthetic */ byte a;
    public int b;
    public int c;

    static {
        int i = 0;
        d = new a29(i, i, (byte) 0);
    }

    public a29(int i) {
        this.a = (byte) 1;
        this.c = -1;
        this.b = i;
        try {
            rd7.w1(i).U1().b();
        } catch (Exception unused) {
        }
    }

    public final void a(jm3 jm3Var, String str, im3 im3Var) {
        b();
        boolean z = jm3Var.d;
        afb afbVar = jm3Var.c;
        if (!z && afbVar == null && jm3Var.e == null) {
            pm.h3(new la3((Object) im3Var, (byte) 18));
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        y7e y7eVar = new y7e();
        h1d h1dVar = new h1d();
        h1dVar.text = str;
        y7eVar.text = h1dVar;
        String str2 = jm3Var.e;
        if (str2 != null) {
            y7eVar.translate_to_lang = str2;
        } else if (jm3Var.d) {
            rxb rxbVar = new rxb();
            rxbVar.tone = "voice";
            y7eVar.tone = rxbVar;
        } else {
            y7eVar.tone = hci.b(afbVar);
        }
        boolean[] zArr = new boolean[1];
        pm.i3(new qu2(this, zArr, im3Var, (byte) 9), 25000L);
        this.c = ConnectionsManager.getInstance(this.b).sendRequestTyped(y7eVar, new mc((byte) 0), new hm3(this, zArr, currentTimeMillis, im3Var));
    }

    public final void b() {
        if (this.c >= 0) {
            ConnectionsManager.getInstance(this.b).cancelRequest(this.c, true);
            this.c = -1;
        }
    }

    public final int c() {
        int i = this.c;
        if (i == 2) {
            return 10;
        }
        if (i == 5) {
            return 11;
        }
        if (i == 29) {
            return 12;
        }
        if (i != 42) {
            return i != 22 ? i != 23 ? 0 : 15 : TLObject.FLAG_30;
        }
        return 16;
    }

    public final int d() {
        return this.b | this.c;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = rd7.w1(this.b).U1().b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            afb afbVar = (afb) obj;
            if (afbVar != null && !TextUtils.isEmpty(afbVar.title)) {
                arrayList.add(new jm3(afbVar.title, afbVar.emoji_id, afbVar, false));
            }
        }
        return arrayList;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder(a29.class.getSimpleName());
                sb.append("[position = ");
                sb.append(this.b);
                sb.append(", length = ");
                return dja.k(sb, this.c, "]");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ a29(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ a29(byte b) {
        this.a = b;
    }
}
