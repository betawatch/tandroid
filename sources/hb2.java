// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hb2 extends c6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ e c;

    public /* synthetic */ hb2(e eVar, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b = this.a;
        Object obj = this.b;
        e eVar = this.c;
        byte b2 = 0;
        int i9 = 0;
        switch (b) {
            case 0:
                ob2 ob2Var = (ob2) eVar;
                if (i != -1) {
                    if (i == 1) {
                        jva jvaVar = ob2Var.r;
                        if (jvaVar == null || !jvaVar.y.f) {
                            String K = qe2.K(ob2Var.b0, false);
                            if (ob2Var.Z && !TextUtils.isEmpty(K)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ob2Var.getResourceProvider(), (Context) obj);
                                String M0 = fj6.M0(ob2Var.e0 ? 2131748308 : 2131748306, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M0;
                                zeVar.X = nm.X2(fj6.a0(null, null, ob2Var.e0 ? 2131748309 : 2131748307, zt6.q(ob2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                                alertDialog$Builder.j(fj6.M0(2131751694, null), new md1((Object) this, (byte) 24));
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                ob2Var.showDialog(zeVar);
                                break;
                            } else {
                                ob2Var.n0();
                                break;
                            }
                        }
                    }
                } else {
                    ob2Var.finishFragment();
                    break;
                }
                break;
            case 1:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (i != -1) {
                    if (i == 1) {
                        passcodeActivity.H = !passcodeActivity.H;
                        nm.i3(new lv7(this, (a8) obj, (byte) 22), 150L);
                        passcodeActivity.h.setText("");
                        im2[] im2VarArr = passcodeActivity.n.f;
                        int length = im2VarArr.length;
                        while (b2 < length) {
                            im2VarArr[b2].setText("");
                            b2++;
                        }
                        passcodeActivity.G0();
                        break;
                    }
                } else {
                    passcodeActivity.finishFragment();
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                j59 j59Var = (j59) eVar;
                long j = j59Var.h;
                long j2 = j59Var.f;
                if (i == -1) {
                    if (!j59Var.n && j59Var.r) {
                        i8 = ((e) j59Var).currentAccount;
                        mk7.w1(i8).c4.edit().putInt("notify2_" + str, 0).apply();
                    }
                } else if (i == 1) {
                    i2 = ((e) j59Var).currentAccount;
                    SharedPreferences sharedPreferences = mk7.w1(i2).c4;
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putBoolean("custom_" + str, true);
                    i3 = ((e) j59Var).currentAccount;
                    g0c g0cVar = (g0c) mk7.w1(i3).W.f(j2);
                    if (j59Var.r) {
                        edit.putInt("notify2_" + str, 0);
                        if (j == 0) {
                            i7 = ((e) j59Var).currentAccount;
                            cn7.c0(i7).L1(j2, 0L);
                            if (g0cVar != null) {
                                g0cVar.notify_settings = new alc();
                            }
                        }
                    } else {
                        edit.putInt("notify2_" + str, 2);
                        if (j == 0) {
                            i4 = ((e) j59Var).currentAccount;
                            dz7.n(i4).N(j2);
                            i5 = ((e) j59Var).currentAccount;
                            cn7.c0(i5).L1(j2, 1L);
                            if (g0cVar != null) {
                                alc alcVar = new alc();
                                g0cVar.notify_settings = alcVar;
                                alcVar.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                        }
                    }
                    edit.apply();
                    i6 = ((e) j59Var).currentAccount;
                    dz7.n(i6).c0(j59Var.f, j59Var.h, true);
                    if (j59Var.s != null) {
                        qz7 qz7Var = new qz7();
                        qz7Var.d = j2;
                        qz7Var.b = true;
                        int h = zt6.h("notify2_", str, sharedPreferences, 0);
                        qz7Var.c = h;
                        if (h != 0) {
                            qz7Var.a = zt6.h("notifyuntil_", str, sharedPreferences, 0);
                        }
                        j59Var.s.i(qz7Var);
                    }
                }
                j59Var.finishFragment();
                break;
            default:
                ProxyListActivity proxyListActivity = (ProxyListActivity) eVar;
                ArrayList arrayList = proxyListActivity.I;
                if (i == -1) {
                    if (!arrayList.isEmpty()) {
                        proxyListActivity.a.F();
                        break;
                    } else {
                        proxyListActivity.finishFragment();
                        break;
                    }
                } else if (i == 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(proxyListActivity.getParentActivity());
                    String M02 = fj6.M0(arrayList.size() > 1 ? 2131751433 : 2131751434, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.X = M02;
                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                    zeVar2.V = fj6.M0(2131751432, null);
                    alertDialog$Builder2.j(fj6.M0(2131751521, null), new o79(this, b2));
                    proxyListActivity.showDialog(zeVar2);
                    TextView textView = (TextView) zeVar2.d(-1);
                    if (textView != null) {
                        ane.X(textView, yle.k7, null);
                        break;
                    }
                } else if (i == 1) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        zoa zoaVar = (zoa) obj2;
                        if (sb.length() > 0) {
                            sb.append("\n\n");
                        }
                        sb.append(zoaVar.a.e());
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", sb.toString());
                    Intent createChooser = Intent.createChooser(intent, fj6.M0(arrayList.size() > 1 ? 2131744980 : 2131744981, null));
                    createChooser.setFlags(TLObject.FLAG_28);
                    ((Context) obj).startActivity(createChooser);
                    n82 n82Var = proxyListActivity.a;
                    if (n82Var != null) {
                        n82Var.F();
                        break;
                    }
                }
                break;
        }
    }
}
