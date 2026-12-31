// default package

import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ mt0(st0 st0Var, aod aodVar, p pVar, int i, long j, hv0 hv0Var) {
        this.d = st0Var;
        this.e = aodVar;
        this.f = pVar;
        this.c = i;
        this.b = j;
        this.h = hv0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        hv0 hv0Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                final st0 st0Var = (st0) callback;
                final aod aodVar = (aod) obj3;
                final p pVar = (p) obj2;
                hv0 hv0Var2 = (hv0) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    st0Var.V1 = true;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 1);
                    if (!aodVar.peer_types.isEmpty()) {
                        bundle.putBoolean("allowGroups", false);
                        bundle.putBoolean("allowMegagroups", false);
                        bundle.putBoolean("allowLegacyGroups", false);
                        bundle.putBoolean("allowUsers", false);
                        bundle.putBoolean("allowChannels", false);
                        bundle.putBoolean("allowBots", false);
                        ArrayList<jzb> arrayList = aodVar.peer_types;
                        int size = arrayList.size();
                        while (i < size) {
                            jzb jzbVar = arrayList.get(i);
                            int i2 = i + 1;
                            jzb jzbVar2 = jzbVar;
                            if (jzbVar2 == jzb.e) {
                                bundle.putBoolean("allowUsers", true);
                                hv0Var = hv0Var2;
                            } else {
                                hv0Var = hv0Var2;
                                if (jzbVar2 == jzb.a) {
                                    bundle.putBoolean("allowBots", true);
                                } else if (jzbVar2 == jzb.b) {
                                    bundle.putBoolean("allowChannels", true);
                                } else if (jzbVar2 == jzb.c) {
                                    bundle.putBoolean("allowLegacyGroups", true);
                                } else if (jzbVar2 == jzb.d) {
                                    bundle.putBoolean("allowMegagroups", true);
                                }
                            }
                            hv0Var2 = hv0Var;
                            i = i2;
                        }
                    }
                    qt0 qt0Var = new qt0(st0Var, bundle, pVar);
                    final int i3 = this.c;
                    final long j = this.b;
                    qt0Var.H2 = new dl3() { // from class: ht0
                        @Override // dl3
                        public final boolean J() {
                            return false;
                        }

                        @Override // dl3
                        public final boolean t(jl3 jl3Var, ArrayList arrayList2, CharSequence charSequence, boolean z, boolean z2, int i4, int i5, l6f l6fVar) {
                            fyb g;
                            fac facVar;
                            ArrayList arrayList3 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (true) {
                                r5 = null;
                                r5 = null;
                                z77 z77Var = null;
                                if (i6 >= size2) {
                                    break;
                                }
                                Object obj4 = arrayList2.get(i6);
                                i6++;
                                vi7 vi7Var = (vi7) obj4;
                                long j2 = vi7Var.a;
                                long j3 = vi7Var.b;
                                if (!nth.B(j2)) {
                                    int i7 = i3;
                                    if (j3 != 0 && (g = gg7.w1(i7).m4.g(-j2, j3)) != null && (facVar = g.topicStartMessage) != null) {
                                        z77Var = new z77(i7, facVar, false, false);
                                        z77Var.p = true;
                                    }
                                    z77 z77Var2 = z77Var;
                                    HashMap hashMap = new HashMap();
                                    aod aodVar2 = aodVar;
                                    hashMap.put("query_id", String.valueOf(aodVar2.query_id));
                                    hashMap.put("id", String.valueOf(aodVar2.result.id));
                                    hashMap.put("bot", String.valueOf(j));
                                    hba.R(i4, j2, 0L, 0L, l5.a(i7), null, z77Var2, z77Var2, null, aodVar2.result, null, hashMap, T, z2);
                                    if (charSequence != null) {
                                        hba.B(i7).q0(fba.d(charSequence.toString(), j2, z77Var2, z77Var2, null, true, null, null, null, true, 0, 0, null, false));
                                    }
                                    arrayList3.add(Long.valueOf(j2));
                                }
                            }
                            st0 st0Var2 = st0.this;
                            if (!st0Var2.W1) {
                                st0Var2.W1 = true;
                                pVar.a(arrayList3.size() <= 0 ? "USER_DECLINED" : null, arrayList3);
                            }
                            if (l6fVar == null) {
                                jl3Var.finishFragment();
                                return true;
                            }
                            l6fVar.finishFragment();
                            jl3Var.removeSelfFromStack();
                            return true;
                        }

                        @Override // dl3
                        public final boolean w(jl3 jl3Var) {
                            return false;
                        }
                    };
                    T.presentFragment(qt0Var);
                    st0Var.dismiss();
                    hv0Var2.run();
                    break;
                }
                break;
            default:
                dl6 dl6Var = (dl6) callback;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                k61 k61Var = dl6Var.b;
                if (!k61Var.U) {
                    k61Var.setLoading(true);
                    i7c i7cVar = new i7c();
                    i7cVar.currency = str;
                    i7cVar.amount = this.b;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    i7cVar.phone_code_hash = str2;
                    i7cVar.phone_number = str3;
                    i7cVar.premium_days = this.c;
                    j2c j2cVar = new j2c();
                    j2cVar.purpose = i7cVar;
                    ohe oheVar = new ohe();
                    oheVar.invoice = j2cVar;
                    JSONObject u = cy0.u(null, false);
                    if (u != null) {
                        nub nubVar = new nub();
                        oheVar.theme_params = nubVar;
                        nubVar.data = u.toString();
                    }
                    dl6Var.w.getConnectionsManager().sendRequest(oheVar, new ub5(dl6Var, j2cVar, i7cVar, (byte) 10), 74);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mt0(dl6 dl6Var, String str, long j, String str2, String str3, int i) {
        this.d = dl6Var;
        this.e = str;
        this.b = j;
        this.f = str2;
        this.h = str3;
        this.c = i;
    }
}
