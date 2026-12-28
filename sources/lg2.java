// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg2 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lg2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01b3  */
    @Override // w7f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                sg2 sg2Var = (sg2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                m4d m4dVar = (m4d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (m4dVar instanceof n4d) {
                    n4d n4dVar = (n4d) m4dVar;
                    sg2Var.c = n4dVar.hash;
                    sg2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = sg2Var.f().edit();
                    edit.clear();
                    edit.putLong("userId", sg2Var.getUserConfig().e());
                    edit.putLong("hash", sg2Var.c);
                    edit.putLong("lastReload", sg2Var.d);
                    edit.putInt("count", n4dVar.themes.size());
                    ArrayList arrayList2 = new ArrayList(n4dVar.themes.size());
                    for (int i = 0; i < n4dVar.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = n4dVar.themes.get(i);
                        nz3.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        x24 x24Var = new x24(sg2Var.currentAccount, tL_theme);
                        x24Var.q(0, null);
                        x24Var.q(1, null);
                        x24Var.o(0, null);
                        x24Var.o(1, null);
                        arrayList2.add(x24Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(m4dVar instanceof o4d)) {
                    nm.h3(new zb2(resultCallback, tL_error, (byte) 11));
                    arrayList = null;
                    if (r2) {
                        nm.h3(new di((Object) sg2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = sg2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                uh2 uh2Var = (uh2) this.c;
                tfe tfeVar = (tfe) this.d;
                boolean z2 = this.b;
                ezc ezcVar = (ezc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (ezcVar != null) {
                    uh2Var.getMessagesController().f4(ezcVar, false);
                    break;
                } else {
                    uh2Var.getClass();
                    if (tL_error2 != null) {
                        tfeVar.setChecked(z2);
                        u41.b0(uh2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                m89 m89Var = (m89) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                d0c d0cVar = (d0c) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                w89 w89Var = m89Var.b;
                if (m89Var.n == iArr[0] && !m89Var.I) {
                    m89Var.n = 0;
                    if (d0cVar == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        tg4.d("QrShare: exportNoPaidMessagesToken " + str);
                        d0c d0cVar2 = m89Var.f;
                        if (d0cVar2 != null) {
                            if ((d0cVar2.expires != 0) == z3) {
                                if (str != null) {
                                    w89Var.getClass();
                                    w89Var.d1(R.drawable.msg_warning, ki6.M0(2131751028, null), null);
                                    break;
                                }
                            }
                        }
                        m89Var.d = (byte) 0;
                        m89Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (w89Var.z0) {
                            w89Var.U0(str != null ? ki6.M0(2131751028, null) : null);
                            break;
                        } else if (str != null) {
                            w89Var.d1(R.drawable.msg_warning, ki6.M0(2131751028, null), null);
                            break;
                        }
                    } else {
                        byte b = m89Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (d0cVar.expires == 0) {
                                    m89Var.f().edit().putString("qrNoPaidToken", d0cVar.token).putString("qrNoPaidUrl", d0cVar.url).apply();
                                }
                                m89Var.f = d0cVar;
                                m89Var.h = SystemClock.elapsedRealtime();
                                w89Var.setFreeLink(m89Var.d(d0cVar));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
