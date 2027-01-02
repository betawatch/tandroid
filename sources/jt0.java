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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ jt0(pt0 pt0Var, fod fodVar, p pVar, int i, long j, dv0 dv0Var) {
        this.d = pt0Var;
        this.e = fodVar;
        this.f = pVar;
        this.c = i;
        this.b = j;
        this.h = dv0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        dv0 dv0Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                final pt0 pt0Var = (pt0) callback;
                final fod fodVar = (fod) obj3;
                final p pVar = (p) obj2;
                dv0 dv0Var2 = (dv0) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    pt0Var.V1 = true;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 1);
                    if (!fodVar.peer_types.isEmpty()) {
                        bundle.putBoolean("allowGroups", false);
                        bundle.putBoolean("allowMegagroups", false);
                        bundle.putBoolean("allowLegacyGroups", false);
                        bundle.putBoolean("allowUsers", false);
                        bundle.putBoolean("allowChannels", false);
                        bundle.putBoolean("allowBots", false);
                        ArrayList<oxb> arrayList = fodVar.peer_types;
                        int size = arrayList.size();
                        while (i < size) {
                            oxb oxbVar = arrayList.get(i);
                            int i2 = i + 1;
                            oxb oxbVar2 = oxbVar;
                            if (oxbVar2 == oxb.e) {
                                bundle.putBoolean("allowUsers", true);
                                dv0Var = dv0Var2;
                            } else {
                                dv0Var = dv0Var2;
                                if (oxbVar2 == oxb.a) {
                                    bundle.putBoolean("allowBots", true);
                                } else if (oxbVar2 == oxb.b) {
                                    bundle.putBoolean("allowChannels", true);
                                } else if (oxbVar2 == oxb.c) {
                                    bundle.putBoolean("allowLegacyGroups", true);
                                } else if (oxbVar2 == oxb.d) {
                                    bundle.putBoolean("allowMegagroups", true);
                                }
                            }
                            dv0Var2 = dv0Var;
                            i = i2;
                        }
                    }
                    nt0 nt0Var = new nt0(pt0Var, bundle, pVar);
                    final int i3 = this.c;
                    final long j = this.b;
                    nt0Var.H2 = new xj3() { // from class: et0
                        @Override // xj3
                        public final boolean I() {
                            return false;
                        }

                        @Override // xj3
                        public final boolean s(dk3 dk3Var, ArrayList arrayList2, CharSequence charSequence, boolean z, boolean z2, int i4, int i5, n6f n6fVar) {
                            xvb g;
                            a9c a9cVar;
                            ArrayList arrayList3 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (true) {
                                r5 = null;
                                r5 = null;
                                n57 n57Var = null;
                                if (i6 >= size2) {
                                    break;
                                }
                                Object obj4 = arrayList2.get(i6);
                                i6++;
                                gg7 gg7Var = (gg7) obj4;
                                long j2 = gg7Var.a;
                                long j3 = gg7Var.b;
                                if (!pth.B(j2)) {
                                    int i7 = i3;
                                    if (j3 != 0 && (g = rd7.w1(i7).m4.g(-j2, j3)) != null && (a9cVar = g.topicStartMessage) != null) {
                                        n57Var = new n57(i7, a9cVar, false, false);
                                        n57Var.p = true;
                                    }
                                    n57 n57Var2 = n57Var;
                                    HashMap hashMap = new HashMap();
                                    fod fodVar2 = fodVar;
                                    hashMap.put("query_id", String.valueOf(fodVar2.query_id));
                                    hashMap.put("id", String.valueOf(fodVar2.result.id));
                                    hashMap.put("bot", String.valueOf(j));
                                    u6a.R(i4, j2, 0L, 0L, l5.a(i7), null, n57Var2, n57Var2, null, fodVar2.result, null, hashMap, T, z2);
                                    if (charSequence != null) {
                                        u6a.B(i7).q0(s6a.f(charSequence.toString(), j2, n57Var2, n57Var2, null, true, null, null, null, true, 0, 0, null, false));
                                    }
                                    arrayList3.add(Long.valueOf(j2));
                                }
                            }
                            pt0 pt0Var2 = pt0.this;
                            if (!pt0Var2.W1) {
                                pt0Var2.W1 = true;
                                pVar.a(arrayList3.size() <= 0 ? "USER_DECLINED" : null, arrayList3);
                            }
                            if (n6fVar == null) {
                                dk3Var.finishFragment();
                                return true;
                            }
                            n6fVar.finishFragment();
                            dk3Var.removeSelfFromStack();
                            return true;
                        }

                        @Override // xj3
                        public final boolean w(dk3 dk3Var) {
                            return false;
                        }
                    };
                    T.presentFragment(nt0Var);
                    pt0Var.dismiss();
                    dv0Var2.run();
                    break;
                }
                break;
            default:
                zi6 zi6Var = (zi6) callback;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                e61 e61Var = zi6Var.b;
                if (!e61Var.U) {
                    e61Var.setLoading(true);
                    s5c s5cVar = new s5c();
                    s5cVar.currency = str;
                    s5cVar.amount = this.b;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    s5cVar.phone_code_hash = str2;
                    s5cVar.phone_number = str3;
                    s5cVar.premium_days = this.c;
                    q0c q0cVar = new q0c();
                    q0cVar.purpose = s5cVar;
                    whe wheVar = new whe();
                    wheVar.invoice = q0cVar;
                    JSONObject u = xx0.u(null, false);
                    if (u != null) {
                        vpb vpbVar = new vpb();
                        wheVar.theme_params = vpbVar;
                        vpbVar.data = u.toString();
                    }
                    zi6Var.w.getConnectionsManager().sendRequest(wheVar, new y95(zi6Var, q0cVar, s5cVar, (byte) 10), 74);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jt0(zi6 zi6Var, String str, long j, String str2, String str3, int i) {
        this.d = zi6Var;
        this.e = str;
        this.b = j;
        this.f = str2;
        this.h = str3;
        this.c = i;
    }
}
