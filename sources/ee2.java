// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee2 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ee2(boolean z, n57 n57Var, gbf gbfVar) {
        this.a = (byte) 3;
        this.b = z;
        this.c = n57Var;
        this.d = gbfVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01cd  */
    @Override // qjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                le2 le2Var = (le2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                lfd lfdVar = (lfd) obj;
                bvb bvbVar = (bvb) obj2;
                if (lfdVar instanceof mfd) {
                    mfd mfdVar = (mfd) lfdVar;
                    le2Var.c = mfdVar.hash;
                    le2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = le2Var.f().edit();
                    edit.clear();
                    edit.putLong("userId", le2Var.getUserConfig().e());
                    edit.putLong("hash", le2Var.c);
                    edit.putLong("lastReload", le2Var.d);
                    edit.putInt("count", mfdVar.themes.size());
                    ArrayList arrayList2 = new ArrayList(mfdVar.themes.size());
                    for (int i = 0; i < mfdVar.themes.size(); i++) {
                        i1d i1dVar = mfdVar.themes.get(i);
                        lw3.k(i1dVar.emoticon);
                        SerializedData serializedData = new SerializedData(i1dVar.getObjectSize());
                        i1dVar.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        oz3 oz3Var = new oz3(le2Var.currentAccount, i1dVar);
                        oz3Var.q(0, null);
                        oz3Var.q(1, null);
                        oz3Var.o(0, null);
                        oz3Var.o(1, null);
                        arrayList2.add(oz3Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(lfdVar instanceof nfd)) {
                    pm.h3(new x92(resultCallback, bvbVar, (byte) 11));
                    arrayList = null;
                    if (r2) {
                        pm.h3(new hi((Object) le2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = le2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                nf2 nf2Var = (nf2) this.c;
                wre wreVar = (wre) this.d;
                boolean z2 = this.b;
                k8d k8dVar = (k8d) obj;
                bvb bvbVar2 = (bvb) obj2;
                if (k8dVar != null) {
                    nf2Var.getMessagesController().d4(k8dVar, false);
                    break;
                } else {
                    nf2Var.getClass();
                    if (bvbVar2 != null) {
                        wreVar.setChecked(z2);
                        d41.b0(nf2Var).f0(bvbVar2, false);
                        break;
                    }
                }
                break;
            case 2:
                l19 l19Var = (l19) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                kvb kvbVar = (kvb) obj;
                bvb bvbVar3 = (bvb) obj2;
                v19 v19Var = l19Var.b;
                if (l19Var.n == iArr[0] && !l19Var.I) {
                    l19Var.n = 0;
                    if (kvbVar == null) {
                        String str = bvbVar3 != null ? bvbVar3.text : null;
                        xc4.d("QrShare: exportNoPaidMessagesToken " + str);
                        kvb kvbVar2 = l19Var.f;
                        if (kvbVar2 != null) {
                            if ((kvbVar2.expires != 0) == z3) {
                                if (str != null) {
                                    v19Var.getClass();
                                    v19Var.d1(R.drawable.msg_warning, md6.M0(2131751028, null), null);
                                    break;
                                }
                            }
                        }
                        l19Var.d = (byte) 0;
                        l19Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (v19Var.z0) {
                            v19Var.U0(str != null ? md6.M0(2131751028, null) : null);
                            break;
                        } else if (str != null) {
                            v19Var.d1(R.drawable.msg_warning, md6.M0(2131751028, null), null);
                            break;
                        }
                    } else {
                        byte b = l19Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (kvbVar.expires == 0) {
                                    l19Var.f().edit().putString("qrNoPaidToken", kvbVar.token).putString("qrNoPaidUrl", kvbVar.url).apply();
                                }
                                l19Var.f = kvbVar;
                                l19Var.h = SystemClock.elapsedRealtime();
                                v19Var.setFreeLink(l19Var.d(kvbVar));
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                boolean z4 = this.b;
                n57 n57Var = (n57) this.c;
                gbf gbfVar = (gbf) this.d;
                String str2 = (String) obj;
                Float f = (Float) obj2;
                if (str2 != null && !z4) {
                    n57Var.k.originalLanguage = str2;
                }
                gbfVar.a(str2, f);
                break;
        }
    }

    public /* synthetic */ ee2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }
}
