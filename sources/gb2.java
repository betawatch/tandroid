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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gb2 extends c6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ e c;

    public /* synthetic */ gb2(e eVar, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.b = obj;
    }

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
        int i9 = 0;
        switch (b) {
            case 0:
                nb2 nb2Var = (nb2) eVar;
                if (i != -1) {
                    if (i == 1) {
                        pta ptaVar = nb2Var.r;
                        if (ptaVar == null || !ptaVar.y.f) {
                            String K = pe2.K(nb2Var.b0, false);
                            if (nb2Var.Z && !TextUtils.isEmpty(K)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nb2Var.getResourceProvider(), (Context) obj);
                                String M0 = ki6.M0(nb2Var.e0 ? 2131748341 : 2131748339, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M0;
                                zeVar.X = nm.X2(ki6.a0(null, null, nb2Var.e0 ? 2131748342 : 2131748340, ss6.q(nb2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                                alertDialog$Builder.j(ki6.M0(2131751694, null), new ld1((Object) this, (byte) 24));
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                nb2Var.showDialog(zeVar);
                                break;
                            } else {
                                nb2Var.n0();
                                break;
                            }
                        }
                    }
                } else {
                    nb2Var.finishFragment();
                    break;
                }
                break;
            case 1:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (i != -1) {
                    if (i == 1) {
                        passcodeActivity.H = !passcodeActivity.H;
                        nm.i3(new wu7(this, (a8) obj, (byte) 17), 150L);
                        passcodeActivity.h.setText("");
                        hm2[] hm2VarArr = passcodeActivity.n.f;
                        int length = hm2VarArr.length;
                        while (i9 < length) {
                            hm2VarArr[i9].setText("");
                            i9++;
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
                r39 r39Var = (r39) eVar;
                long j = r39Var.h;
                long j2 = r39Var.f;
                if (i == -1) {
                    if (!r39Var.n && r39Var.r) {
                        i8 = ((e) r39Var).currentAccount;
                        gj7.w1(i8).c4.edit().putInt("notify2_" + str, 0).apply();
                    }
                } else if (i == 1) {
                    i2 = ((e) r39Var).currentAccount;
                    SharedPreferences sharedPreferences = gj7.w1(i2).c4;
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putBoolean("custom_" + str, true);
                    i3 = ((e) r39Var).currentAccount;
                    yxb yxbVar = (yxb) gj7.w1(i3).W.f(j2);
                    if (r39Var.r) {
                        edit.putInt("notify2_" + str, 0);
                        if (j == 0) {
                            i7 = ((e) r39Var).currentAccount;
                            xl7.b0(i7).K1(j2, 0L);
                            if (yxbVar != null) {
                                yxbVar.notify_settings = new iic();
                            }
                        }
                    } else {
                        edit.putInt("notify2_" + str, 2);
                        if (j == 0) {
                            i4 = ((e) r39Var).currentAccount;
                            xx7.n(i4).N(j2);
                            i5 = ((e) r39Var).currentAccount;
                            xl7.b0(i5).K1(j2, 1L);
                            if (yxbVar != null) {
                                iic iicVar = new iic();
                                yxbVar.notify_settings = iicVar;
                                iicVar.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                        }
                    }
                    edit.apply();
                    i6 = ((e) r39Var).currentAccount;
                    xx7.n(i6).c0(r39Var.f, r39Var.h, true);
                    if (r39Var.s != null) {
                        ky7 ky7Var = new ky7();
                        ky7Var.d = j2;
                        ky7Var.b = true;
                        int h = ss6.h("notify2_", str, sharedPreferences, 0);
                        ky7Var.c = h;
                        if (h != 0) {
                            ky7Var.a = ss6.h("notifyuntil_", str, sharedPreferences, 0);
                        }
                        r39Var.s.i(ky7Var);
                    }
                }
                r39Var.finishFragment();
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
                    String M02 = ki6.M0(arrayList.size() > 1 ? 2131751433 : 2131751434, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.X = M02;
                    alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                    zeVar2.V = ki6.M0(2131751432, null);
                    alertDialog$Builder2.j(ki6.M0(2131751521, null), new e58(this, (byte) 26));
                    proxyListActivity.showDialog(zeVar2);
                    TextView textView = (TextView) zeVar2.d(-1);
                    if (textView != null) {
                        cke.X(textView, aje.k7, null);
                        break;
                    }
                } else if (i == 1) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        ena enaVar = (ena) obj2;
                        if (sb.length() > 0) {
                            sb.append("\n\n");
                        }
                        sb.append(enaVar.a.e());
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", sb.toString());
                    Intent createChooser = Intent.createChooser(intent, ki6.M0(arrayList.size() > 1 ? 2131745013 : 2131745014, null));
                    createChooser.setFlags(TLObject.FLAG_28);
                    ((Context) obj).startActivity(createChooser);
                    m82 m82Var = proxyListActivity.a;
                    if (m82Var != null) {
                        m82Var.F();
                        break;
                    }
                }
                break;
        }
    }
}
